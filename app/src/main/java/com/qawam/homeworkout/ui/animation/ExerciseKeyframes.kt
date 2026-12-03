package com.qawam.homeworkout.ui.animation

import com.qawam.homeworkout.domain.model.MuscleGroup

/**
 * Hand-crafted biomechanical keyframe animations for all 26 exercises.
 * Every exercise defines both its CORRECT form keyframes and its COMMON MISTAKE keyframes,
 * plus directional guide arrows and glowing target muscle region.
 */
object ExerciseKeyframes {

    private fun p(x: Float, y: Float) = JointPoint(x, y)

    /** Helper for side-view poses where left & right shoulders share similar coordinates */
    private fun sidePose(
        head: JointPoint,
        neck: JointPoint,
        shoulder: JointPoint,
        lElbow: JointPoint,
        rElbow: JointPoint,
        lHand: JointPoint,
        rHand: JointPoint,
        pelvis: JointPoint,
        lKnee: JointPoint,
        rKnee: JointPoint,
        lFoot: JointPoint,
        rFoot: JointPoint
    ) = Pose(
        head = head,
        neck = neck,
        leftShoulder = shoulder,
        rightShoulder = p(shoulder.x + 0.015f, shoulder.y + 0.01f),
        leftElbow = lElbow,
        rightElbow = rElbow,
        leftHand = lHand,
        rightHand = rHand,
        pelvis = pelvis,
        leftKnee = lKnee,
        rightKnee = rKnee,
        leftFoot = lFoot,
        rightFoot = rFoot
    )

    private val specs: Map<String, ExerciseAnimationSpec> = mapOf(
        // ==================== 1. CRUNCH ====================
        "crunch" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.ABS,
            arrows = listOf(MotionArrow(p(0.28f, 0.68f), p(0.38f, 0.50f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.26f, 0.70f), rElbow = p(0.28f, 0.72f),
                    lHand = p(0.21f, 0.74f), rHand = p(0.22f, 0.75f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.67f, 0.62f), rKnee = p(0.69f, 0.63f),
                    lFoot = p(0.79f, 0.83f), rFoot = p(0.81f, 0.83f)
                ),
                sidePose(
                    head = p(0.29f, 0.56f), neck = p(0.34f, 0.63f), shoulder = p(0.37f, 0.67f),
                    lElbow = p(0.39f, 0.57f), rElbow = p(0.41f, 0.58f),
                    lHand = p(0.31f, 0.57f), rHand = p(0.33f, 0.58f),
                    pelvis = p(0.53f, 0.82f),
                    lKnee = p(0.67f, 0.62f), rKnee = p(0.69f, 0.63f),
                    lFoot = p(0.79f, 0.83f), rFoot = p(0.81f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.26f, 0.70f), rElbow = p(0.28f, 0.72f),
                    lHand = p(0.20f, 0.76f), rHand = p(0.21f, 0.77f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.67f, 0.62f), rKnee = p(0.69f, 0.63f),
                    lFoot = p(0.79f, 0.83f), rFoot = p(0.81f, 0.83f)
                ),
                // Mistake: yanking chin/neck sharply forward while shoulders stay low
                sidePose(
                    head = p(0.34f, 0.67f), neck = p(0.29f, 0.75f), shoulder = p(0.31f, 0.78f),
                    lElbow = p(0.43f, 0.67f), rElbow = p(0.44f, 0.69f),
                    lHand = p(0.30f, 0.69f), rHand = p(0.31f, 0.70f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.67f, 0.62f), rKnee = p(0.69f, 0.63f),
                    lFoot = p(0.79f, 0.83f), rFoot = p(0.81f, 0.83f)
                )
            )
        ),

