package com.mariafernanda.calculadoraimc.ui.theme

import android.content.Context
import com.mariafernanda.calculadoraimc.R
import com.mariafernanda.calculadoraimc.constants.ImcConstants

object ColorUtils {

    fun obtenerNombreColor(color: Long, context: Context): String {
        return when (color) {
            ImcConstants.COLOR_BAJO_PESO -> context.getString(R.string.color_azul_claro)
            ImcConstants.COLOR_PESO_NORMAL -> context.getString(R.string.color_verde_claro)
            ImcConstants.COLOR_SOBREPESO -> context.getString(R.string.color_amarillo_claro)
            ImcConstants.COLOR_OBESIDAD -> context.getString(R.string.color_rojo_claro)
            else -> context.getString(R.string.color_personalizado)
        }
    }
}
