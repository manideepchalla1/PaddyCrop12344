package com.example.paddycrop.screens

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.paddycrop.R
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CaptureLeafFragment : Fragment(R.layout.fragment_capture_leaf) {

    private lateinit var previewView: PreviewView

    private var imageCapture: ImageCapture? = null
    private var boundCamera: Camera? = null
    private var torchEnabled = false

    // 1) Permission
    private val requestCameraPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) startCamera()
            else requireActivity().onBackPressedDispatcher.onBackPressed()
        }

    // 2) Gallery
    private val pickFromGallery =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri ?: return@registerForActivityResult
            openPreview(uri)
        }

    // 3) Preview screen result (Retake)
    private val previewLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == PreviewImageActivity.RESULT_RETAKE) {
                // Retake: stay on this fragment (camera preview)
                // Optionally restart preview/torch state
                torchEnabled = false
                boundCamera?.cameraControl?.enableTorch(false)

                // If you want to re-bind camera cleanly:
                startCamera()
            }
        }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        previewView = view.findViewById(R.id.previewView)

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        view.findViewById<ImageButton>(R.id.btnOpenGallery).setOnClickListener {
            pickFromGallery.launch("image/*")
        }

        view.findViewById<ImageButton>(R.id.btnFlashToggle).setOnClickListener {
            toggleTorch()
        }

        view.findViewById<ImageButton>(R.id.btnCapture).setOnClickListener {
            takePhoto()
        }

        requestCameraPermission.launch(Manifest.permission.CAMERA)
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(requireContext())
        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(previewView.surfaceProvider)
            }

            imageCapture = ImageCapture.Builder()
                .setTargetRotation(previewView.display.rotation)
                .build()

            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
            cameraProvider.unbindAll()

            boundCamera = cameraProvider.bindToLifecycle(
                viewLifecycleOwner,
                cameraSelector,
                preview,
                imageCapture
            )
        }, ContextCompat.getMainExecutor(requireContext()))
    }

    private fun takePhoto() {
        val capture = imageCapture ?: return

        val photoFile = File(
            getOutputDirectory(),
            SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date()) + ".jpg"
        )

        val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

        capture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(requireContext()),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                    val uri = Uri.fromFile(photoFile)
                    openPreview(uri)
                }

                override fun onError(exception: ImageCaptureException) {
                    Toast.makeText(
                        requireContext(),
                        "Capture failed: ${exception.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }

    private fun openPreview(uri: Uri) {
        val intent = Intent(requireContext(), PreviewImageActivity::class.java).apply {
            putExtra(PreviewImageActivity.EXTRA_IMAGE_URI, uri.toString())
        }
        previewLauncher.launch(intent)
    }

    private fun toggleTorch() {
        val camera = boundCamera ?: return
        if (!camera.cameraInfo.hasFlashUnit()) return

        torchEnabled = !torchEnabled
        camera.cameraControl.enableTorch(torchEnabled)
    }

    private fun getOutputDirectory(): File {
        val mediaDir = requireContext()
            .getExternalFilesDir(Environment.DIRECTORY_PICTURES)
            ?.let { File(it, getString(R.string.app_name)).apply { mkdirs() } }

        return mediaDir ?: File(requireContext().cacheDir, "captures")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        boundCamera = null
        imageCapture = null
    }
}
