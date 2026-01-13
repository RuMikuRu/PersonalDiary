package com.example.personaldiary.ui.componets

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.personaldiary.R

@Composable
fun CreateFloatingButton(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick) {
        Icon(painter = painterResource(id = R.drawable.ic_create), contentDescription = null)
    }
}

@Preview
@Composable
private fun CreateFloatingButtonPreview() {
    CreateFloatingButton {

    }
}

@Composable
fun ExpandableFab(
    onSave: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    val rotation by animateFloatAsState(
        targetValue = if (expanded) 45f else 0f,
        label = "fabRotation"
    )

    Column(
        horizontalAlignment = Alignment.End
    ) {
        AnimatedVisibility(visible = expanded) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SmallFabItem(
                    icon = painterResource(R.drawable.ic_save),
                    text = stringResource(R.string.save_note)
                ) {onSave.invoke()}

                SmallFabItem(
                    icon = painterResource(R.drawable.ic_preview),
                    text = stringResource(R.string.preview_note)
                ) {}
            }
        }

        SmallFloatingActionButton(
            onClick = { expanded = !expanded }
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_add),
                contentDescription = "Меню",
                modifier = Modifier.rotate(rotation)
            )
        }
    }
}

@Composable
fun SmallFabItem(
    icon: Painter,
    text: String,
    onClick: () -> Unit
) {
    ExtendedFloatingActionButton(
        onClick = onClick,
        icon = { Icon(painter = icon, contentDescription = text) },
        text = { Text(text) },
        modifier = Modifier
            .padding(end = 4.dp)
            .height(40.dp)
    )
}

@Preview
@Composable
private fun ExpandableFabPreview() {
    ExpandableFab(){}
}