package com.qawam.homeworkout.ui.animation

import com.qawam.homeworkout.domain.model.MuscleGroup
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class JointPoint(val x: Float, val y: Float)

data class Pose(
    val head: JointPoint,
    val neck: JointPoint,
    val leftShoulder: JointPoint,
    val rightShoulder: JointPoint,
    val leftElbow: JointPoint,
    val rightElbow: JointPoint,
    val leftHand: JointPoint,
    val rightHand: JointPoint,
    val pelvis: JointPoint,
    val leftKnee: JointPoint,
    val rightKnee: JointPoint,
    val leftFoot: JointPoint,
    val rightFoot: JointPoint
)

enum class PropType {
    FLOOR_MAT,
    CHAIR_RIGHT,
    WALL_RIGHT,
    NONE
}

data class MotionArrow(
    val start: JointPoint,
    val end: JointPoint
)

data class ExerciseAnimationSpec(
    val prop: PropType,
    val correctKeyframes: List<Pose>,
    val mistakeKeyframes: List<Pose>,
    val arrows: List<MotionArrow>,
    val targetMuscle: MuscleGroup
)

private fun lerp(a: Float, b: Float, t: Float): Float = a + (b - a) * t

private fun lerpPoint(a: JointPoint, b: JointPoint, t: Float): JointPoint =
    JointPoint(lerp(a.x, b.x, t), lerp(a.y, b.y, t))

private inline fun Pose.mapJoints(f: (JointPoint) -> JointPoint): Pose = Pose(
    head = f(head),
    neck = f(neck),
    leftShoulder = f(leftShoulder),
    rightShoulder = f(rightShoulder),
    leftElbow = f(leftElbow),
    rightElbow = f(rightElbow),
    leftHand = f(leftHand),
    rightHand = f(rightHand),
    pelvis = f(pelvis),
    leftKnee = f(leftKnee),
    rightKnee = f(rightKnee),
    leftFoot = f(leftFoot),
    rightFoot = f(rightFoot)
)

/** Eases each movement with a short hold at both ends so the pose "settles" like a real rep. */
private fun holdEase(rawT: Float): Float {
    val t = ((rawT - 0.08f) / 0.84f).coerceIn(0f, 1f)
    return (1f - cos(t * PI.toFloat())) * 0.5f
}

/**
 * Rotates a bone from its pose-A direction to its pose-B direction around the (already
 * interpolated) parent joint. Bones keep their length instead of shrinking mid-motion,
 * which is what made the old figure look broken.
 */
private fun rotateBone(
    parentNow: JointPoint,
    aParent: JointPoint,
    aChild: JointPoint,
    bParent: JointPoint,
    bChild: JointPoint,
    t: Float
): JointPoint {
    val ax = aChild.x - aParent.x
    val ay = aChild.y - aParent.y
    val bx = bChild.x - bParent.x
    val by = bChild.y - bParent.y
    val lenA = sqrt(ax * ax + ay * ay)
    val lenB = sqrt(bx * bx + by * by)
    val angA = atan2(ay, ax)
    val angB = atan2(by, bx)
    var delta = angB - angA
    val twoPi = (2.0 * PI).toFloat()
    while (delta > PI.toFloat()) delta -= twoPi
    while (delta < -PI.toFloat()) delta += twoPi
    val ang = angA + delta * t
    val len = lerp(lenA, lenB, t)
    return JointPoint(parentNow.x + len * cos(ang), parentNow.y + len * sin(ang))
}

/**
 * Interpolates two keyframes joint-by-joint along the skeleton (pelvis -> spine -> limbs).
 * [xScale] is the drawing width-to-height ratio of the figure so angles are computed
 * in true screen proportions.
 */
fun lerpPose(a: Pose, b: Pose, rawT: Float, xScale: Float = 1f): Pose {
    val t = holdEase(rawT)
    val xs = xScale.coerceAtLeast(0.01f)
    val pa = a.mapJoints { JointPoint((it.x - 0.5f) * xs, it.y) }
    val pb = b.mapJoints { JointPoint((it.x - 0.5f) * xs, it.y) }

    val pelvis = lerpPoint(pa.pelvis, pb.pelvis, t)
    val neck = rotateBone(pelvis, pa.pelvis, pa.neck, pb.pelvis, pb.neck, t)
    val head = rotateBone(neck, pa.neck, pa.head, pb.neck, pb.head, t)
    val lSh = rotateBone(neck, pa.neck, pa.leftShoulder, pb.neck, pb.leftShoulder, t)
    val rSh = rotateBone(neck, pa.neck, pa.rightShoulder, pb.neck, pb.rightShoulder, t)
    val lEl = rotateBone(lSh, pa.leftShoulder, pa.leftElbow, pb.leftShoulder, pb.leftElbow, t)
    val rEl = rotateBone(rSh, pa.rightShoulder, pa.rightElbow, pb.rightShoulder, pb.rightElbow, t)
    val lHa = rotateBone(lEl, pa.leftElbow, pa.leftHand, pb.leftElbow, pb.leftHand, t)
    val rHa = rotateBone(rEl, pa.rightElbow, pa.rightHand, pb.rightElbow, pb.rightHand, t)
    val lKn = rotateBone(pelvis, pa.pelvis, pa.leftKnee, pb.pelvis, pb.leftKnee, t)
    val rKn = rotateBone(pelvis, pa.pelvis, pa.rightKnee, pb.pelvis, pb.rightKnee, t)
    val lFt = rotateBone(lKn, pa.leftKnee, pa.leftFoot, pb.leftKnee, pb.leftFoot, t)
    val rFt = rotateBone(rKn, pa.rightKnee, pa.rightFoot, pb.rightKnee, pb.rightFoot, t)

    val mixed = Pose(
        head = head,
        neck = neck,
        leftShoulder = lSh,
        rightShoulder = rSh,
        leftElbow = lEl,
        rightElbow = rEl,
        leftHand = lHa,
        rightHand = rHa,
        pelvis = pelvis,
        leftKnee = lKn,
        rightKnee = rKn,
        leftFoot = lFt,
        rightFoot = rFt
    )
    return mixed.mapJoints { JointPoint(it.x / xs + 0.5f, it.y) }
}

fun sampleKeyframes(keyframes: List<Pose>, phase: Float, xScale: Float = 1f): Pose {
    if (keyframes.isEmpty()) error("Keyframes cannot be empty")
    if (keyframes.size == 1) return keyframes.first()
    val wrapped = phase.coerceIn(0f, 0.9999f)
    val scaled = wrapped * keyframes.size
    val idx = scaled.toInt().coerceIn(0, keyframes.lastIndex)
    val nextIdx = (idx + 1) % keyframes.size
    val localT = scaled - idx
    return lerpPose(keyframes[idx], keyframes[nextIdx], localT, xScale)
}
