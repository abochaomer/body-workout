package com.qawam.homeworkout.ui.animation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qawam.homeworkout.domain.model.Exercise
import com.qawam.homeworkout.domain.model.MuscleGroup
import com.qawam.homeworkout.ui.theme.GlassCard
import com.qawam.homeworkout.ui.theme.QawamColors
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * Interactive Glassmorphic Exercise Animation Card.
 * Draws a sleek articulated human figure in Compose Canvas with:
 * - Smooth keyframe interpolation at real exercise tempo
 * - Glowing target muscle aura
 * - Directional motion guide arrows
 * - ✓ Correct Form vs ✗ Common Mistake visual comparison toggle
 * - Slow-motion (0.5x) toggle
 */
@Composable
fun ExerciseAnimationCard(
    exercise: Exercise,
    modifier: Modifier = Modifier,
    canvasHeight: Dp = 230.dp,
    showControls: Boolean = true,
    useLowImpactBadge: Boolean = false
) {
    var slowMotion by remember(exercise.id) { mutableStateOf(false) }
    var showMistake by remember(exercise.id) { mutableStateOf(false) }

    val spec = remember(exercise.id) { ExerciseKeyframes.specFor(exercise.id) }
    val cycleDurationMs = remember(exercise.id, slowMotion) {
        val baseMs = (exercise.repTempoSeconds * 1000f).toInt().coerceIn(1200, 4200)
        if (slowMotion) (baseMs * 2.1f).toInt() else baseMs
    }

    val infiniteTransition = rememberInfiniteTransition(label = "exercise_${exercise.id}")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = cycleDurationMs, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase_${exercise.id}"
    )

    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.35f
    val activeKeyframes = if (showMistake) spec.mistakeKeyframes else spec.correctKeyframes
    // Muscle glow pulses strongest near peak contraction (phase ~ 0.5)
    val contractionPulse = (sin(phase * PI).toFloat()).coerceIn(0.25f, 1f)

    GlassCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 26.dp,
        contentPadding = PaddingValues(14.dp),
        accentTint = if (showMistake) QawamColors.CoralMistake else QawamColors.DeepTeal
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Top Status Row: ✓ Correct vs ✗ Mistake + Low-Impact badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (showMistake) QawamColors.CoralMistake.copy(alpha = 0.18f)
                            else QawamColors.VibrantEmerald.copy(alpha = 0.18f)
                        )
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (showMistake) Icons.Rounded.Cancel else Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = if (showMistake) QawamColors.CoralMistake else QawamColors.VibrantEmerald,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (showMistake) "✗ خطأ شائع: ${exercise.mistakeCueAr}" else "✓ الوضعية الصحيحة",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (showMistake) QawamColors.CoralMistake else QawamColors.VibrantEmerald,
                        maxLines = 1
                    )
                }

                if (useLowImpactBadge && exercise.hasJump) {
                    Text(
                        text = "بدون قفز",
                        style = MaterialTheme.typography.labelMedium,
                        color = QawamColors.DeepTeal,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(QawamColors.MintGlow.copy(alpha = 0.25f))
                            .padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Main Canvas Stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(canvasHeight)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = if (isDark) {
                                listOf(Color(0x66061E26), Color(0x880C2F3A))
                            } else {
                                listOf(Color(0xAAFFFFFF), Color(0x88D7EFE8))
                            }
                        )
                    )
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val pose = sampleKeyframes(activeKeyframes, phase, figureXScale())
                    drawEnvironmentProp(spec.prop, isDark)
                    drawFigureShadow(pose, isDark)
                    if (!showMistake) {
                        drawMotionArrows(spec.arrows, phase, isDark)
                    }
                    drawArticulatedCharacter(
                        pose = pose,
                        isDark = isDark,
                        isMistake = showMistake,
                        muscle = spec.targetMuscle,
                        pulse = contractionPulse
                    )
                }

                // Target muscle legend tag in bottom corner
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (isDark) Color(0xAA071D26) else Color(0xCCFFFFFF)
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    if (showMistake) QawamColors.CoralMistake else QawamColors.MuscleGlowHot
                                )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (showMistake) "منطقة الضغط الخاطئ" else "العضلة النشطة: ${spec.targetMuscle.labelAr}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            if (showControls) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ControlToggleButton(
                        label = if (slowMotion) "سرعة عادية 1x" else "إبطاء الحركة 0.5x",
                        icon = Icons.Rounded.SlowMotionVideo,
                        active = slowMotion,
                        activeColor = QawamColors.DeepTeal,
                        onClick = { slowMotion = !slowMotion },
                        modifier = Modifier.weight(1f)
                    )
                    ControlToggleButton(
                        label = if (showMistake) "اعرض الصحيح ✓" else "الخطأ الشائع ✗",
                        icon = Icons.Rounded.CompareArrows,
                        active = showMistake,
                        activeColor = QawamColors.CoralMistake,
                        onClick = { showMistake = !showMistake },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun ControlToggleButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    active: Boolean,
    activeColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg = if (active) activeColor.copy(alpha = 0.20f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
    val fg = if (active) activeColor else MaterialTheme.colorScheme.onSurface
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 9.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = fg,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = fg,
            maxLines = 1
        )
    }
}

