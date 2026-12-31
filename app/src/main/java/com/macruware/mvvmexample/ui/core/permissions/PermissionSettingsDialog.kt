package com.macruware.mvvmexample.ui.core.permissions

import android.app.Dialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.FragmentManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.macruware.mvvmexample.R

/**
 * Envía al usuario a la configuración de la app cuando negó un permiso permanentemente.
 *
 * Sirve para cualquier permiso: una Activity pasa su `supportFragmentManager` y un Fragment su
 * `childFragmentManager`. Se cierra al salir de la pantalla, así que quien lo usa debe volver a
 * pedir el permiso en `onStart`.
 */
class PermissionSettingsDialog : DialogFragment() {

    companion object {
        private const val TAG = "PermissionSettingsDialog"
        private const val ARG_MESSAGE = "message"

        fun show(fragmentManager: FragmentManager, message: String) {
            if (fragmentManager.isStateSaved || fragmentManager.findFragmentByTag(TAG) != null) return

            PermissionSettingsDialog().apply {
                arguments = bundleOf(ARG_MESSAGE to message)
            }.show(fragmentManager, TAG)
        }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog =
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.permission_required)
            .setMessage(requireArguments().getString(ARG_MESSAGE))
            .setPositiveButton(R.string.go_to_settings) { _, _ -> openAppSettings() }
            .setNegativeButton(R.string.cancel, null)
            .create()

    override fun onStop() {
        super.onStop()
        // El permiso puede cambiar mientras la app no está visible: no dejar un aviso obsoleto
        dismissAllowingStateLoss()
    }

    private fun openAppSettings() {
        val uri = Uri.fromParts("package", requireContext().packageName, null)
        startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, uri))
    }
}
