package com.example.universaltvremote.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.Button
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.graphics.Color

/**
 * Minimal home-screen remote widget. Buttons are placeholders until the
 * Xumo / Fire TV command protocols are implemented.
 */
class RemoteWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent { RemoteWidgetContent() }
    }
}

@Composable
private fun RemoteWidgetContent() {
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(Color(0xFF1A0A2E))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Universal TV Remote",
            style = TextStyle(
                color = ColorProvider(Color.White),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        )
        Spacer(modifier = GlanceModifier.padding(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            RemoteButton("Power", RemoteCommand.POWER)
            Spacer(modifier = GlanceModifier.width(8.dp))
            RemoteButton("Vol +", RemoteCommand.VOLUME_UP)
            Spacer(modifier = GlanceModifier.width(8.dp))
            RemoteButton("Vol -", RemoteCommand.VOLUME_DOWN)
        }
    }
}

@Composable
private fun RemoteButton(label: String, command: RemoteCommand) {
    Button(
        text = label,
        onClick = actionRunCallback<SendCommandCallback>(
            actionParametersOf(CommandKey to command.name)
        )
    )
}

enum class RemoteCommand { POWER, VOLUME_UP, VOLUME_DOWN }

private val CommandKey = ActionParameters.Key<String>("command")

/** Placeholder: wire this up to the Xumo / Fire TV transport when it exists. */
class SendCommandCallback : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        val command = parameters[CommandKey] ?: return
        // TODO: send `command` to the selected TV.
    }
}
