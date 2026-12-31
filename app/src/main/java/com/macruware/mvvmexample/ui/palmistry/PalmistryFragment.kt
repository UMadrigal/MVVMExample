package com.macruware.mvvmexample.ui.palmistry

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import com.macruware.mvvmexample.R
import com.macruware.mvvmexample.databinding.FragmentPalmistryBinding
import com.macruware.mvvmexample.ui.core.permissions.PermissionSettingsDialog
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PalmistryFragment : Fragment() {

    companion object {
        private const val CAMERA_PERMISSION = android.Manifest.permission.CAMERA
        private const val KEY_REQUESTING_PERMISSION = "requesting_permission"
    }

    private var _binding: FragmentPalmistryBinding? = null
    private val binding get() = _binding!!

    // Evita pedir el permiso otra vez si la pantalla gira con el dialog de Android abierto
    private var isRequestingPermission = false

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ){ isGranted ->
        isRequestingPermission = false
        if (isGranted) {
            startCamera()
        } else if (shouldShowRequestPermissionRationale(CAMERA_PERMISSION)) {
            // Negado, pero se puede volver a pedir
            Toast.makeText(requireContext(),
                getString(R.string.accept_camera_permission_to_continue), Toast.LENGTH_SHORT).show()
        } else {
            // Negado permanentemente
            PermissionSettingsDialog.show(
                childFragmentManager,
                getString(R.string.camera_permission_message)
            )
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        isRequestingPermission =
            savedInstanceState?.getBoolean(KEY_REQUESTING_PERMISSION) ?: false
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPalmistryBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onStart() {
        super.onStart()
        if (checkCameraPermission()) {
            startCamera()
        } else {
            requestCameraPermission()
        }
    }

    private fun startCamera(){
        val cameraProviderFuture = ProcessCameraProvider.getInstance(requireContext())
        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()
            val preview = Preview.Builder()
                .build()
                .also {
                    it.surfaceProvider = binding.viewFinder.surfaceProvider
                }
            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(this, cameraSelector, preview)
            } catch (e: Exception){
                Toast.makeText(requireContext(),
                    getString(R.string.generic_error), Toast.LENGTH_SHORT).show()
            }
        }, ContextCompat.getMainExecutor(requireContext()))
    }

    // Android decide si muestra su dialog. Si el permiso está negado permanentemente no lo muestra
    // y responde de inmediato al launcher
    private fun requestCameraPermission() {
        if (isRequestingPermission) return
        isRequestingPermission = true
        requestPermissionLauncher.launch(CAMERA_PERMISSION)
    }

    private fun checkCameraPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            requireContext(),
            CAMERA_PERMISSION
        ) == PackageManager.PERMISSION_GRANTED
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(KEY_REQUESTING_PERMISSION, isRequestingPermission)
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

}