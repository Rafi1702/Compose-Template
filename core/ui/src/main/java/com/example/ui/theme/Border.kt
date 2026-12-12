package com.example.ui.theme

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.sidedBorder(
    strokeWidth: Dp = 1.dp,
    color: Color = Color.LightGray,
    cornerRadius: Dp = 0.dp,
    dashIntervals: FloatArray? = null,
    dashPhase: Float = 0f,
    drawTop: Boolean = true,
    drawBottom: Boolean = true,
    drawStart: Boolean = false,
    drawEnd: Boolean = false,
): Modifier = this.drawBehind {
    val strokePx = strokeWidth.toPx()
    if (strokePx <= 0f || size.width <= 0f || size.height <= 0f) return@drawBehind

    val halfStroke = strokePx / 2f
    val pathEffect = dashIntervals?.let { PathEffect.dashPathEffect(it, dashPhase) }
    val strokeStyle = Stroke(
        width = strokePx,
        cap = StrokeCap.Butt,
        pathEffect = pathEffect,
    )

    val radiusPx = cornerRadius.toPx().coerceAtMost(
        minOf(size.width, size.height) / 2f - halfStroke
    ).coerceAtLeast(0f)

    val left = halfStroke
    val right = size.width - halfStroke
    val top = halfStroke
    val bottom = size.height - halfStroke

    if (radiusPx > 0f) {
        val path = Path().apply {
            val diameter = radiusPx * 2f

            if (drawTop) {
                val startX = if (drawStart) left + radiusPx else left
                val endX = if (drawEnd) right - radiusPx else right
                if (endX > startX) {
                    moveTo(startX, top)
                    lineTo(endX, top)
                }
            }

            if (drawEnd) {
                if (drawTop) {
                    arcTo(
                        rect = Rect(
                            left = right - diameter,
                            top = top,
                            right = right,
                            bottom = top + diameter,
                        ),
                        startAngleDegrees = -90f,
                        sweepAngleDegrees = 90f,
                        forceMoveTo = false,
                    )
                }
                val startY = if (drawTop) top + radiusPx else top
                val endY = if (drawBottom) bottom - radiusPx else bottom
                if (endY > startY) {
                    moveTo(right, startY)
                    lineTo(right, endY)
                }
            }

            if (drawBottom) {
                if (drawEnd) {
                    arcTo(
                        rect = Rect(
                            left = right - diameter,
                            top = bottom - diameter,
                            right = right,
                            bottom = bottom,
                        ),
                        startAngleDegrees = 0f,
                        sweepAngleDegrees = 90f,
                        forceMoveTo = false,
                    )
                }
                val startX = if (drawEnd) right - radiusPx else right
                val endX = if (drawStart) left + radiusPx else left
                if (startX > endX) {
                    moveTo(startX, bottom)
                    lineTo(endX, bottom)
                }
            }

            if (drawStart) {
                if (drawBottom) {
                    arcTo(
                        rect = Rect(
                            left = left,
                            top = bottom - diameter,
                            right = left + diameter,
                            bottom = bottom,
                        ),
                        startAngleDegrees = 90f,
                        sweepAngleDegrees = 90f,
                        forceMoveTo = false,
                    )
                }
                val startY = if (drawBottom) bottom - radiusPx else bottom
                val endY = if (drawTop) top + radiusPx else top
                if (startY > endY) {
                    moveTo(left, startY)
                    lineTo(left, endY)
                }
            }
        }

        drawPath(
            path = path,
            color = color,
            style = strokeStyle,
        )
    } else {
        if (drawTop) {
            drawLine(
                color = color,
                start = Offset(x = left, y = top),
                end = Offset(x = right, y = top),
                strokeWidth = strokePx,
                pathEffect = pathEffect,
            )
        }
        if (drawBottom) {
            drawLine(
                color = color,
                start = Offset(x = left, y = bottom),
                end = Offset(x = right, y = bottom),
                strokeWidth = strokePx,
                pathEffect = pathEffect,
            )
        }
        if (drawStart) {
            drawLine(
                color = color,
                start = Offset(x = left, y = top),
                end = Offset(x = left, y = bottom),
                strokeWidth = strokePx,
                pathEffect = pathEffect,
            )
        }
        if (drawEnd) {
            drawLine(
                color = color,
                start = Offset(x = right, y = top),
                end = Offset(x = right, y = bottom),
                strokeWidth = strokePx,
                pathEffect = pathEffect,
            )
        }
    }
}