        // ==================== 2. PLANK ====================
        "plank" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.ABS,
            arrows = listOf(MotionArrow(p(0.48f, 0.73f), p(0.48f, 0.60f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.21f, 0.56f), neck = p(0.27f, 0.59f), shoulder = p(0.31f, 0.60f),
                    lElbow = p(0.31f, 0.81f), rElbow = p(0.33f, 0.82f),
                    lHand = p(0.20f, 0.82f), rHand = p(0.22f, 0.83f),
                    pelvis = p(0.54f, 0.63f),
                    lKnee = p(0.70f, 0.72f), rKnee = p(0.71f, 0.73f),
                    lFoot = p(0.85f, 0.82f), rFoot = p(0.86f, 0.83f)
                ),
                sidePose(
                    head = p(0.21f, 0.55f), neck = p(0.27f, 0.58f), shoulder = p(0.31f, 0.59f),
                    lElbow = p(0.31f, 0.81f), rElbow = p(0.33f, 0.82f),
                    lHand = p(0.20f, 0.82f), rHand = p(0.22f, 0.83f),
                    pelvis = p(0.54f, 0.61f),
                    lKnee = p(0.70f, 0.71f), rKnee = p(0.71f, 0.72f),
                    lFoot = p(0.85f, 0.82f), rFoot = p(0.86f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: sagging hips & arched lower back
                sidePose(
                    head = p(0.22f, 0.53f), neck = p(0.27f, 0.58f), shoulder = p(0.31f, 0.60f),
                    lElbow = p(0.31f, 0.81f), rElbow = p(0.33f, 0.82f),
                    lHand = p(0.20f, 0.82f), rHand = p(0.22f, 0.83f),
                    pelvis = p(0.54f, 0.76f),
                    lKnee = p(0.71f, 0.79f), rKnee = p(0.72f, 0.80f),
                    lFoot = p(0.85f, 0.82f), rFoot = p(0.86f, 0.83f)
                ),
                sidePose(
                    head = p(0.22f, 0.52f), neck = p(0.27f, 0.58f), shoulder = p(0.31f, 0.60f),
                    lElbow = p(0.31f, 0.81f), rElbow = p(0.33f, 0.82f),
                    lHand = p(0.20f, 0.82f), rHand = p(0.22f, 0.83f),
                    pelvis = p(0.54f, 0.79f),
                    lKnee = p(0.71f, 0.80f), rKnee = p(0.72f, 0.81f),
                    lFoot = p(0.85f, 0.82f), rFoot = p(0.86f, 0.83f)
                )
            )
        ),

        // ==================== 3. SIDE PLANK ====================
        "side_plank" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.OBLIQUES,
            arrows = listOf(MotionArrow(p(0.52f, 0.76f), p(0.52f, 0.58f))),
            correctKeyframes = listOf(
                Pose(
                    head = p(0.23f, 0.53f), neck = p(0.29f, 0.57f),
                    leftShoulder = p(0.32f, 0.61f), rightShoulder = p(0.32f, 0.53f),
                    leftElbow = p(0.32f, 0.81f), rightElbow = p(0.33f, 0.37f),
                    leftHand = p(0.22f, 0.82f), rightHand = p(0.33f, 0.24f),
                    pelvis = p(0.55f, 0.64f),
                    leftKnee = p(0.71f, 0.73f), rightKnee = p(0.71f, 0.70f),
                    leftFoot = p(0.85f, 0.82f), rightFoot = p(0.85f, 0.79f)
                ),
                Pose(
                    head = p(0.23f, 0.51f), neck = p(0.29f, 0.55f),
                    leftShoulder = p(0.32f, 0.59f), rightShoulder = p(0.32f, 0.51f),
                    leftElbow = p(0.32f, 0.81f), rightElbow = p(0.33f, 0.35f),
                    leftHand = p(0.22f, 0.82f), rightHand = p(0.33f, 0.22f),
                    pelvis = p(0.55f, 0.61f),
                    leftKnee = p(0.71f, 0.72f), rightKnee = p(0.71f, 0.69f),
                    leftFoot = p(0.85f, 0.82f), rightFoot = p(0.85f, 0.79f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: hips dropping toward the floor
                Pose(
                    head = p(0.23f, 0.56f), neck = p(0.29f, 0.60f),
                    leftShoulder = p(0.32f, 0.62f), rightShoulder = p(0.32f, 0.54f),
                    leftElbow = p(0.32f, 0.81f), rightElbow = p(0.36f, 0.42f),
                    leftHand = p(0.22f, 0.82f), rightHand = p(0.41f, 0.31f),
                    pelvis = p(0.55f, 0.78f),
                    leftKnee = p(0.71f, 0.80f), rightKnee = p(0.71f, 0.77f),
                    leftFoot = p(0.85f, 0.82f), rightFoot = p(0.85f, 0.79f)
                ),
                Pose(
                    head = p(0.23f, 0.57f), neck = p(0.29f, 0.61f),
                    leftShoulder = p(0.32f, 0.63f), rightShoulder = p(0.32f, 0.55f),
                    leftElbow = p(0.32f, 0.81f), rightElbow = p(0.38f, 0.44f),
                    leftHand = p(0.22f, 0.82f), rightHand = p(0.44f, 0.33f),
                    pelvis = p(0.55f, 0.81f),
                    leftKnee = p(0.71f, 0.81f), rightKnee = p(0.71f, 0.78f),
                    leftFoot = p(0.85f, 0.82f), rightFoot = p(0.85f, 0.79f)
                )
            )
        ),

        // ==================== 4. DEAD BUG ====================
        "dead_bug" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.ABS,
            arrows = listOf(
                MotionArrow(p(0.33f, 0.48f), p(0.16f, 0.68f)),
                MotionArrow(p(0.68f, 0.54f), p(0.86f, 0.72f))
            ),
            correctKeyframes = listOf(
                // Tabletop start
                sidePose(
                    head = p(0.20f, 0.78f), neck = p(0.27f, 0.80f), shoulder = p(0.31f, 0.80f),
                    lElbow = p(0.31f, 0.64f), rElbow = p(0.33f, 0.64f),
                    lHand = p(0.31f, 0.49f), rHand = p(0.33f, 0.49f),
                    pelvis = p(0.55f, 0.82f),
                    lKnee = p(0.55f, 0.60f), rKnee = p(0.57f, 0.60f),
                    lFoot = p(0.72f, 0.60f), rFoot = p(0.74f, 0.60f)
                ),
                // Opposite arm & leg extended while lower back stays flat
                sidePose(
                    head = p(0.20f, 0.78f), neck = p(0.27f, 0.80f), shoulder = p(0.31f, 0.80f),
                    lElbow = p(0.19f, 0.74f), rElbow = p(0.33f, 0.64f),
                    lHand = p(0.10f, 0.75f), rHand = p(0.33f, 0.49f),
                    pelvis = p(0.55f, 0.82f),
                    lKnee = p(0.55f, 0.60f), rKnee = p(0.72f, 0.77f),
                    lFoot = p(0.72f, 0.60f), rFoot = p(0.88f, 0.76f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.20f, 0.78f), neck = p(0.27f, 0.80f), shoulder = p(0.31f, 0.80f),
                    lElbow = p(0.31f, 0.64f), rElbow = p(0.33f, 0.64f),
                    lHand = p(0.31f, 0.49f), rHand = p(0.33f, 0.49f),
                    pelvis = p(0.55f, 0.82f),
                    lKnee = p(0.55f, 0.60f), rKnee = p(0.57f, 0.60f),
                    lFoot = p(0.72f, 0.60f), rFoot = p(0.74f, 0.60f)
                ),
                // Mistake: lower back arches high off floor
                sidePose(
                    head = p(0.20f, 0.78f), neck = p(0.27f, 0.80f), shoulder = p(0.31f, 0.79f),
                    lElbow = p(0.19f, 0.74f), rElbow = p(0.33f, 0.64f),
                    lHand = p(0.10f, 0.75f), rHand = p(0.33f, 0.49f),
                    pelvis = p(0.55f, 0.71f),
                    lKnee = p(0.60f, 0.56f), rKnee = p(0.73f, 0.78f),
                    lFoot = p(0.76f, 0.58f), rFoot = p(0.89f, 0.82f)
                )
            )
        ),

        // ==================== 5. BICYCLE CRUNCH ====================
        "bicycle_crunch" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.OBLIQUES,
            arrows = listOf(MotionArrow(p(0.36f, 0.58f), p(0.56f, 0.58f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.26f, 0.60f), neck = p(0.31f, 0.66f), shoulder = p(0.35f, 0.70f),
                    lElbow = p(0.45f, 0.60f), rElbow = p(0.24f, 0.66f),
                    lHand = p(0.31f, 0.58f), rHand = p(0.25f, 0.62f),
                    pelvis = p(0.53f, 0.81f),
                    lKnee = p(0.51f, 0.59f), rKnee = p(0.71f, 0.74f),
                    lFoot = p(0.65f, 0.66f), rFoot = p(0.87f, 0.72f)
                ),
                sidePose(
                    head = p(0.26f, 0.60f), neck = p(0.31f, 0.66f), shoulder = p(0.35f, 0.70f),
                    lElbow = p(0.24f, 0.66f), rElbow = p(0.45f, 0.60f),
                    lHand = p(0.25f, 0.62f), rHand = p(0.31f, 0.58f),
                    pelvis = p(0.53f, 0.81f),
                    lKnee = p(0.71f, 0.74f), rKnee = p(0.51f, 0.59f),
                    lFoot = p(0.87f, 0.72f), rFoot = p(0.65f, 0.66f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: elbows collapsed inward pulling head, legs barely extending
                sidePose(
                    head = p(0.33f, 0.67f), neck = p(0.30f, 0.74f), shoulder = p(0.32f, 0.78f),
                    lElbow = p(0.44f, 0.68f), rElbow = p(0.42f, 0.70f),
                    lHand = p(0.33f, 0.68f), rHand = p(0.33f, 0.69f),
                    pelvis = p(0.53f, 0.81f),
                    lKnee = p(0.60f, 0.64f), rKnee = p(0.66f, 0.66f),
                    lFoot = p(0.72f, 0.73f), rFoot = p(0.78f, 0.75f)
                ),
                sidePose(
                    head = p(0.35f, 0.66f), neck = p(0.30f, 0.74f), shoulder = p(0.32f, 0.78f),
                    lElbow = p(0.46f, 0.67f), rElbow = p(0.44f, 0.69f),
                    lHand = p(0.35f, 0.67f), rHand = p(0.35f, 0.68f),
                    pelvis = p(0.53f, 0.81f),
                    lKnee = p(0.66f, 0.66f), rKnee = p(0.60f, 0.64f),
                    lFoot = p(0.78f, 0.75f), rFoot = p(0.72f, 0.73f)
                )
            )
        ),

        // ==================== 6. LEG RAISES ====================
        "leg_raises" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.ABS,
            arrows = listOf(MotionArrow(p(0.80f, 0.72f), p(0.62f, 0.36f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.38f, 0.82f), rElbow = p(0.39f, 0.82f),
                    lHand = p(0.49f, 0.82f), rHand = p(0.50f, 0.82f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.70f, 0.76f), rKnee = p(0.71f, 0.76f),
                    lFoot = p(0.87f, 0.72f), rFoot = p(0.88f, 0.72f)
                ),
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.38f, 0.82f), rElbow = p(0.39f, 0.82f),
                    lHand = p(0.49f, 0.82f), rHand = p(0.50f, 0.82f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.54f, 0.56f), rKnee = p(0.55f, 0.56f),
                    lFoot = p(0.55f, 0.31f), rFoot = p(0.56f, 0.31f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: lower back arches sharply off floor when lowering legs
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.79f),
                    lElbow = p(0.38f, 0.82f), rElbow = p(0.39f, 0.82f),
                    lHand = p(0.49f, 0.82f), rHand = p(0.50f, 0.82f),
                    pelvis = p(0.52f, 0.70f),
                    lKnee = p(0.70f, 0.80f), rKnee = p(0.71f, 0.80f),
                    lFoot = p(0.87f, 0.83f), rFoot = p(0.88f, 0.83f)
                ),
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.38f, 0.82f), rElbow = p(0.39f, 0.82f),
                    lHand = p(0.49f, 0.82f), rHand = p(0.50f, 0.82f),
                    pelvis = p(0.52f, 0.76f),
                    lKnee = p(0.58f, 0.54f), rKnee = p(0.59f, 0.54f),
                    lFoot = p(0.62f, 0.33f), rFoot = p(0.63f, 0.33f)
                )
            )
        ),

        // ==================== 7. MOUNTAIN CLIMBERS ====================
        "mountain_climbers" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.ABS,
            arrows = listOf(MotionArrow(p(0.66f, 0.68f), p(0.44f, 0.62f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.21f, 0.43f), neck = p(0.27f, 0.48f), shoulder = p(0.30f, 0.51f),
                    lElbow = p(0.30f, 0.67f), rElbow = p(0.32f, 0.67f),
                    lHand = p(0.30f, 0.82f), rHand = p(0.32f, 0.82f),
                    pelvis = p(0.54f, 0.58f),
                    lKnee = p(0.44f, 0.67f), rKnee = p(0.70f, 0.70f),
                    lFoot = p(0.51f, 0.80f), rFoot = p(0.85f, 0.82f)
                ),
                sidePose(
                    head = p(0.21f, 0.43f), neck = p(0.27f, 0.48f), shoulder = p(0.30f, 0.51f),
                    lElbow = p(0.30f, 0.67f), rElbow = p(0.32f, 0.67f),
                    lHand = p(0.30f, 0.82f), rHand = p(0.32f, 0.82f),
                    pelvis = p(0.54f, 0.58f),
                    lKnee = p(0.70f, 0.70f), rKnee = p(0.44f, 0.67f),
                    lFoot = p(0.85f, 0.82f), rFoot = p(0.51f, 0.80f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: piked hips bouncing high up
                sidePose(
                    head = p(0.23f, 0.50f), neck = p(0.29f, 0.53f), shoulder = p(0.33f, 0.54f),
                    lElbow = p(0.31f, 0.68f), rElbow = p(0.33f, 0.68f),
                    lHand = p(0.30f, 0.82f), rHand = p(0.32f, 0.82f),
                    pelvis = p(0.56f, 0.37f),
                    lKnee = p(0.50f, 0.60f), rKnee = p(0.70f, 0.60f),
                    lFoot = p(0.56f, 0.79f), rFoot = p(0.84f, 0.82f)
                ),
                sidePose(
                    head = p(0.23f, 0.49f), neck = p(0.29f, 0.52f), shoulder = p(0.33f, 0.53f),
                    lElbow = p(0.31f, 0.68f), rElbow = p(0.33f, 0.68f),
                    lHand = p(0.30f, 0.82f), rHand = p(0.32f, 0.82f),
                    pelvis = p(0.56f, 0.34f),
                    lKnee = p(0.70f, 0.60f), rKnee = p(0.50f, 0.60f),
                    lFoot = p(0.84f, 0.82f), rFoot = p(0.56f, 0.79f)
                )
            )
        ),

        // ==================== 8. RUSSIAN TWIST ====================
        "russian_twist" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.OBLIQUES,
            arrows = listOf(MotionArrow(p(0.34f, 0.56f), p(0.58f, 0.56f))),
            correctKeyframes = listOf(
                Pose(
                    head = p(0.36f, 0.41f), neck = p(0.39f, 0.48f),
                    leftShoulder = p(0.36f, 0.52f), rightShoulder = p(0.45f, 0.53f),
                    leftElbow = p(0.34f, 0.63f), rightElbow = p(0.43f, 0.63f),
                    leftHand = p(0.38f, 0.66f), rightHand = p(0.40f, 0.66f),
                    pelvis = p(0.49f, 0.79f),
                    leftKnee = p(0.65f, 0.61f), rightKnee = p(0.68f, 0.62f),
                    leftFoot = p(0.78f, 0.82f), rightFoot = p(0.80f, 0.82f)
                ),
                Pose(
                    head = p(0.37f, 0.41f), neck = p(0.40f, 0.48f),
                    leftShoulder = p(0.46f, 0.53f), rightShoulder = p(0.37f, 0.52f),
                    leftElbow = p(0.56f, 0.63f), rightElbow = p(0.49f, 0.63f),
                    leftHand = p(0.58f, 0.66f), rightHand = p(0.56f, 0.66f),
                    pelvis = p(0.49f, 0.79f),
                    leftKnee = p(0.65f, 0.61f), rightKnee = p(0.68f, 0.62f),
                    leftFoot = p(0.78f, 0.82f), rightFoot = p(0.80f, 0.82f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: hunched spine collapsing forward
                Pose(
                    head = p(0.48f, 0.52f), neck = p(0.45f, 0.58f),
                    leftShoulder = p(0.43f, 0.61f), rightShoulder = p(0.47f, 0.61f),
                    leftElbow = p(0.45f, 0.71f), rightElbow = p(0.49f, 0.71f),
                    leftHand = p(0.41f, 0.74f), rightHand = p(0.43f, 0.74f),
                    pelvis = p(0.49f, 0.79f),
                    leftKnee = p(0.65f, 0.61f), rightKnee = p(0.68f, 0.62f),
                    leftFoot = p(0.78f, 0.82f), rightFoot = p(0.80f, 0.82f)
                ),
                Pose(
                    head = p(0.48f, 0.52f), neck = p(0.45f, 0.58f),
                    leftShoulder = p(0.43f, 0.61f), rightShoulder = p(0.47f, 0.61f),
                    leftElbow = p(0.52f, 0.71f), rightElbow = p(0.55f, 0.71f),
                    leftHand = p(0.56f, 0.74f), rightHand = p(0.58f, 0.74f),
                    pelvis = p(0.49f, 0.79f),
                    leftKnee = p(0.65f, 0.61f), rightKnee = p(0.68f, 0.62f),
                    leftFoot = p(0.78f, 0.82f), rightFoot = p(0.80f, 0.82f)
                )
            )
        ),

        // ==================== 9. BIRD DOG ====================
        "bird_dog" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.LOWER_BACK,
            arrows = listOf(
                MotionArrow(p(0.28f, 0.52f), p(0.12f, 0.52f)),
                MotionArrow(p(0.70f, 0.54f), p(0.88f, 0.54f))
            ),
            correctKeyframes = listOf(
                // Tabletop
                sidePose(
                    head = p(0.24f, 0.48f), neck = p(0.31f, 0.53f), shoulder = p(0.35f, 0.55f),
                    lElbow = p(0.35f, 0.69f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.35f, 0.82f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.61f, 0.56f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.63f, 0.81f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.77f, 0.82f)
                ),
                // Neutral straight extension
                sidePose(
                    head = p(0.24f, 0.48f), neck = p(0.31f, 0.53f), shoulder = p(0.35f, 0.55f),
                    lElbow = p(0.21f, 0.54f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.09f, 0.53f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.61f, 0.56f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.76f, 0.56f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.90f, 0.56f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.24f, 0.48f), neck = p(0.31f, 0.53f), shoulder = p(0.35f, 0.55f),
                    lElbow = p(0.35f, 0.69f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.35f, 0.82f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.61f, 0.56f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.63f, 0.81f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.77f, 0.82f)
                ),
                // Mistake: hyperextended back & leg kicked way too high
                sidePose(
                    head = p(0.23f, 0.44f), neck = p(0.30f, 0.52f), shoulder = p(0.35f, 0.55f),
                    lElbow = p(0.22f, 0.46f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.11f, 0.39f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.61f, 0.64f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.75f, 0.49f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.88f, 0.34f)
                )
            )
        ),

        // ==================== 10. HOLLOW HOLD ====================
        "hollow_hold" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.ABS,
            arrows = listOf(MotionArrow(p(0.46f, 0.70f), p(0.46f, 0.81f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.23f, 0.68f), neck = p(0.29f, 0.73f), shoulder = p(0.33f, 0.76f),
                    lElbow = p(0.19f, 0.65f), rElbow = p(0.20f, 0.66f),
                    lHand = p(0.09f, 0.61f), rHand = p(0.10f, 0.62f),
                    pelvis = p(0.52f, 0.81f),
                    lKnee = p(0.70f, 0.74f), rKnee = p(0.71f, 0.74f),
                    lFoot = p(0.87f, 0.67f), rFoot = p(0.88f, 0.67f)
                ),
                sidePose(
                    head = p(0.24f, 0.66f), neck = p(0.30f, 0.72f), shoulder = p(0.34f, 0.75f),
                    lElbow = p(0.20f, 0.63f), rElbow = p(0.21f, 0.64f),
                    lHand = p(0.10f, 0.59f), rHand = p(0.11f, 0.60f),
                    pelvis = p(0.52f, 0.81f),
                    lKnee = p(0.70f, 0.73f), rKnee = p(0.71f, 0.73f),
                    lFoot = p(0.87f, 0.65f), rFoot = p(0.88f, 0.65f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: lower back lifted off floor
                sidePose(
                    head = p(0.22f, 0.73f), neck = p(0.28f, 0.77f), shoulder = p(0.32f, 0.78f),
                    lElbow = p(0.18f, 0.72f), rElbow = p(0.19f, 0.73f),
                    lHand = p(0.08f, 0.71f), rHand = p(0.09f, 0.72f),
                    pelvis = p(0.52f, 0.70f),
                    lKnee = p(0.70f, 0.79f), rKnee = p(0.71f, 0.79f),
                    lFoot = p(0.87f, 0.82f), rFoot = p(0.88f, 0.82f)
                ),
                sidePose(
                    head = p(0.22f, 0.74f), neck = p(0.28f, 0.78f), shoulder = p(0.32f, 0.79f),
                    lElbow = p(0.18f, 0.73f), rElbow = p(0.19f, 0.74f),
                    lHand = p(0.08f, 0.72f), rHand = p(0.09f, 0.73f),
                    pelvis = p(0.52f, 0.68f),
                    lKnee = p(0.70f, 0.80f), rKnee = p(0.71f, 0.80f),
                    lFoot = p(0.87f, 0.83f), rFoot = p(0.88f, 0.83f)
                )
            )
        ),

        // ==================== 11. GLUTE BRIDGE ====================
        "glute_bridge" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.53f, 0.80f), p(0.53f, 0.56f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.67f, 0.60f), rKnee = p(0.69f, 0.61f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.78f, 0.82f)
                ),
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.79f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.52f, 0.64f),
                    lKnee = p(0.71f, 0.54f), rKnee = p(0.73f, 0.55f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.78f, 0.82f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.67f, 0.60f), rKnee = p(0.69f, 0.61f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.78f, 0.82f)
                ),
                // Mistake: over-arching lower back way above knee-shoulder line
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.79f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.50f, 0.46f),
                    lKnee = p(0.71f, 0.56f), rKnee = p(0.73f, 0.57f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.78f, 0.82f)
                )
            )
        ),

        // ==================== 12. SINGLE LEG BRIDGE ====================
        "single_leg_bridge" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.52f, 0.80f), p(0.52f, 0.56f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.67f, 0.60f), rKnee = p(0.68f, 0.62f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.83f, 0.46f)
                ),
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.79f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.52f, 0.64f),
                    lKnee = p(0.71f, 0.54f), rKnee = p(0.70f, 0.52f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.87f, 0.39f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.80f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.52f, 0.82f),
                    lKnee = p(0.67f, 0.60f), rKnee = p(0.68f, 0.62f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.83f, 0.46f)
                ),
                // Mistake: pelvis drops/tilts and free leg swings down low
                sidePose(
                    head = p(0.18f, 0.78f), neck = p(0.25f, 0.80f), shoulder = p(0.29f, 0.79f),
                    lElbow = p(0.39f, 0.82f), rElbow = p(0.40f, 0.82f),
                    lHand = p(0.51f, 0.82f), rHand = p(0.52f, 0.82f),
                    pelvis = p(0.51f, 0.75f),
                    lKnee = p(0.71f, 0.58f), rKnee = p(0.69f, 0.73f),
                    lFoot = p(0.76f, 0.82f), rFoot = p(0.86f, 0.76f)
                )
            )
        ),

        // ==================== 13. SQUAT ====================
        "squat" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.62f, 0.45f), p(0.68f, 0.63f))),
            correctKeyframes = listOf(
                // Standing tall
                sidePose(
                    head = p(0.50f, 0.16f), neck = p(0.50f, 0.24f), shoulder = p(0.50f, 0.28f),
                    lElbow = p(0.48f, 0.41f), rElbow = p(0.52f, 0.41f),
                    lHand = p(0.44f, 0.51f), rHand = p(0.48f, 0.51f),
                    pelvis = p(0.51f, 0.50f),
                    lKnee = p(0.50f, 0.67f), rKnee = p(0.52f, 0.67f),
                    lFoot = p(0.50f, 0.83f), rFoot = p(0.52f, 0.83f)
                ),
                // Deep controlled squat, hips back, chest proud
                sidePose(
                    head = p(0.45f, 0.34f), neck = p(0.48f, 0.41f), shoulder = p(0.50f, 0.44f),
                    lElbow = p(0.37f, 0.44f), rElbow = p(0.39f, 0.45f),
                    lHand = p(0.26f, 0.43f), rHand = p(0.28f, 0.44f),
                    pelvis = p(0.63f, 0.62f),
                    lKnee = p(0.43f, 0.64f), rKnee = p(0.45f, 0.65f),
                    lFoot = p(0.50f, 0.83f), rFoot = p(0.52f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.50f, 0.16f), neck = p(0.50f, 0.24f), shoulder = p(0.50f, 0.28f),
                    lElbow = p(0.48f, 0.41f), rElbow = p(0.52f, 0.41f),
                    lHand = p(0.44f, 0.51f), rHand = p(0.48f, 0.51f),
                    pelvis = p(0.51f, 0.50f),
                    lKnee = p(0.50f, 0.67f), rKnee = p(0.52f, 0.67f),
                    lFoot = p(0.50f, 0.83f), rFoot = p(0.52f, 0.83f)
                ),
                // Mistake: chest collapsing forward, heels lifting, knees shooting far past toes
                sidePose(
                    head = p(0.33f, 0.48f), neck = p(0.39f, 0.50f), shoulder = p(0.43f, 0.51f),
                    lElbow = p(0.37f, 0.61f), rElbow = p(0.39f, 0.62f),
                    lHand = p(0.33f, 0.70f), rHand = p(0.35f, 0.70f),
                    pelvis = p(0.61f, 0.58f),
                    lKnee = p(0.36f, 0.66f), rKnee = p(0.38f, 0.67f),
                    lFoot = p(0.50f, 0.80f), rFoot = p(0.52f, 0.80f)
                )
            )
        ),

        // ==================== 14. SUMO SQUAT (FRONT VIEW) ====================
        "sumo_squat" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.INNER_THIGHS,
            arrows = listOf(
                MotionArrow(p(0.37f, 0.62f), p(0.28f, 0.62f)),
                MotionArrow(p(0.63f, 0.62f), p(0.72f, 0.62f))
            ),
            correctKeyframes = listOf(
                Pose(
                    head = p(0.50f, 0.16f), neck = p(0.50f, 0.23f),
                    leftShoulder = p(0.41f, 0.27f), rightShoulder = p(0.59f, 0.27f),
                    leftElbow = p(0.38f, 0.40f), rightElbow = p(0.62f, 0.40f),
                    leftHand = p(0.47f, 0.41f), rightHand = p(0.53f, 0.41f),
                    pelvis = p(0.50f, 0.50f),
                    leftKnee = p(0.37f, 0.67f), rightKnee = p(0.63f, 0.67f),
                    leftFoot = p(0.30f, 0.83f), rightFoot = p(0.70f, 0.83f)
                ),
                Pose(
                    head = p(0.50f, 0.32f), neck = p(0.50f, 0.39f),
                    leftShoulder = p(0.41f, 0.43f), rightShoulder = p(0.59f, 0.43f),
                    leftElbow = p(0.38f, 0.54f), rightElbow = p(0.62f, 0.54f),
                    leftHand = p(0.47f, 0.55f), rightHand = p(0.53f, 0.55f),
                    pelvis = p(0.50f, 0.64f),
                    leftKnee = p(0.30f, 0.65f), rightKnee = p(0.70f, 0.65f),
                    leftFoot = p(0.28f, 0.83f), rightFoot = p(0.72f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                Pose(
                    head = p(0.50f, 0.16f), neck = p(0.50f, 0.23f),
                    leftShoulder = p(0.41f, 0.27f), rightShoulder = p(0.59f, 0.27f),
                    leftElbow = p(0.38f, 0.40f), rightElbow = p(0.62f, 0.40f),
                    leftHand = p(0.47f, 0.41f), rightHand = p(0.53f, 0.41f),
                    pelvis = p(0.50f, 0.50f),
                    leftKnee = p(0.37f, 0.67f), rightKnee = p(0.63f, 0.67f),
                    leftFoot = p(0.30f, 0.83f), rightFoot = p(0.70f, 0.83f)
                ),
                // Mistake: valgus knees caving inward!
                Pose(
                    head = p(0.50f, 0.36f), neck = p(0.50f, 0.43f),
                    leftShoulder = p(0.42f, 0.47f), rightShoulder = p(0.58f, 0.47f),
                    leftElbow = p(0.39f, 0.58f), rightElbow = p(0.61f, 0.58f),
                    leftHand = p(0.47f, 0.59f), rightHand = p(0.53f, 0.59f),
                    pelvis = p(0.50f, 0.63f),
                    leftKnee = p(0.44f, 0.68f), rightKnee = p(0.56f, 0.68f),
                    leftFoot = p(0.28f, 0.83f), rightFoot = p(0.72f, 0.83f)
                )
            )
        ),

        // ==================== 15. REVERSE LUNGE ====================
        "reverse_lunge" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.54f, 0.52f), p(0.54f, 0.68f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.46f, 0.16f), neck = p(0.46f, 0.24f), shoulder = p(0.46f, 0.28f),
                    lElbow = p(0.44f, 0.40f), rElbow = p(0.48f, 0.40f),
                    lHand = p(0.47f, 0.49f), rHand = p(0.49f, 0.49f),
                    pelvis = p(0.47f, 0.50f),
                    lKnee = p(0.46f, 0.67f), rKnee = p(0.48f, 0.67f),
                    lFoot = p(0.46f, 0.83f), rFoot = p(0.48f, 0.83f)
                ),
                sidePose(
                    head = p(0.48f, 0.27f), neck = p(0.48f, 0.35f), shoulder = p(0.48f, 0.39f),
                    lElbow = p(0.46f, 0.50f), rElbow = p(0.50f, 0.50f),
                    lHand = p(0.48f, 0.59f), rHand = p(0.50f, 0.59f),
                    pelvis = p(0.49f, 0.61f),
                    lKnee = p(0.32f, 0.62f), rKnee = p(0.54f, 0.79f),
                    lFoot = p(0.32f, 0.83f), rFoot = p(0.71f, 0.82f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.46f, 0.16f), neck = p(0.46f, 0.24f), shoulder = p(0.46f, 0.28f),
                    lElbow = p(0.44f, 0.40f), rElbow = p(0.48f, 0.40f),
                    lHand = p(0.47f, 0.49f), rHand = p(0.49f, 0.49f),
                    pelvis = p(0.47f, 0.50f),
                    lKnee = p(0.46f, 0.67f), rKnee = p(0.48f, 0.67f),
                    lFoot = p(0.46f, 0.83f), rFoot = p(0.48f, 0.83f)
                ),
                // Mistake: leaning torso heavily forward over front knee
                sidePose(
                    head = p(0.28f, 0.37f), neck = p(0.34f, 0.42f), shoulder = p(0.38f, 0.45f),
                    lElbow = p(0.35f, 0.56f), rElbow = p(0.39f, 0.56f),
                    lHand = p(0.32f, 0.64f), rHand = p(0.35f, 0.64f),
                    pelvis = p(0.52f, 0.59f),
                    lKnee = p(0.26f, 0.64f), rKnee = p(0.58f, 0.77f),
                    lFoot = p(0.34f, 0.83f), rFoot = p(0.73f, 0.82f)
                )
            )
        ),

        // ==================== 16. DONKEY KICK ====================
        "donkey_kick" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.73f, 0.72f), p(0.80f, 0.44f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.24f, 0.49f), neck = p(0.31f, 0.54f), shoulder = p(0.35f, 0.56f),
                    lElbow = p(0.35f, 0.69f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.35f, 0.82f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.61f, 0.57f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.64f, 0.76f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.76f, 0.74f)
                ),
                sidePose(
                    head = p(0.24f, 0.49f), neck = p(0.31f, 0.54f), shoulder = p(0.35f, 0.56f),
                    lElbow = p(0.35f, 0.69f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.35f, 0.82f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.61f, 0.57f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.78f, 0.57f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.78f, 0.40f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.24f, 0.49f), neck = p(0.31f, 0.54f), shoulder = p(0.35f, 0.56f),
                    lElbow = p(0.35f, 0.69f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.35f, 0.82f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.61f, 0.57f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.64f, 0.76f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.76f, 0.74f)
                ),
                // Mistake: deep lumbar arch & over-kicking
                sidePose(
                    head = p(0.23f, 0.43f), neck = p(0.30f, 0.52f), shoulder = p(0.35f, 0.56f),
                    lElbow = p(0.35f, 0.69f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.35f, 0.82f), rHand = p(0.37f, 0.82f),
                    pelvis = p(0.60f, 0.66f),
                    lKnee = p(0.61f, 0.81f), rKnee = p(0.79f, 0.45f),
                    lFoot = p(0.75f, 0.82f), rFoot = p(0.77f, 0.27f)
                )
            )
        ),

        // ==================== 17. FIRE HYDRANT (BACK/3-QUARTER VIEW) ====================
        "fire_hydrant" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.64f, 0.76f), p(0.78f, 0.58f))),
            correctKeyframes = listOf(
                Pose(
                    head = p(0.46f, 0.36f), neck = p(0.47f, 0.43f),
                    leftShoulder = p(0.38f, 0.47f), rightShoulder = p(0.56f, 0.47f),
                    leftElbow = p(0.38f, 0.64f), rightElbow = p(0.56f, 0.64f),
                    leftHand = p(0.38f, 0.82f), rightHand = p(0.56f, 0.82f),
                    pelvis = p(0.48f, 0.56f),
                    leftKnee = p(0.41f, 0.81f), rightKnee = p(0.57f, 0.81f),
                    leftFoot = p(0.38f, 0.83f), rightFoot = p(0.61f, 0.83f)
                ),
                Pose(
                    head = p(0.46f, 0.36f), neck = p(0.47f, 0.43f),
                    leftShoulder = p(0.38f, 0.47f), rightShoulder = p(0.56f, 0.47f),
                    leftElbow = p(0.38f, 0.64f), rightElbow = p(0.56f, 0.64f),
                    leftHand = p(0.38f, 0.82f), rightHand = p(0.56f, 0.82f),
                    pelvis = p(0.48f, 0.56f),
                    leftKnee = p(0.41f, 0.81f), rightKnee = p(0.73f, 0.59f),
                    leftFoot = p(0.38f, 0.83f), rightFoot = p(0.74f, 0.73f)
                )
            ),
            mistakeKeyframes = listOf(
                Pose(
                    head = p(0.46f, 0.36f), neck = p(0.47f, 0.43f),
                    leftShoulder = p(0.38f, 0.47f), rightShoulder = p(0.56f, 0.47f),
                    leftElbow = p(0.38f, 0.64f), rightElbow = p(0.56f, 0.64f),
                    leftHand = p(0.38f, 0.82f), rightHand = p(0.56f, 0.82f),
                    pelvis = p(0.48f, 0.56f),
                    leftKnee = p(0.41f, 0.81f), rightKnee = p(0.57f, 0.81f),
                    leftFoot = p(0.38f, 0.83f), rightFoot = p(0.61f, 0.83f)
                ),
                // Mistake: torso leans far left & left elbow bends
                Pose(
                    head = p(0.34f, 0.41f), neck = p(0.36f, 0.48f),
                    leftShoulder = p(0.28f, 0.55f), rightShoulder = p(0.46f, 0.44f),
                    leftElbow = p(0.27f, 0.69f), rightElbow = p(0.52f, 0.64f),
                    leftHand = p(0.36f, 0.82f), rightHand = p(0.56f, 0.82f),
                    pelvis = p(0.40f, 0.59f),
                    leftKnee = p(0.41f, 0.81f), rightKnee = p(0.72f, 0.48f),
                    leftFoot = p(0.38f, 0.83f), rightFoot = p(0.75f, 0.62f)
                )
            )
        ),

        // ==================== 18. CLAMSHELL ====================
        "clamshell" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.65f, 0.72f), p(0.65f, 0.52f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.19f, 0.75f), neck = p(0.26f, 0.78f), shoulder = p(0.30f, 0.78f),
                    lElbow = p(0.15f, 0.81f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.20f, 0.77f), rHand = p(0.47f, 0.74f),
                    pelvis = p(0.51f, 0.79f),
                    lKnee = p(0.66f, 0.76f), rKnee = p(0.66f, 0.74f),
                    lFoot = p(0.79f, 0.82f), rFoot = p(0.79f, 0.80f)
                ),
                sidePose(
                    head = p(0.19f, 0.75f), neck = p(0.26f, 0.78f), shoulder = p(0.30f, 0.78f),
                    lElbow = p(0.15f, 0.81f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.20f, 0.77f), rHand = p(0.47f, 0.74f),
                    pelvis = p(0.51f, 0.79f),
                    lKnee = p(0.66f, 0.76f), rKnee = p(0.63f, 0.55f),
                    lFoot = p(0.79f, 0.82f), rFoot = p(0.79f, 0.80f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.19f, 0.75f), neck = p(0.26f, 0.78f), shoulder = p(0.30f, 0.78f),
                    lElbow = p(0.15f, 0.81f), rElbow = p(0.37f, 0.69f),
                    lHand = p(0.20f, 0.77f), rHand = p(0.47f, 0.74f),
                    pelvis = p(0.51f, 0.79f),
                    lKnee = p(0.66f, 0.76f), rKnee = p(0.66f, 0.74f),
                    lFoot = p(0.79f, 0.82f), rFoot = p(0.79f, 0.80f)
                ),
                // Mistake: pelvis rolls backward and feet separate
                sidePose(
                    head = p(0.19f, 0.75f), neck = p(0.26f, 0.78f), shoulder = p(0.30f, 0.78f),
                    lElbow = p(0.15f, 0.81f), rElbow = p(0.35f, 0.66f),
                    lHand = p(0.20f, 0.77f), rHand = p(0.43f, 0.67f),
                    pelvis = p(0.48f, 0.73f),
                    lKnee = p(0.66f, 0.76f), rKnee = p(0.58f, 0.49f),
                    lFoot = p(0.79f, 0.82f), rFoot = p(0.74f, 0.69f)
                )
            )
        ),

        // ==================== 19. CHAIR STEP UP ====================
        "chair_step_up" to ExerciseAnimationSpec(
            prop = PropType.CHAIR_RIGHT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.48f, 0.56f), p(0.62f, 0.34f))),
            correctKeyframes = listOf(
                // One foot on chair, ready to drive up
                sidePose(
                    head = p(0.43f, 0.24f), neck = p(0.43f, 0.31f), shoulder = p(0.43f, 0.35f),
                    lElbow = p(0.42f, 0.46f), rElbow = p(0.45f, 0.46f),
                    lHand = p(0.47f, 0.54f), rHand = p(0.49f, 0.54f),
                    pelvis = p(0.44f, 0.55f),
                    lKnee = p(0.43f, 0.69f), rKnee = p(0.58f, 0.52f),
                    lFoot = p(0.42f, 0.83f), rFoot = p(0.65f, 0.62f)
                ),
                // Standing tall on chair
                sidePose(
                    head = p(0.64f, 0.10f), neck = p(0.64f, 0.17f), shoulder = p(0.64f, 0.21f),
                    lElbow = p(0.62f, 0.32f), rElbow = p(0.66f, 0.32f),
                    lHand = p(0.63f, 0.41f), rHand = p(0.66f, 0.41f),
                    pelvis = p(0.65f, 0.40f),
                    lKnee = p(0.61f, 0.51f), rKnee = p(0.66f, 0.51f),
                    lFoot = p(0.63f, 0.62f), rFoot = p(0.66f, 0.62f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: hunched far forward over knee
                sidePose(
                    head = p(0.56f, 0.35f), neck = p(0.51f, 0.40f), shoulder = p(0.48f, 0.43f),
                    lElbow = p(0.52f, 0.53f), rElbow = p(0.54f, 0.53f),
                    lHand = p(0.58f, 0.57f), rHand = p(0.60f, 0.57f),
                    pelvis = p(0.42f, 0.56f),
                    lKnee = p(0.42f, 0.69f), rKnee = p(0.62f, 0.54f),
                    lFoot = p(0.40f, 0.83f), rFoot = p(0.65f, 0.62f)
                ),
                sidePose(
                    head = p(0.71f, 0.20f), neck = p(0.67f, 0.25f), shoulder = p(0.65f, 0.29f),
                    lElbow = p(0.68f, 0.39f), rElbow = p(0.70f, 0.39f),
                    lHand = p(0.72f, 0.46f), rHand = p(0.73f, 0.46f),
                    pelvis = p(0.61f, 0.44f),
                    lKnee = p(0.63f, 0.55f), rKnee = p(0.68f, 0.54f),
                    lFoot = p(0.63f, 0.62f), rFoot = p(0.66f, 0.62f)
                )
            )
        ),

        // ==================== 20. WALL SIT ====================
        "wall_sit" to ExerciseAnimationSpec(
            prop = PropType.WALL_RIGHT,
            targetMuscle = MuscleGroup.QUADS,
            arrows = listOf(MotionArrow(p(0.66f, 0.46f), p(0.66f, 0.62f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.72f, 0.27f), neck = p(0.73f, 0.34f), shoulder = p(0.74f, 0.39f),
                    lElbow = p(0.72f, 0.52f), rElbow = p(0.74f, 0.52f),
                    lHand = p(0.62f, 0.50f), rHand = p(0.64f, 0.50f),
                    pelvis = p(0.74f, 0.62f),
                    lKnee = p(0.51f, 0.62f), rKnee = p(0.53f, 0.63f),
                    lFoot = p(0.51f, 0.83f), rFoot = p(0.53f, 0.83f)
                ),
                sidePose(
                    head = p(0.72f, 0.28f), neck = p(0.73f, 0.35f), shoulder = p(0.74f, 0.40f),
                    lElbow = p(0.72f, 0.53f), rElbow = p(0.74f, 0.53f),
                    lHand = p(0.62f, 0.51f), rHand = p(0.64f, 0.51f),
                    pelvis = p(0.74f, 0.63f),
                    lKnee = p(0.51f, 0.63f), rKnee = p(0.53f, 0.64f),
                    lFoot = p(0.51f, 0.83f), rFoot = p(0.53f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: hands pushing on knees, feet too close to wall (knees way past ankles)
                sidePose(
                    head = p(0.66f, 0.31f), neck = p(0.69f, 0.38f), shoulder = p(0.71f, 0.42f),
                    lElbow = p(0.61f, 0.52f), rElbow = p(0.63f, 0.52f),
                    lHand = p(0.50f, 0.62f), rHand = p(0.52f, 0.63f),
                    pelvis = p(0.74f, 0.62f),
                    lKnee = p(0.50f, 0.63f), rKnee = p(0.52f, 0.64f),
                    lFoot = p(0.63f, 0.83f), rFoot = p(0.65f, 0.83f)
                ),
                sidePose(
                    head = p(0.65f, 0.32f), neck = p(0.68f, 0.39f), shoulder = p(0.71f, 0.43f),
                    lElbow = p(0.61f, 0.53f), rElbow = p(0.63f, 0.53f),
                    lHand = p(0.50f, 0.63f), rHand = p(0.52f, 0.64f),
                    pelvis = p(0.74f, 0.63f),
                    lKnee = p(0.50f, 0.64f), rKnee = p(0.52f, 0.65f),
                    lFoot = p(0.63f, 0.83f), rFoot = p(0.65f, 0.83f)
                )
            )
        ),

        // ==================== 21. JUMPING JACKS (FRONT VIEW) ====================
        "jumping_jacks" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.CARDIO_FULL,
            arrows = listOf(
                MotionArrow(p(0.32f, 0.44f), p(0.38f, 0.16f)),
                MotionArrow(p(0.68f, 0.44f), p(0.62f, 0.16f))
            ),
            correctKeyframes = listOf(
                Pose(
                    head = p(0.50f, 0.18f), neck = p(0.50f, 0.25f),
                    leftShoulder = p(0.42f, 0.29f), rightShoulder = p(0.58f, 0.29f),
                    leftElbow = p(0.39f, 0.42f), rightElbow = p(0.61f, 0.42f),
                    leftHand = p(0.38f, 0.54f), rightHand = p(0.62f, 0.54f),
                    pelvis = p(0.50f, 0.52f),
                    leftKnee = p(0.47f, 0.68f), rightKnee = p(0.53f, 0.68f),
                    leftFoot = p(0.46f, 0.83f), rightFoot = p(0.54f, 0.83f)
                ),
                Pose(
                    head = p(0.50f, 0.14f), neck = p(0.50f, 0.21f),
                    leftShoulder = p(0.42f, 0.25f), rightShoulder = p(0.58f, 0.25f),
                    leftElbow = p(0.33f, 0.17f), rightElbow = p(0.67f, 0.17f),
                    leftHand = p(0.42f, 0.08f), rightHand = p(0.58f, 0.08f),
                    pelvis = p(0.50f, 0.48f),
                    leftKnee = p(0.39f, 0.64f), rightKnee = p(0.61f, 0.64f),
                    leftFoot = p(0.32f, 0.80f), rightFoot = p(0.68f, 0.80f)
                )
            ),
            mistakeKeyframes = listOf(
                Pose(
                    head = p(0.50f, 0.18f), neck = p(0.50f, 0.25f),
                    leftShoulder = p(0.42f, 0.29f), rightShoulder = p(0.58f, 0.29f),
                    leftElbow = p(0.39f, 0.42f), rightElbow = p(0.61f, 0.42f),
                    leftHand = p(0.38f, 0.54f), rightHand = p(0.62f, 0.54f),
                    pelvis = p(0.50f, 0.52f),
                    leftKnee = p(0.47f, 0.68f), rightKnee = p(0.53f, 0.68f),
                    leftFoot = p(0.46f, 0.83f), rightFoot = p(0.54f, 0.83f)
                ),
                // Mistake: hunched shrugged shoulders & knees caving in
                Pose(
                    head = p(0.50f, 0.20f), neck = p(0.50f, 0.25f),
                    leftShoulder = p(0.42f, 0.24f), rightShoulder = p(0.58f, 0.24f),
                    leftElbow = p(0.35f, 0.30f), rightElbow = p(0.65f, 0.30f),
                    leftHand = p(0.36f, 0.22f), rightHand = p(0.64f, 0.22f),
                    pelvis = p(0.50f, 0.51f),
                    leftKnee = p(0.46f, 0.68f), rightKnee = p(0.54f, 0.68f),
                    leftFoot = p(0.34f, 0.83f), rightFoot = p(0.66f, 0.83f)
                )
            )
        ),

        // ==================== 22. HIGH KNEES ====================
        "high_knees" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.CARDIO_FULL,
            arrows = listOf(MotionArrow(p(0.35f, 0.68f), p(0.35f, 0.48f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.48f, 0.16f), neck = p(0.48f, 0.23f), shoulder = p(0.48f, 0.27f),
                    lElbow = p(0.54f, 0.39f), rElbow = p(0.42f, 0.38f),
                    lHand = p(0.46f, 0.44f), rHand = p(0.35f, 0.33f),
                    pelvis = p(0.49f, 0.49f),
                    lKnee = p(0.33f, 0.49f), rKnee = p(0.51f, 0.66f),
                    lFoot = p(0.36f, 0.66f), rFoot = p(0.52f, 0.83f)
                ),
                sidePose(
                    head = p(0.48f, 0.16f), neck = p(0.48f, 0.23f), shoulder = p(0.48f, 0.27f),
                    lElbow = p(0.42f, 0.38f), rElbow = p(0.54f, 0.39f),
                    lHand = p(0.35f, 0.33f), rHand = p(0.46f, 0.44f),
                    pelvis = p(0.49f, 0.49f),
                    lKnee = p(0.51f, 0.66f), rKnee = p(0.33f, 0.49f),
                    lFoot = p(0.52f, 0.83f), rFoot = p(0.36f, 0.66f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: leaning backward to lift knee
                sidePose(
                    head = p(0.60f, 0.20f), neck = p(0.57f, 0.27f), shoulder = p(0.56f, 0.31f),
                    lElbow = p(0.62f, 0.43f), rElbow = p(0.51f, 0.42f),
                    lHand = p(0.56f, 0.50f), rHand = p(0.45f, 0.40f),
                    pelvis = p(0.49f, 0.51f),
                    lKnee = p(0.34f, 0.48f), rKnee = p(0.52f, 0.67f),
                    lFoot = p(0.37f, 0.65f), rFoot = p(0.52f, 0.83f)
                ),
                sidePose(
                    head = p(0.60f, 0.20f), neck = p(0.57f, 0.27f), shoulder = p(0.56f, 0.31f),
                    lElbow = p(0.51f, 0.42f), rElbow = p(0.62f, 0.43f),
                    lHand = p(0.45f, 0.40f), rHand = p(0.56f, 0.50f),
                    pelvis = p(0.49f, 0.51f),
                    lKnee = p(0.52f, 0.67f), rKnee = p(0.34f, 0.48f),
                    lFoot = p(0.52f, 0.83f), rFoot = p(0.37f, 0.65f)
                )
            )
        ),

        // ==================== 23. BUTT KICKS ====================
        "butt_kicks" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.HAMSTRINGS,
            arrows = listOf(MotionArrow(p(0.62f, 0.78f), p(0.60f, 0.54f))),
            correctKeyframes = listOf(
                sidePose(
                    head = p(0.47f, 0.16f), neck = p(0.47f, 0.23f), shoulder = p(0.47f, 0.27f),
                    lElbow = p(0.53f, 0.39f), rElbow = p(0.42f, 0.38f),
                    lHand = p(0.47f, 0.44f), rHand = p(0.36f, 0.35f),
                    pelvis = p(0.48f, 0.49f),
                    lKnee = p(0.49f, 0.66f), rKnee = p(0.50f, 0.66f),
                    lFoot = p(0.48f, 0.83f), rFoot = p(0.60f, 0.54f)
                ),
                sidePose(
                    head = p(0.47f, 0.16f), neck = p(0.47f, 0.23f), shoulder = p(0.47f, 0.27f),
                    lElbow = p(0.42f, 0.38f), rElbow = p(0.53f, 0.39f),
                    lHand = p(0.36f, 0.35f), rHand = p(0.47f, 0.44f),
                    pelvis = p(0.48f, 0.49f),
                    lKnee = p(0.50f, 0.66f), rKnee = p(0.49f, 0.66f),
                    lFoot = p(0.60f, 0.54f), rFoot = p(0.48f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: hunched forward chest
                sidePose(
                    head = p(0.34f, 0.24f), neck = p(0.39f, 0.29f), shoulder = p(0.42f, 0.33f),
                    lElbow = p(0.46f, 0.45f), rElbow = p(0.38f, 0.44f),
                    lHand = p(0.41f, 0.52f), rHand = p(0.33f, 0.47f),
                    pelvis = p(0.50f, 0.50f),
                    lKnee = p(0.48f, 0.66f), rKnee = p(0.51f, 0.66f),
                    lFoot = p(0.48f, 0.83f), rFoot = p(0.61f, 0.60f)
                ),
                sidePose(
                    head = p(0.34f, 0.24f), neck = p(0.39f, 0.29f), shoulder = p(0.42f, 0.33f),
                    lElbow = p(0.38f, 0.44f), rElbow = p(0.46f, 0.45f),
                    lHand = p(0.33f, 0.47f), rHand = p(0.41f, 0.52f),
                    pelvis = p(0.50f, 0.50f),
                    lKnee = p(0.51f, 0.66f), rKnee = p(0.48f, 0.66f),
                    lFoot = p(0.61f, 0.60f), rFoot = p(0.48f, 0.83f)
                )
            )
        ),

        // ==================== 24. MODIFIED BURPEE ====================
        "modified_burpee" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.CARDIO_FULL,
            arrows = listOf(MotionArrow(p(0.48f, 0.32f), p(0.48f, 0.14f))),
            correctKeyframes = listOf(
                // Reach tall
                sidePose(
                    head = p(0.48f, 0.20f), neck = p(0.48f, 0.27f), shoulder = p(0.48f, 0.30f),
                    lElbow = p(0.47f, 0.17f), rElbow = p(0.49f, 0.17f),
                    lHand = p(0.47f, 0.08f), rHand = p(0.49f, 0.08f),
                    pelvis = p(0.49f, 0.52f),
                    lKnee = p(0.48f, 0.68f), rKnee = p(0.50f, 0.68f),
                    lFoot = p(0.48f, 0.83f), rFoot = p(0.50f, 0.83f)
                ),
                // Squat hands to floor
                sidePose(
                    head = p(0.39f, 0.54f), neck = p(0.43f, 0.58f), shoulder = p(0.45f, 0.61f),
                    lElbow = p(0.37f, 0.72f), rElbow = p(0.39f, 0.72f),
                    lHand = p(0.33f, 0.82f), rHand = p(0.35f, 0.82f),
                    pelvis = p(0.59f, 0.69f),
                    lKnee = p(0.46f, 0.72f), rKnee = p(0.48f, 0.72f),
                    lFoot = p(0.52f, 0.83f), rFoot = p(0.54f, 0.83f)
                ),
                // Strong straight high plank
                sidePose(
                    head = p(0.21f, 0.44f), neck = p(0.27f, 0.49f), shoulder = p(0.31f, 0.52f),
                    lElbow = p(0.31f, 0.67f), rElbow = p(0.33f, 0.67f),
                    lHand = p(0.31f, 0.82f), rHand = p(0.33f, 0.82f),
                    pelvis = p(0.55f, 0.59f),
                    lKnee = p(0.71f, 0.70f), rKnee = p(0.72f, 0.70f),
                    lFoot = p(0.86f, 0.82f), rFoot = p(0.87f, 0.82f)
                ),
                // Back to squat
                sidePose(
                    head = p(0.39f, 0.54f), neck = p(0.43f, 0.58f), shoulder = p(0.45f, 0.61f),
                    lElbow = p(0.37f, 0.72f), rElbow = p(0.39f, 0.72f),
                    lHand = p(0.33f, 0.82f), rHand = p(0.35f, 0.82f),
                    pelvis = p(0.59f, 0.69f),
                    lKnee = p(0.46f, 0.72f), rKnee = p(0.48f, 0.72f),
                    lFoot = p(0.52f, 0.83f), rFoot = p(0.54f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                sidePose(
                    head = p(0.48f, 0.20f), neck = p(0.48f, 0.27f), shoulder = p(0.48f, 0.30f),
                    lElbow = p(0.47f, 0.17f), rElbow = p(0.49f, 0.17f),
                    lHand = p(0.47f, 0.08f), rHand = p(0.49f, 0.08f),
                    pelvis = p(0.49f, 0.52f),
                    lKnee = p(0.48f, 0.68f), rKnee = p(0.50f, 0.68f),
                    lFoot = p(0.48f, 0.83f), rFoot = p(0.50f, 0.83f)
                ),
                // Mistake: sagging hips in plank phase
                sidePose(
                    head = p(0.22f, 0.41f), neck = p(0.28f, 0.48f), shoulder = p(0.31f, 0.52f),
                    lElbow = p(0.31f, 0.67f), rElbow = p(0.33f, 0.67f),
                    lHand = p(0.31f, 0.82f), rHand = p(0.33f, 0.82f),
                    pelvis = p(0.55f, 0.76f),
                    lKnee = p(0.71f, 0.80f), rKnee = p(0.72f, 0.80f),
                    lFoot = p(0.86f, 0.82f), rFoot = p(0.87f, 0.82f)
                )
            )
        ),

        // ==================== 25. SKATER JUMPS (FRONT VIEW) ====================
        "skater_jumps" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.32f, 0.50f), p(0.68f, 0.50f))),
            correctKeyframes = listOf(
                // Land left
                Pose(
                    head = p(0.32f, 0.24f), neck = p(0.33f, 0.31f),
                    leftShoulder = p(0.26f, 0.35f), rightShoulder = p(0.40f, 0.36f),
                    leftElbow = p(0.18f, 0.45f), rightElbow = p(0.37f, 0.47f),
                    leftHand = p(0.14f, 0.51f), rightHand = p(0.28f, 0.52f),
                    pelvis = p(0.35f, 0.56f),
                    leftKnee = p(0.32f, 0.70f), rightKnee = p(0.43f, 0.71f),
                    leftFoot = p(0.32f, 0.83f), rightFoot = p(0.24f, 0.79f)
                ),
                // Land right
                Pose(
                    head = p(0.68f, 0.24f), neck = p(0.67f, 0.31f),
                    leftShoulder = p(0.60f, 0.36f), rightShoulder = p(0.74f, 0.35f),
                    leftElbow = p(0.63f, 0.47f), rightElbow = p(0.82f, 0.45f),
                    leftHand = p(0.72f, 0.52f), rightHand = p(0.86f, 0.51f),
                    pelvis = p(0.65f, 0.56f),
                    leftKnee = p(0.57f, 0.71f), rightKnee = p(0.68f, 0.70f),
                    leftFoot = p(0.76f, 0.79f), rightFoot = p(0.68f, 0.83f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: hunched back & knee collapsing inward
                Pose(
                    head = p(0.38f, 0.42f), neck = p(0.38f, 0.47f),
                    leftShoulder = p(0.32f, 0.50f), rightShoulder = p(0.44f, 0.50f),
                    leftElbow = p(0.29f, 0.61f), rightElbow = p(0.43f, 0.61f),
                    leftHand = p(0.29f, 0.71f), rightHand = p(0.39f, 0.71f),
                    pelvis = p(0.35f, 0.58f),
                    leftKnee = p(0.41f, 0.71f), rightKnee = p(0.47f, 0.72f),
                    leftFoot = p(0.32f, 0.83f), rightFoot = p(0.27f, 0.80f)
                ),
                Pose(
                    head = p(0.62f, 0.42f), neck = p(0.62f, 0.47f),
                    leftShoulder = p(0.56f, 0.50f), rightShoulder = p(0.68f, 0.50f),
                    leftElbow = p(0.57f, 0.61f), rightElbow = p(0.71f, 0.61f),
                    leftHand = p(0.61f, 0.71f), rightHand = p(0.71f, 0.71f),
                    pelvis = p(0.65f, 0.58f),
                    leftKnee = p(0.53f, 0.72f), rightKnee = p(0.59f, 0.71f),
                    leftFoot = p(0.73f, 0.80f), rightFoot = p(0.68f, 0.83f)
                )
            )
        ),

        // ==================== 26. JUMP SQUAT ====================
        "jump_squat" to ExerciseAnimationSpec(
            prop = PropType.FLOOR_MAT,
            targetMuscle = MuscleGroup.GLUTES,
            arrows = listOf(MotionArrow(p(0.50f, 0.52f), p(0.50f, 0.16f))),
            correctKeyframes = listOf(
                // Squat load
                sidePose(
                    head = p(0.45f, 0.34f), neck = p(0.48f, 0.41f), shoulder = p(0.50f, 0.44f),
                    lElbow = p(0.39f, 0.48f), rElbow = p(0.41f, 0.49f),
                    lHand = p(0.30f, 0.49f), rHand = p(0.32f, 0.50f),
                    pelvis = p(0.63f, 0.62f),
                    lKnee = p(0.43f, 0.64f), rKnee = p(0.45f, 0.65f),
                    lFoot = p(0.50f, 0.83f), rFoot = p(0.52f, 0.83f)
                ),
                // Airborne jump with soft athletic reach
                sidePose(
                    head = p(0.50f, 0.08f), neck = p(0.50f, 0.15f), shoulder = p(0.50f, 0.19f),
                    lElbow = p(0.57f, 0.31f), rElbow = p(0.59f, 0.31f),
                    lHand = p(0.64f, 0.41f), rHand = p(0.66f, 0.41f),
                    pelvis = p(0.51f, 0.41f),
                    lKnee = p(0.50f, 0.57f), rKnee = p(0.52f, 0.57f),
                    lFoot = p(0.51f, 0.72f), rFoot = p(0.53f, 0.72f)
                )
            ),
            mistakeKeyframes = listOf(
                // Mistake: stiff locked-leg hard landing + rounded back
                sidePose(
                    head = p(0.36f, 0.42f), neck = p(0.41f, 0.46f), shoulder = p(0.45f, 0.49f),
                    lElbow = p(0.39f, 0.60f), rElbow = p(0.41f, 0.60f),
                    lHand = p(0.35f, 0.69f), rHand = p(0.37f, 0.69f),
                    pelvis = p(0.58f, 0.58f),
                    lKnee = p(0.42f, 0.67f), rKnee = p(0.44f, 0.67f),
                    lFoot = p(0.50f, 0.83f), rFoot = p(0.52f, 0.83f)
                ),
                sidePose(
                    head = p(0.50f, 0.12f), neck = p(0.50f, 0.19f), shoulder = p(0.50f, 0.23f),
                    lElbow = p(0.53f, 0.35f), rElbow = p(0.55f, 0.35f),
                    lHand = p(0.55f, 0.46f), rHand = p(0.57f, 0.46f),
                    pelvis = p(0.50f, 0.46f),
                    lKnee = p(0.50f, 0.65f), rKnee = p(0.51f, 0.65f),
                    lFoot = p(0.50f, 0.83f), rFoot = p(0.51f, 0.83f)
                )
            )
        )
    )

    fun specFor(exerciseId: String): ExerciseAnimationSpec {
        return specs[exerciseId] ?: specs.getValue("squat")
    }
}