/** Lightweight preview canvas for exercise library cards */
@Composable
fun MiniExercisePreviewCanvas(
    exerciseId: String,
    tempoSeconds: Float,
    modifier: Modifier = Modifier
) {
    val spec = remember(exerciseId) { ExerciseKeyframes.specFor(exerciseId) }
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.35f
    val infiniteTransition = rememberInfiniteTransition(label = "mini_$exerciseId")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween((tempoSeconds * 1000f).toInt().coerceIn(1400, 3800), easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "mini_phase_$exerciseId"
    )
    val pulse = (sin(phase * PI).toFloat()).coerceIn(0.3f, 1f)

    Canvas(modifier = modifier) {
        val pose = sampleKeyframes(spec.correctKeyframes, phase, figureXScale())
        drawEnvironmentProp(spec.prop, isDark)
        drawFigureShadow(pose, isDark)
        drawArticulatedCharacter(pose, isDark, isMistake = false, muscle = spec.targetMuscle, pulse = pulse)
    }
}

/**
 * The figure is drawn with one uniform scale so the body keeps human proportions
 * whatever the card's width (the old code stretched it sideways).
 */
private fun DrawScope.figureSpan(): Float = min(size.width, size.height * 1.1f)

private fun DrawScope.figureXScale(): Float = figureSpan() / size.height.coerceAtLeast(1f)

private fun DrawScope.mx(x: Float): Float = size.width * 0.5f + (x - 0.5f) * figureSpan()

private fun DrawScope.pt(j: JointPoint): Offset = Offset(mx(j.x), j.y * size.height)

