package com.gchaos.app.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gchaos.app.R
import com.gchaos.app.ui.theme.ChaosRed
import com.gchaos.app.ui.theme.GChaosTheme
import com.gchaos.app.ui.theme.PureWhite
import kotlinx.coroutines.launch

@Composable
fun FirstPageScreen(
    onChalChalHaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    val faceScale = remember { Animatable(1f) }
    val faceRotation = remember { Animatable(0f) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PureWhite)
            .safeDrawingPadding()
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.jethalal_face),
            contentDescription = stringResource(R.string.jethalal_face_desc),
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.Center)
                .sizeIn(maxWidth = 300.dp, maxHeight = 300.dp)
                .fillMaxWidth(0.76f)
                .aspectRatio(1f)
                .graphicsLayer {
                    scaleX = faceScale.value
                    scaleY = faceScale.value
                    rotationZ = faceRotation.value
                }
        )

        Button(
            onClick = {
                scope.launch {
                    faceScale.snapTo(1f)
                    faceScale.animateTo(
                        targetValue = 1.09f,
                        animationSpec = tween(durationMillis = 90)
                    )
                    faceScale.animateTo(
                        targetValue = 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    )
                }
                scope.launch {
                    faceRotation.snapTo(0f)
                    faceRotation.animateTo(-7f, tween(durationMillis = 60))
                    faceRotation.animateTo(7f, tween(durationMillis = 90))
                    faceRotation.animateTo(-4f, tween(durationMillis = 70))
                    faceRotation.animateTo(
                        targetValue = 0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    )
                }
                onChalChalHaveClick()
            },
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ChaosRed,
                contentColor = PureWhite
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 4.dp,
                pressedElevation = 1.dp
            ),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = stringResource(R.string.chal_chal_have),
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FirstPageScreenPreview() {
    GChaosTheme {
        FirstPageScreen(onChalChalHaveClick = {})
    }
}