private fun DrawScope.drawEnvironmentProp(prop: PropType, isDark: Boolean) {
    val floorY = size.height * 0.855f
    val matColor = if (isDark) Color(0xFF1E5559) else Color(0xFF9ED5C8)

    when (prop) {
        PropType.FLOOR_MAT, PropType.NONE -> {
            drawRoundRect(
                color = matColor.copy(alpha = 0.55f),
                topLeft = Offset(size.width * 0.08f, floorY),
                size = Size(size.width * 0.84f, size.height * 0.032f),
                cornerRadius = CornerRadius(12f, 12f)
            )
        }
        PropType.CHAIR_RIGHT -> {
            drawRoundRect(
                color = matColor.copy(alpha = 0.45f),
                topLeft = Offset(size.width * 0.08f, floorY),
                size = Size(size.width * 0.84f, size.height * 0.03f),
                cornerRadius = CornerRadius(10f, 10f)
            )
            // Sturdy step / chair on right
            val chairColor = if (isDark) Color(0xFF2D6A70) else Color(0xFF5FA8A0)
            drawRoundRect(
                color = chairColor.copy(alpha = 0.7f),
                topLeft = Offset(mx(0.56f), size.height * 0.635f),
                size = Size(mx(0.81f) - mx(0.56f), size.height * 0.045f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            drawLine(
                color = chairColor.copy(alpha = 0.8f),
                start = Offset(mx(0.59f), size.height * 0.675f),
                end = Offset(mx(0.59f), floorY),
                strokeWidth = 6f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = chairColor.copy(alpha = 0.8f),
                start = Offset(mx(0.78f), size.height * 0.675f),
                end = Offset(mx(0.78f), floorY),
                strokeWidth = 6f,
                cap = StrokeCap.Round
            )
        }
        PropType.WALL_RIGHT -> {
            drawRoundRect(
                color = matColor.copy(alpha = 0.45f),
                topLeft = Offset(size.width * 0.08f, floorY),
                size = Size(size.width * 0.80f, size.height * 0.03f),
                cornerRadius = CornerRadius(10f, 10f)
            )
            val wallColor = if (isDark) Color(0xFF275866) else Color(0xFF83B8B2)
            drawRoundRect(
                color = wallColor.copy(alpha = 0.65f),
                topLeft = Offset(mx(0.78f), size.height * 0.14f),
                size = Size(mx(0.84f) - mx(0.78f), floorY - size.height * 0.14f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }
    }
}

private fun DrawScope.drawMotionArrows(arrows: List<MotionArrow>, phase: Float, isDark: Boolean) {
    val arrowColor = if (isDark) QawamColors.MintGlow.copy(alpha = 0.65f) else QawamColors.DeepTeal.copy(alpha = 0.55f)
    val dashOffset = phase * 32f
    val dashEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), phase = -dashOffset)

    arrows.forEach { arrow ->
        val start = pt(arrow.start)
        val end = pt(arrow.end)
        drawLine(
            color = arrowColor,
            start = start,
            end = end,
            strokeWidth = 4f,
            cap = StrokeCap.Round,
            pathEffect = dashEffect
        )
        // Arrowhead
        val angle = atan2(end.y - start.y, end.x - start.x)
        val headLen = size.minDimension * 0.055f
        val p1 = Offset(
            end.x - headLen * cos(angle - 0.55f),
            end.y - headLen * sin(angle - 0.55f)
        )
        val p2 = Offset(
            end.x - headLen * cos(angle + 0.55f),
            end.y - headLen * sin(angle + 0.55f)
        )
        val headPath = Path().apply {
            moveTo(p1.x, p1.y)
            lineTo(end.x, end.y)
            lineTo(p2.x, p2.y)
        }
        drawPath(
            path = headPath,
            color = arrowColor,
            style = Stroke(width = 4.5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}


// ---------------------------------------------------------------------------------------
// Figure rendering: a solid, proportioned body (tapered limbs, shaped torso, head),
// far-side limbs in a darker shade for depth, and the target muscle lit on the body itself.
// ---------------------------------------------------------------------------------------

private class FigurePalette(val near: Color, val far: Color, val shadow: Color)

private fun figurePalette(isDark: Boolean, isMistake: Boolean): FigurePalette = when {
    isMistake -> FigurePalette(Color(0xFFFF8A7A), Color(0xFFB9574D), Color.Black.copy(alpha = 0.22f))
    isDark -> FigurePalette(Color(0xFFF4EFE8), Color(0xFF8FAEB0), Color.Black.copy(alpha = 0.28f))
    else -> FigurePalette(Color(0xFF16404A), Color(0xFF6E979C), Color(0xFF0E3A42).copy(alpha = 0.14f))
}

/** Tapered capsule between two joints (wider at [a], narrower at [b]). */
private fun DrawScope.drawLimb(a: Offset, b: Offset, halfA: Float, halfB: Float, color: Color) {
    val dx = b.x - a.x
    val dy = b.y - a.y
    val len = sqrt(dx * dx + dy * dy).coerceAtLeast(0.001f)
    val nx = -dy / len
    val ny = dx / len
    val path = Path().apply {
        moveTo(a.x + nx * halfA, a.y + ny * halfA)
        lineTo(b.x + nx * halfB, b.y + ny * halfB)
        lineTo(b.x - nx * halfB, b.y - ny * halfB)
        lineTo(a.x - nx * halfA, a.y - ny * halfA)
        close()
    }
    drawPath(path = path, color = color)
    drawCircle(color = color, radius = halfA, center = a)
    drawCircle(color = color, radius = halfB, center = b)
}

/** All body measurements derive from one unit so every exercise uses the same proportions. */
private class BodyGeometry(pose: Pose, scope: DrawScope) {
    val unit = scope.size.height / 100f
    val head: Offset
    val neck: Offset
    val pelvis: Offset
    val shoulderMid: Offset
    val lSh: Offset
    val rSh: Offset
    val lEl: Offset
    val rEl: Offset
    val lHa: Offset
    val rHa: Offset
    val lKn: Offset
    val rKn: Offset
    val lFt: Offset
    val rFt: Offset
    val spineX: Float
    val spineY: Float
    val normX: Float
    val normY: Float
    val chest: Float
    val waist: Float
    val hip: Float
    val isFrontView: Boolean

    val thighA = 5.0f * unit
    val thighB = 3.5f * unit
    val shinA = 3.4f * unit
    val shinB = 2.4f * unit
    val upperArmA = 2.9f * unit
    val upperArmB = 2.3f * unit
    val foreArmA = 2.3f * unit
    val foreArmB = 1.8f * unit
    val headRadius = 6.2f * unit
    val neckHalf = 2.3f * unit
    val cornerRadius = 2.6f * unit

    init {
        head = scope.pt(pose.head)
        neck = scope.pt(pose.neck)
        pelvis = scope.pt(pose.pelvis)
        lSh = scope.pt(pose.leftShoulder)
        rSh = scope.pt(pose.rightShoulder)
        lEl = scope.pt(pose.leftElbow)
        rEl = scope.pt(pose.rightElbow)
        lHa = scope.pt(pose.leftHand)
        rHa = scope.pt(pose.rightHand)
        lKn = scope.pt(pose.leftKnee)
        rKn = scope.pt(pose.rightKnee)
        lFt = scope.pt(pose.leftFoot)
        rFt = scope.pt(pose.rightFoot)
        shoulderMid = Offset((lSh.x + rSh.x) * 0.5f, (lSh.y + rSh.y) * 0.5f)
        val dx = shoulderMid.x - pelvis.x
        val dy = shoulderMid.y - pelvis.y
        val len = sqrt(dx * dx + dy * dy).coerceAtLeast(0.001f)
        spineX = dx
        spineY = dy
        normX = -dy / len
        normY = dx / len
        val shoulderGap = (rSh - lSh).getDistance()
        chest = max(6.0f * unit, shoulderGap * 0.5f + upperArmA * 0.7f)
        hip = max(5.6f * unit, chest * 0.82f)
        waist = max(4.8f * unit, chest * 0.72f)
        isFrontView = chest > 6.5f * unit
    }

    /** Point on the torso: [t] 0 = hips, 1 = shoulders; [side] -1..1 across the body. */
    fun torsoAt(t: Float, halfWidth: Float, side: Float): Offset = Offset(
        pelvis.x + spineX * t + normX * halfWidth * side,
        pelvis.y + spineY * t + normY * halfWidth * side
    )

    /** In front/back views the legs start at the hip joints, not at one centre point. */
    fun hipJoint(knee: Offset): Offset {
        if (!isFrontView) return pelvis
        val side = if ((knee.x - pelvis.x) * normX + (knee.y - pelvis.y) * normY >= 0f) 1f else -1f
        return Offset(pelvis.x + normX * hip * 0.5f * side, pelvis.y + normY * hip * 0.5f * side)
    }

    fun torsoOutline(scale: Float = 1f, from: Float = -0.02f, to: Float = 1f): Path {
        val h = max(hip * scale - cornerRadius, 0.5f)
        val w = max(waist * scale - cornerRadius, 0.5f)
        val c = max(chest * scale - cornerRadius, 0.5f)
        val stations = listOf(
            Pair(from, h),
            Pair(lerpF(from, to, 0.47f), w),
            Pair(lerpF(from, to, 0.82f), c),
            Pair(to, c * 0.9f)
        )
        val path = Path()
        stations.forEachIndexed { i, (t, half) ->
            val p = torsoAt(t, half, 1f)
            if (i == 0) path.moveTo(p.x, p.y) else path.lineTo(p.x, p.y)
        }
        stations.asReversed().forEach { (t, half) ->
            val p = torsoAt(t, half, -1f)
            path.lineTo(p.x, p.y)
        }
        path.close()
        return path
    }
}

private fun lerpF(a: Float, b: Float, t: Float): Float = a + (b - a) * t

private fun DrawScope.drawFigureShadow(pose: Pose, isDark: Boolean) {
    val xs = listOf(
        pose.head.x, pose.pelvis.x, pose.leftHand.x, pose.rightHand.x,
        pose.leftFoot.x, pose.rightFoot.x, pose.leftKnee.x, pose.rightKnee.x
    ).map { mx(it) }
    val left = xs.minOrNull() ?: return
    val right = xs.maxOrNull() ?: return
    val floorY = size.height * 0.855f
    val pad = size.height * 0.04f
    drawOval(
        color = if (isDark) Color.Black.copy(alpha = 0.26f) else Color(0xFF0E3A42).copy(alpha = 0.12f),
        topLeft = Offset(left - pad, floorY - size.height * 0.012f),
        size = Size(right - left + pad * 2f, size.height * 0.032f)
    )
}

private fun DrawScope.drawArticulatedCharacter(
    pose: Pose,
    isDark: Boolean,
    isMistake: Boolean,
    muscle: MuscleGroup,
    pulse: Float
) {
    val g = BodyGeometry(pose, this)
    val palette = figurePalette(isDark, isMistake)
    val glow = if (isMistake) QawamColors.CoralMistake else QawamColors.MuscleGlowHot
    val u = g.unit

    // Soft halo behind the working muscle
    val haloCenters: List<Offset> = when (muscle) {
        MuscleGroup.ABS, MuscleGroup.OBLIQUES, MuscleGroup.LOWER_BACK, MuscleGroup.CARDIO_FULL ->
            listOf(g.torsoAt(0.42f, 0f, 0f))
        MuscleGroup.GLUTES -> listOf(g.pelvis)
        MuscleGroup.QUADS, MuscleGroup.HAMSTRINGS, MuscleGroup.INNER_THIGHS -> listOf(
            Offset((g.pelvis.x + g.lKn.x) * 0.5f, (g.pelvis.y + g.lKn.y) * 0.5f),
            Offset((g.pelvis.x + g.rKn.x) * 0.5f, (g.pelvis.y + g.rKn.y) * 0.5f)
        )
    }
    val haloRadius = (13f + 4f * pulse) * u
    haloCenters.forEach { c ->
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(glow.copy(alpha = 0.42f * pulse), glow.copy(alpha = 0.12f * pulse), Color.Transparent),
                center = c,
                radius = haloRadius
            ),
            radius = haloRadius,
            center = c
        )
    }

    fun leg(knee: Offset, foot: Offset, color: Color) {
        val hipJ = g.hipJoint(knee)
        drawLimb(hipJ, knee, g.thighA, g.thighB, color)
        drawLimb(knee, foot, g.shinA, g.shinB, color)
        drawOval(color = color, topLeft = Offset(foot.x - 2.4f * u, foot.y - 1.8f * u), size = Size(4.8f * u, 3.6f * u))
    }

    fun arm(shoulder: Offset, elbow: Offset, hand: Offset, color: Color) {
        drawLimb(shoulder, elbow, g.upperArmA, g.upperArmB, color)
        drawLimb(elbow, hand, g.foreArmA, g.foreArmB, color)
        drawCircle(color = color, radius = 2.0f * u, center = hand)
    }

    // 1) Far side (left) limbs, darker for depth
    arm(g.lSh, g.lEl, g.lHa, palette.far)
    leg(g.lKn, g.lFt, palette.far)

    // 2) Torso with rounded corners
    val torso = g.torsoOutline()
    drawPath(path = torso, color = palette.near)
    drawPath(
        path = torso,
        color = palette.near,
        style = Stroke(width = g.cornerRadius * 2f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
    if (!g.isFrontView) {
        drawCircle(color = palette.near, radius = g.hip, center = g.pelvis)
        drawCircle(color = palette.near, radius = g.chest * 0.9f, center = g.shoulderMid)
    }

    // 3) Neck and head
    drawLimb(g.neck, g.head, g.neckHalf, g.neckHalf, palette.near)
    drawCircle(color = palette.near, radius = g.headRadius, center = g.head)

    // 4) Working muscle lit on the body itself
    val muscleColor = glow.copy(alpha = 0.50f + 0.35f * pulse)
    when (muscle) {
        MuscleGroup.ABS, MuscleGroup.OBLIQUES, MuscleGroup.LOWER_BACK, MuscleGroup.CARDIO_FULL -> {
            val core = g.torsoOutline(scale = 0.85f, from = 0.12f, to = 0.72f)
            drawPath(path = core, color = muscleColor)
            drawPath(
                path = core,
                color = muscleColor,
                style = Stroke(width = g.cornerRadius * 2f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
        MuscleGroup.GLUTES -> {
            drawCircle(color = muscleColor, radius = min(g.hip, 6.0f * u) * 1.05f, center = g.pelvis)
            listOf(g.lKn, g.rKn).forEach { knee ->
                val hipJ = g.hipJoint(knee)
                val upper = Offset(lerpF(hipJ.x, knee.x, 0.35f), lerpF(hipJ.y, knee.y, 0.35f))
                drawLimb(hipJ, upper, g.thighA * 0.95f, g.thighA * 0.85f, muscleColor)
            }
        }
        MuscleGroup.QUADS, MuscleGroup.HAMSTRINGS, MuscleGroup.INNER_THIGHS -> {
            listOf(g.lKn, g.rKn).forEach { knee ->
                val hipJ = g.hipJoint(knee)
                val lower = Offset(lerpF(hipJ.x, knee.x, 0.85f), lerpF(hipJ.y, knee.y, 0.85f))
                drawLimb(hipJ, lower, g.thighA * 0.92f, g.thighB * 0.95f, muscleColor)
            }
        }
    }

    // 5) Near side (right) limbs on top
    leg(g.rKn, g.rFt, palette.near)
    arm(g.rSh, g.rEl, g.rHa, palette.near)
}
