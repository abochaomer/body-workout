package com.qawam.homeworkout.data.exercises

import com.qawam.homeworkout.domain.model.DifficultyLevel
import com.qawam.homeworkout.domain.model.Exercise
import com.qawam.homeworkout.domain.model.ExerciseCategory
import com.qawam.homeworkout.domain.model.MuscleGroup
import com.qawam.homeworkout.domain.model.WarmupCooldownItem

object ExerciseRepository {

    val allExercises: List<Exercise> = listOf(
        // ==================== 1. البطن والمركز (10 تمارين) ====================
        Exercise(
            id = "crunch",
            nameAr = "كرنش (طحن البطن)",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.ABS,
            targetMusclesAr = "عضلات البطن المستقيمة العلوية",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 14,
            repTempoSeconds = 2.6f,
            stepsAr = listOf(
                "استلقِ على ظهرك مع ثني الركبتين وتثبيت القدمين على الأرض بعرض الوركين.",
                "ضع أطراف أصابعك برفق خلف أذنيك أو على صدرك دون سحب الرقبة.",
                "ازفر الهواء وارفع لوحي الكتفين قليلًا عن الأرض بشد عضلات البطن.",
                "اثبت ثانية واحدة في الأعلى ثم انزل ببطء وتحكم دون ارتطام."
            ),
            commonMistakesAr = listOf(
                "سحب الرأس والرقبة باليدين للأمام بدل الاعتماد على البطن.",
                "الاندفاع السريع بالجذع بالكامل لأعلى مما يرهق أسفل الظهر."
            ),
            mistakeCueAr = "سحب الرقبة باليدين للأمام",
            easierVariationAr = "ضع اليدين متقاطعتين على الصدر وارفع الكتفين مسافة قصيرة فقط.",
            harderVariationAr = "ارفع الساقين بزاوية ٩٠ درجة (وضعية الطاولة) أثناء الأداء مع إبطاء النزول ٣ ثوانٍ.",
            safetyWarningAr = "أوقف التمرين فورًا إذا شعرت بألم حاد في الرقبة أو وخز في أسفل الظهر."
        ),
        Exercise(
            id = "plank",
            nameAr = "بلانك (اللوح الخشبي)",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.ABS,
            targetMusclesAr = "عضلات البطن العميقة، أسفل الظهر، الكتفان والأرداف",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = true,
            baseRepsOrSeconds = 30,
            repTempoSeconds = 3.0f,
            stepsAr = listOf(
                "ارتكز على الساعدين بحيث يكون المرفقان أسفل الكتفين مباشرة.",
                "مدّ ساقيك للخلف على أطراف الأصابع وارفع جسمك في خط مستقيم من الرأس حتى الكعبين.",
                "شدّ عضلات البطن والأرداف معًا وتنفس بانتظام دون حبس النفس.",
                "وجّه نظرك للأرض بين يديك للحفاظ على استقامة الرقبة."
            ),
            commonMistakesAr = listOf(
                "هبوط الوركين للأسفل وتقوّس أسفل الظهر.",
                "رفع الوركين عاليًا على شكل هرم مما يقلل تشغيل البطن."
            ),
            mistakeCueAr = "هبوط الحوض وتقوّس أسفل الظهر",
            easierVariationAr = "بلانك على الركبتين مع الحفاظ على استقامة الظهر وشد البطن.",
            harderVariationAr = "بلانك مع رفع قدم واحدة قليلًا عن الأرض بالتناوب أو لمس الكتف.",
            safetyWarningAr = "توقّف فورًا إذا بدأ أسفل الظهر يغوص للأسفل أو شعرت بألم في القطنية أو الكتفين."
        ),
        Exercise(
            id = "side_plank",
            nameAr = "بلانك جانبي",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.OBLIQUES,
            targetMusclesAr = "عضلات البطن المائلة (الخواصر)، الورك الجانبي والكتف",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = true,
            baseRepsOrSeconds = 25,
            repTempoSeconds = 3.0f,
            stepsAr = listOf(
                "استلقِ على جانبك وارتكز على الساعد بحيث يكون المرفق أسفل الكتف مباشرة.",
                "ارفع الوركين عن الأرض حتى يشكل جسمك خطًا مستقيمًا من الرأس للقدمين.",
                "ارفع الذراع العلوية نحو السقف أو ضعها على خصرك للحفاظ على توازن الكتفين.",
                "اثبت بنصف المدة لكل جانب مع تنفس هادئ ومنتظم."
            ),
            commonMistakesAr = listOf(
                "سقوط الورك للأسفل أو التفاف الصدر نحو الأرض.",
                "ابتعاد المرفق عن مستوى الكتف مما يسبب ضغطًا على مفصل الكتف."
            ),
            mistakeCueAr = "هبوط الورك الجانبي نحو الأرض",
            easierVariationAr = "اثنِ الركبة السفلية بزاوية ٩٠ درجة وارتكز عليها بدل القدمين.",
            harderVariationAr = "ارفع الساق العلوية للأعلى (بلانك النجمة) أو أدخل الذراع أسفل الجذع ببطء.",
            safetyWarningAr = "أوقف التمرين عند الشعور بألم حاد في مفصل الكتف أو ضغط مؤلم في الرقبة."
        ),
        Exercise(
            id = "dead_bug",
            nameAr = "ديد بق (الحشرة الميتة)",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.ABS,
            targetMusclesAr = "العضلة المستعرضة العميقة للبطن، وثبات الحوض",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 12,
            repTempoSeconds = 3.2f,
            stepsAr = listOf(
                "استلقِ على ظهرك، ارفع ذراعيك مستقيمتين للأعلى وارفع ركبتيك بزاوية ٩٠ درجة.",
                "ألصق أسفل ظهرك بالأرض بلطف طوال التمرين دون ترك فراغ تحته.",
                "ازفر ومدّ الذراع اليمنى للخلف مع الساق اليسرى للأمام ببطء حتى تقترب من الأرض.",
                "عُد للوضعية الأصلية بتحكم وبدّل للجهة المعاكسة."
            ),
            commonMistakesAr = listOf(
                "تقوّس أسفل الظهر وارتفاعه عن الأرض عند مدّ الساق.",
                "تحريك الأطراف بسرعة دون تثبيت عضلات المركز."
            ),
            mistakeCueAr = "ارتفاع أسفل الظهر وتقوّسه عن الأرض",
            easierVariationAr = "اخفض كعب قدم واحدة فقط نحو الأرض دون مدّ الساق بالكامل مع إبقاء الذراعين ثابتتين.",
            harderVariationAr = "توقف ثانية واحدة والساق والذراع على بعد سنتيمترات من الأرض قبل العودة.",
            safetyWarningAr = "إن لم تستطع إبقاء أسفل الظهر ملاصقًا للأرض، قلّل مدى نزول الساق أو أوقف التمرين."
        ),
        Exercise(
            id = "bicycle_crunch",
            nameAr = "كرنش الدراجة",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.OBLIQUES,
            targetMusclesAr = "العضلات المائلة، والبطن المستقيمة العلوية والسفلية",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = false,
            baseRepsOrSeconds = 16,
            repTempoSeconds = 2.4f,
            stepsAr = listOf(
                "استلقِ على ظهرك وارفع ساقيك مثنيتين، وضع أطراف أصابعك برفق خلف أذنيك.",
                "لفّ الجذع بحيث يتجه الكتف الأيمن نحو الركبة اليسرى مع مدّ الساق اليمنى للأمام.",
                "بدّل الجهة بانسيابية وتحكم مع إبقاء المرفقين مفتوحين للخارج.",
                "تنفس بإيقاع منتظم وركز على التفاف القفص الصدري لا سحب الرأس."
            ),
            commonMistakesAr = listOf(
                "السرعة المفرطة وتحريك المرفقين فقط بدل لفّ الكتف والجذع.",
                "شدّ الرقبة للأمام باليدين."
            ),
            mistakeCueAr = "إغلاق المرفقين وسحب الرقبة بسرعة",
            easierVariationAr = "أبقِ القدمين ملامستين للأرض وارفع ركبة واحدة فقط في كل تكرار.",
            harderVariationAr = "أبطئ الإيقاع وتوقّف ثانية كاملة في قمة كل التفاف مع مدّ الساق قريبًا من الأرض.",
            safetyWarningAr = "توقّف إذا شعرت بإجهاد في الرقبة أو شد مؤلم في أسفل الظهر."
        ),
        Exercise(
            id = "leg_raises",
            nameAr = "رفع الأرجل",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.ABS,
            targetMusclesAr = "عضلات البطن السفلية ومثنيات الورك",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = false,
            baseRepsOrSeconds = 12,
            repTempoSeconds = 3.2f,
            stepsAr = listOf(
                "استلقِ على ظهرك مع وضع اليدين بجانب الجسم أو أسفل الحوض لدعم أسفل الظهر.",
                "شدّ عضلات البطن وارفع الساقين معًا للأعلى حتى زاوية ٩٠ درجة تقريبًا.",
                "أنزل الساقين ببطء وتحكم وتوقّف قبل ملامسة الأرض طالما بقي أسفل ظهرك ثابتًا.",
                "ازفر أثناء الرفع وتجنب التأرجح بالزخم."
            ),
            commonMistakesAr = listOf(
                "إنزال الساقين كثيرًا مما يسبب تقوّس أسفل الظهر وارتفاعه عن الأرض.",
                "استخدام الدفع السريع بدل التحكم العضلي البطيء."
            ),
            mistakeCueAr = "تقوّس أسفل الظهر أثناء نزول الساقين",
            easierVariationAr = "اثنِ الركبتين قليلًا أو ارفع ساقًا واحدة في كل مرة بالتناوب.",
            harderVariationAr = "أنزل الساقين خلال ٤ ثوانٍ ببطء مع رفع الذراعين عن الأرض قليلًا.",
            safetyWarningAr = "أوقف التمرين أو ارفع زاوية التوقف إذا شعرت بأي ألم في أسفل الظهر."
        ),
        Exercise(
            id = "mountain_climbers",
            nameAr = "متسلق الجبال",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.ABS,
            targetMusclesAr = "عضلات البطن والمركز، الكتفان، واللياقة القلبية",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = true,
            baseRepsOrSeconds = 30,
            repTempoSeconds = 1.6f,
            stepsAr = listOf(
                "ابدأ من وضعية البلانك المرتفع بحيث تكون اليدان أسفل الكتفين مباشرة.",
                "اسحب الركبة اليمنى باتجاه الصدر مع شدّ البطن وإبقاء الحوض منخفضًا.",
                "أعد القدم للخلف واسحب الركبة اليسرى للأمام بإيقاع منتظم وثابت.",
                "حافظ على استقامة الظهر وتنفس بشكل مستمر."
            ),
            commonMistakesAr = listOf(
                "رفع المؤخرة عاليًا والقفز بالوركين للأعلى مع كل خطوة.",
                "تراجع الكتفين للخلف بعيدًا عن مستوى اليدين."
            ),
            mistakeCueAr = "ارتفاع المؤخرة وتذبذب الحوض للأعلى",
            easierVariationAr = "ضع اليدين على حافة كرسي ثابت أو جدار وأدِّ الحركة ببطء.",
            harderVariationAr = "اسحب الركبة قطريًا نحو المرفق المعاكس لتفعيل أكبر للعضلات المائلة.",
            safetyWarningAr = "أوقف التمرين عند الشعور بألم في الرسغين أو الكتفين أو دوخة أثناء الأداء.",
            hasJump = true,
            lowImpactNameAr = "متسلق الجبال البطيء بدون قفز",
            lowImpactDescriptionAr = "اسحب كل ركبة نحو الصدر بخطوة هادئة ومتحكم بها دون أي قفز بين القدمين."
        ),
        Exercise(
            id = "russian_twist",
            nameAr = "الالتفاف الروسي",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.OBLIQUES,
            targetMusclesAr = "العضلات المائلة وعضلات البطن المستقيمة",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = false,
            baseRepsOrSeconds = 16,
            repTempoSeconds = 2.4f,
            stepsAr = listOf(
                "اجلس على الأرض مع ثني الركبتين وتثبيت الكعبين، ومِل بجذعك للخلف قليلًا بظهر مستقيم.",
                "اشبك يديك أمام صدرك وشدّ عضلات البطن.",
                "لفّ صدرك وكتفيك نحو اليمين بتحكم ثم نحو اليسار مع إبقاء الحوض ثابتًا.",
                "تنفس بانتظام وتجنب تقويس الظهر للخلف."
            ),
            commonMistakesAr = listOf(
                "تحريك اليدين فقط من جهة لأخرى دون التفاف الصدر والكتفين.",
                "تحدّب الظهر والانهيار بالصدر نحو الركبتين."
            ),
            mistakeCueAr = "تحدّب الظهر وتحريك اليدين دون الجذع",
            easierVariationAr = "أبقِ القدمين ثابتتين تمامًا على الأرض واجلس بزاوية أقرب للاستقامة.",
            harderVariationAr = "ارفع القدمين قليلًا عن الأرض مع تثبيت الركبتين وإبطاء الالتفاف.",
            safetyWarningAr = "توقّف فورًا إذا شعرت بشدّ مؤلم أو ألم حاد في أسفل الظهر."
        ),
        Exercise(
            id = "bird_dog",
            nameAr = "بيرد دوق (توازن الطائر والكلب)",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.LOWER_BACK,
            targetMusclesAr = "عضلات المركز العميقة، أسفل الظهر والأرداف",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 12,
            repTempoSeconds = 3.2f,
            stepsAr = listOf(
                "ابدأ على اليدين والركبتين (وضعية الطاولة): اليدان أسفل الكتفين والركبتان أسفل الوركين.",
                "شدّ البطن بلطف ومدّ الذراع اليمنى للأمام والساق اليسرى للخلف في خط مستقيم.",
                "حافظ على استواء الحوض دون ميلان للجانب وتجنب رفع الساق أعلى من مستوى الظهر.",
                "اثبت ثانيتين ثم عُد ببطء وبدّل الجهة."
            ),
            commonMistakesAr = listOf(
                "تقوّس أسفل الظهر عند رفع الساق عاليًا للخلف.",
                "ميلان الحوض وارتفاع أحد الوركين عن الآخر."
            ),
            mistakeCueAr = "تقوّس أسفل الظهر ورفع الساق أكثر من اللازم",
            easierVariationAr = "مدّ ساقًا واحدة للخلف فقط مع إبقاء اليدين ثابتتين على الأرض.",
            harderVariationAr = "قرّب المرفق من الركبة المعاكسة تحت البطن ثم مدّهما مجددًا دون لمس الأرض.",
            safetyWarningAr = "أوقف التمرين إذا شعرت بألم في الركبتين (استخدم بساطًا لينًا) أو ألم في أسفل الظهر."
        ),
        Exercise(
            id = "hollow_hold",
            nameAr = "الهولو هولد (الثبات المجوّف)",
            category = ExerciseCategory.ABS,
            primaryMuscle = MuscleGroup.ABS,
            targetMusclesAr = "عضلات البطن الأمامية والعميقة بالكامل",
            difficulty = DifficultyLevel.ADVANCED,
            isTimeBased = true,
            baseRepsOrSeconds = 20,
            repTempoSeconds = 3.0f,
            stepsAr = listOf(
                "استلقِ على ظهرك وألصق أسفل الظهر بالأرض بإحكام بشدّ البطن للداخل.",
                "ارفع الرأس والكتفين قليلًا عن الأرض مع إبقاء الذقن بمسافة مريحة عن الصدر.",
                "مدّ الذراعين للخلف بجانب الأذنين والساقين للأمام بزاوية مريحة تبقي أسفل ظهرك ملتصقًا.",
                "اثبت على شكل قوس خفيف مع تنفس قصير ومنتظم."
            ),
            commonMistakesAr = listOf(
                "انفصال أسفل الظهر وتقوّسه عن الأرض نتيجة خفض الساقين أكثر من طاقتك.",
                "حبس النفس بالكامل مما يرفع الضغط ويرهق الرقبة."
            ),
            mistakeCueAr = "انفصال أسفل الظهر وتقوّسه عن الأرض",
            easierVariationAr = "اثنِ الركبتين نحو الصدر قليلًا ومدّ الذراعين للأمام بجانب الفخذين.",
            harderVariationAr = "اخفض الساقين قريبًا من الأرض مع إبقاء الذراعين ممدودتين خلف الرأس.",
            safetyWarningAr = "أوقف التمرين فورًا إذا فقدت لصق أسفل الظهر بالأرض أو شعرت بألم في الرقبة أو القطنية."
        ),

        // ==================== 2. المؤخرة والأرجل (10 تمارين) ====================
        Exercise(
            id = "glute_bridge",
            nameAr = "جسر الأرداف",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "عضلات المؤخرة (الأرداف) والأفخاذ الخلفية",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 15,
            repTempoSeconds = 2.8f,
            stepsAr = listOf(
                "استلقِ على ظهرك مع ثني الركبتين وتثبيت القدمين بعرض الوركين قرب الأرداف.",
                "ادفع الأرض بالكعبين وارفع الحوض للأعلى حتى يشكل الجسم خطًا مستقيمًا من الركبة للكتف.",
                "اعصر عضلات المؤخرة بقوة في القمة لمدة ثانية مع إبقاء الضلوع منخفضة.",
                "أنزل الحوض ببطء حتى يلامس الأرض برفق ثم كرّر."
            ),
            commonMistakesAr = listOf(
                "رفع الوركين بشكل مبالغ فيه مع تقوّس أسفل الظهر بدل عصر الأرداف.",
                "الدفع بأطراف الأصابع بدل الكعبين مما ينقل الحمل للأفخاذ الأمامية."
            ),
            mistakeCueAr = "المبالغة في رفع الحوض وتقوّس أسفل الظهر",
            easierVariationAr = "قلّل مدى الرفع واثبت ثانية واحدة في الوسط مع تركيز كامل على عصر الأرداف.",
            harderVariationAr = "اثبت ٣ ثوانٍ في الأعلى في كل تكرار أو نفّذ نبضات قصيرة في القمة.",
            safetyWarningAr = "توقّف إذا شعرت بشدّ مؤلم في أسفل الظهر أو تشنج في الفخذ الخلفي."
        ),
        Exercise(
            id = "single_leg_bridge",
            nameAr = "الجسر برجل واحدة",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "الأرداف (بتركيز أحادي عالٍ)، الفخذ الخلفي وثبات الحوض",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = false,
            baseRepsOrSeconds = 10,
            repTempoSeconds = 3.0f,
            stepsAr = listOf(
                "من وضعية جسر الأرداف، ارفع ساقًا واحدة ومدّها للأمام بمحاذاة الفخذ الآخر.",
                "ادفع بكعب القدم المثبتة على الأرض لرفع الحوض للأعلى بشكل متوازن.",
                "أبقِ جانبي الحوض في مستوى واحد دون هبوط جهة الساق المرفوعة.",
                "أنزل ببطء وأتمّ التكرارات ثم بدّل للساق الأخرى."
            ),
            commonMistakesAr = listOf(
                "ميلان الحوض للجانب عند الرفع لضعف الثبات.",
                "استخدام أسفل الظهر للرفع بدل عصر عضلة الأرداف."
            ),
            mistakeCueAr = "ميلان الحوض لأحد الجانبين أثناء الرفع",
            easierVariationAr = "ارفع القدم الأخرى سنتيمترات قليلة فقط عن الأرض أو نفّذ جسر الأرداف بكلتا القدمين.",
            harderVariationAr = "أبقِ القدم المثبتة على حافة منخفضة ثابتة واثبت ثانيتين في القمة.",
            safetyWarningAr = "أوقف التمرين عند الشعور بتشنج حاد في الفخذ الخلفي أو ألم في أسفل الظهر."
        ),
        Exercise(
            id = "squat",
            nameAr = "السكوات (القرفصاء)",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "المؤخرة، الأفخاذ الأمامية والخلفية والمركز",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 15,
            repTempoSeconds = 2.8f,
            stepsAr = listOf(
                "قف والقدمان أعرض قليلًا من الكتفين مع توجيه الأصابع للخارج قليلًا.",
                "ادفع الوركين للخلف والأسفل وكأنك تجلس على كرسي مع إبقاء الصدر مرفوعًا.",
                "تأكد أن الركبتين تتحركان بنفس اتجاه أصابع القدمين دون ميلان للداخل.",
                "ادفع الأرض بوسط القدم والكعب للوقوف مجددًا وعصر الأرداف في الأعلى."
            ),
            commonMistakesAr = listOf(
                "انهيار الركبتين للداخل نحو بعضهما أثناء النزول أو الصعود.",
                "ارتفاع الكعبين عن الأرض أو تقوّس الظهر للأمام."
            ),
            mistakeCueAr = "انحناء الظهر للأمام وميلان الركبتين للداخل",
            easierVariationAr = "سكوات على كرسي: المس مقعد كرسي ثابت برفق ثم قف فورًا.",
            harderVariationAr = "سكوات بطيء (٣ ثوانٍ نزول + ثانية ثبات في الأسفل) لزيادة الشد العضلي.",
            safetyWarningAr = "أوقف التمرين أو قلّل عمق النزول إذا شعرت بألم حاد في الركبتين أو أسفل الظهر."
        ),
        Exercise(
            id = "sumo_squat",
            nameAr = "سكوات السومو",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.INNER_THIGHS,
            targetMusclesAr = "الأفخاذ الداخلية، المؤخرة والأفخاذ الأمامية",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 14,
            repTempoSeconds = 2.8f,
            stepsAr = listOf(
                "قف بوقفة واسعة أعرض من الكتفين ووجّه أصابع القدمين للخارج بزاوية ٤٥ درجة.",
                "أبقِ جذعك أكثر استقامة وانزل بالحوض مباشرة للأسفل مع فتح الركبتين للخارج.",
                "انزل حتى يصبح الفخذان موازيين للأرض تقريبًا دون رفع الكعبين.",
                "ادفع بالكعبين للصعود واعصر الأرداف والفخذين الداخليين في القمة."
            ),
            commonMistakesAr = listOf(
                "ميلان الركبتين للداخل بدل دفعهما باتجاه أصابع القدمين.",
                "انحناء الصدر للأمام بشكل مفرط."
            ),
            mistakeCueAr = "انهيار الركبتين للداخل وانحناء الصدر",
            easierVariationAr = "قلّل اتساع الوقفة قليلًا وانزل لعمق نصف سكوات مريح.",
            harderVariationAr = "أضف نبضتين صغيرتين في أسفل الحركة قبل الصعود أو ارفع الكعبين في القمة.",
            safetyWarningAr = "توقّف إذا شعرت بشد مؤلم في الفخذ الداخلي أو ألم في مفصل الورك أو الركبة."
        ),
        Exercise(
            id = "reverse_lunge",
            nameAr = "اللانج الخلفي (الاندفاع للخلف)",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "الأرداف، الأفخاذ الأمامية والخلفية والتوازن",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = false,
            baseRepsOrSeconds = 12,
            repTempoSeconds = 3.0f,
            stepsAr = listOf(
                "قف مستقيمًا والقدمان بعرض الوركين واليدان على الخصر أو أمام الصدر.",
                "اخْطُ خطوة واسعة للخلف بقدم واحدة واخفض الركبة الخلفية برفق نحو الأرض.",
                "حافظ على استقامة الجذع وثبات الركبة الأمامية فوق منتصف القدم.",
                "ادفع بكعب القدم الأمامية للعودة لوضع الوقوف ثم بدّل الساق."
            ),
            commonMistakesAr = listOf(
                "الميلان الشديد بالجذع للأمام أو فقدان التوازن بسبب خطوة ضيقة على خط واحد.",
                "ارتطام الركبة الخلفية بقوة في الأرض."
            ),
            mistakeCueAr = "انحناء الجذع للأمام وتقدم الركبة بعنف",
            easierVariationAr = "استند بإحدى يديك على جدار أو ظهر كرسي ثابت وقلّل عمق النزول.",
            harderVariationAr = "عند العودة للوقوف ارفع الركبة الخلفية للأمام دون لمس الأرض.",
            safetyWarningAr = "أوقف التمرين إذا شعرت بألم في مقدمة الركبة أو فقدان مستمر للتوازن."
        ),
        Exercise(
            id = "donkey_kick",
            nameAr = "ركلة الحمار",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "عضلة المؤخرة الكبرى (عزل مباشر)",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 14,
            repTempoSeconds = 2.6f,
            stepsAr = listOf(
                "اتخذ وضعية الطاولة على اليدين والركبتين مع شدّ البطن واستقامة الظهر.",
                "أبقِ الركبة اليمنى مثنية بزاوية ٩٠ درجة وادفع باطن القدم نحو السقف.",
                "توقّف بمستوى الفخذ الموازي للأرض واعصر المؤخرة دون تقويس أسفل الظهر.",
                "عُد ببطء دون لمس الأرض بالكامل، وأكمل التكرارات ثم بدّل الساق."
            ),
            commonMistakesAr = listOf(
                "رفع الساق عاليًا جدًا مما يسبب تقوّسًا حادًا في أسفل الظهر.",
                "أرجحة الساق بسرعة بدل العصر البطيء للأرداف."
            ),
            mistakeCueAr = "تقوّس أسفل الظهر برفع الساق أكثر من اللازم",
            easierVariationAr = "قلّل مدى الرفع مع وضع وسادة رقيقة تحت الركبة الثابتة.",
            harderVariationAr = "اثبت ثانيتين في أعلى نقطة مع أداء نبضة قصيرة في القمة.",
            safetyWarningAr = "أوقف التمرين إذا شعرت بضغط في أسفل الظهر أو ألم في الرسغين (يمكن الارتكاز على الساعدين)."
        ),
        Exercise(
            id = "fire_hydrant",
            nameAr = "فاير هايدرنت (رفع الركبة جانبيًا)",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "عضلة الأرداف الوسطى (الجانب العلوي للمؤخرة والورك)",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 14,
            repTempoSeconds = 2.6f,
            stepsAr = listOf(
                "ارتكز على اليدين والركبتين مع توزيع الوزن بالتساوي وشدّ البطن.",
                "ارفع الركبة اليمنى مثنية للجانب حتى تقترب من مستوى الورك.",
                "تجنّب ميلان الجذع للجهة المعاكسة وحافظ على استقامة المرفقين.",
                "أنزل الركبة ببطء وتحكم وكرّر قبل التبديل للجانب الآخر."
            ),
            commonMistakesAr = listOf(
                "إمالة الجذع بالكامل للجهة الأخرى لرفع الركبة أعلى.",
                "ثني المرفق المقابل وهبوط الكتف."
            ),
            mistakeCueAr = "ميلان الجذع والحوض للجانب المعاكس",
            easierVariationAr = "ارفع الركبة لمدى أقصر مع تركيز تام على ثبات الظهر والكتفين.",
            harderVariationAr = "اثبت ثانيتين في أعلى نقطة أو مدّ الساق للجانب قبل العودة.",
            safetyWarningAr = "أوقف التمرين عند الشعور بألم حاد في جانب مفصل الورك أو في الرسغين."
        ),
        Exercise(
            id = "clamshell",
            nameAr = "كلام شيل (الصدفة)",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "الأرداف الجانبية ومثبتات مفصل الورك",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = false,
            baseRepsOrSeconds = 15,
            repTempoSeconds = 2.6f,
            stepsAr = listOf(
                "استلقِ على جانبك مع ثني الركبتين بزاوية ٤٥ درجة وتطابق القدمين والوركين.",
                "اسند رأسك على ذراعك السفلية وضع يدك العلوية على خصرك للتأكد من ثبات الحوض.",
                "افتح الركبة العلوية للأعلى كالصدفة مع إبقاء القدمين متلامستين تمامًا.",
                "اعصر جانب الأرداف ثانية ثم أغلق ببطء، وأتمّ التكرارات لكل جانب."
            ),
            commonMistakesAr = listOf(
                "تدحرج الحوض للخلف مع فتح الركبة مما يلغي العزل العضلي.",
                "الأداء السريع دون شدّ عضلات جانب الأرداف."
            ),
            mistakeCueAr = "تدحرج الحوض والظهر للخلف أثناء الفتح",
            easierVariationAr = "افتح الركبة لمدى صغير ومريح مع إسناد الظهر قرب حائط لمنع التدحرج.",
            harderVariationAr = "ارفع القدمين قليلًا عن الأرض أثناء الأداء أو اثبت ٣ ثوانٍ في القمة.",
            safetyWarningAr = "توقّف إذا شعرت بوخز أو طقطقة مؤلمة داخل مفصل الورك."
        ),
        Exercise(
            id = "chair_step_up",
            nameAr = "الصعود على كرسي",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "الأرداف، الأفخاذ الأمامية وثبات الركبة",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = false,
            baseRepsOrSeconds = 12,
            repTempoSeconds = 3.0f,
            stepsAr = listOf(
                "تأكد أولًا أن الكرسي أو الدرجة ثابتة تمامًا ومسنودة على جدار ولا تنزلق.",
                "ضع قدمك اليمنى بالكامل على سطح الكرسي واضغط بكعبها للصعود للأعلى.",
                "تجنب الدفع القوي بالقدم السفلية واجعل العمل الأساسي على الساق العليا.",
                "انزل ببطء وتحكم ثم بدّل الساق أو أكمل التكرارات لكل رجل."
            ),
            commonMistakesAr = listOf(
                "القفز والدفع بالقدم الخلفية بدل الاعتماد على الرجل الموضوعة فوق الكرسي.",
                "انحناء الركبة للداخل أو الهبوط السريع بضربة قوية."
            ),
            mistakeCueAr = "الانحناء المفرط والهبوط السريع بدون تحكم",
            easierVariationAr = "استخدم درجة سلم منخفضة بدل الكرسي وتمسّك بدرابزين أو حائط.",
            harderVariationAr = "عند الصعود ارفع الركبة الحرة للأمام بتوازن ثم انزل خلال ٣ ثوانٍ ببطء.",
            safetyWarningAr = "لا تستخدم كرسيًا متحركًا أو بعجلات أبدًا؛ أوقف التمرين عند أي ألم في الركبة."
        ),
        Exercise(
            id = "wall_sit",
            nameAr = "الجلوس على الحائط",
            category = ExerciseCategory.GLUTES_LEGS,
            primaryMuscle = MuscleGroup.QUADS,
            targetMusclesAr = "الأفخاذ الأمامية، الأرداف وقوة التحمل العضلي",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = true,
            baseRepsOrSeconds = 30,
            repTempoSeconds = 3.0f,
            stepsAr = listOf(
                "أسند ظهرك ورأسك بالكامل على حائط ثابت وتقدّم بقدميك خطوتين للأمام.",
                "انزلق بظهرك للأسفل حتى تقترب زاوية الركبتين من ٩٠ درجة وتكون الركبة فوق الكاحل.",
                "ضع يديك على جانبيك أو أمام صدرك وتجنب إسنادهما على الفخذين.",
                "تنفس بعمق وهدوء طوال مدة الثبات."
            ),
            commonMistakesAr = listOf(
                "الضغط باليدين على الفخذين لتخفيف الحمل.",
                "تقريب القدمين كثيرًا من الحائط مما يدفع الركبتين للأمام ويضغط عليهما."
            ),
            mistakeCueAr = "الضغط باليدين على الركبتين وتقدم الركبتين للأمام",
            easierVariationAr = "انزل لنصف المسافة فقط (زاوية أوسع من ٩٠ درجة) لمدة ١٥-٢٠ ثانية.",
            harderVariationAr = "ارفع كعبًا واحدًا عن الأرض بالتناوب أو مدّ ساقًا واحدة للأمام لثوانٍ.",
            safetyWarningAr = "قف فورًا إذا شعرت بألم حاد داخل الركبة أو ارتجاف شديد يفقدك التوازن."
        ),

        // ==================== 3. اللياقة والتحمل (6 تمارين) ====================
        Exercise(
            id = "jumping_jacks",
            nameAr = "جمبنق جاك (القفز المفتوح)",
            category = ExerciseCategory.CARDIO,
            primaryMuscle = MuscleGroup.CARDIO_FULL,
            targetMusclesAr = "اللياقة القلبية، الكتفان، الساقان وحرق الطاقة",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = true,
            baseRepsOrSeconds = 30,
            repTempoSeconds = 1.4f,
            stepsAr = listOf(
                "قف مستقيمًا مع ضم القدمين وإرخاء الذراعين بجانب الجسم.",
                "اقفز قفزة خفيفة وافتح القدمين للجانبين مع رفع الذراعين فوق الرأس.",
                "اهبط بنعومة على مقدمة القدم مع ثني طفيف جدًا في الركبتين لامتصاص الصدمة.",
                "اقفز مجددًا للعودة لوضع البداية بإيقاع سلس وتنفس منتظم."
            ),
            commonMistakesAr = listOf(
                "الهبوط القاسي على الكعبين بركبتين مقفولتين تمامًا.",
                "رفع الكتفين نحو الأذنين وتصلب الرقبة."
            ),
            mistakeCueAr = "الهبوط القاسي بركبتين مشدودتين دون مرونة",
            easierVariationAr = "أدِّ النسخة بدون قفز عبر خطوة جانبية لكل قدم بالتناوب.",
            harderVariationAr = "زِد الإيقاع قليلًا أو أضف نصف سكوات عند فتح القدمين.",
            safetyWarningAr = "أوقف التمرين عند الشعور بألم في الكاحل أو الركبة أو ضيق نفس غير معتاد.",
            hasJump = true,
            lowImpactNameAr = "خطوة جانبية مع رفع الذراعين (بدون قفز)",
            lowImpactDescriptionAr = "اخْطُ بقدم واحدة للجانب مع رفع الذراعين فوق الرأس، ثم عُد وبدّل للقدم الأخرى بسلاسة دون قفز."
        ),
        Exercise(
            id = "high_knees",
            nameAr = "رفع الركب",
            category = ExerciseCategory.CARDIO,
            primaryMuscle = MuscleGroup.CARDIO_FULL,
            targetMusclesAr = "اللياقة القلبية، البطن السفلية ومثنيات الورك",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = true,
            baseRepsOrSeconds = 30,
            repTempoSeconds = 1.2f,
            stepsAr = listOf(
                "قف بظهر مستقيم وشدّ عضلات البطن مع ثني المرفقين بزاوية ٩٠ درجة.",
                "ارفع الركبة اليمنى نحو مستوى الخصر ثم بدّل سريعًا بالركبة اليسرى.",
                "حرّك الذراعين بتناسق مع الساقين واهبط بخفة على مقدمة القدم.",
                "حافظ على الصدر مرفوعًا وتجنب الميل للخلف."
            ),
            commonMistakesAr = listOf(
                "إمالة الجذع للخلف لمحاولة رفع الركبة أعلى.",
                "الهبوط الثقيل والصاخب على كامل القدم."
            ),
            mistakeCueAr = "الميل للخلف والهبوط الثقيل على الكعبين",
            easierVariationAr = "أدِّ المسير السريع في المكان بدون قفز مع رفع الركبتين لمستوى مريح.",
            harderVariationAr = "ارفع سرعة الإيقاع مع لمس الركبة لكف اليد المثبتة بمستوى الخصر.",
            safetyWarningAr = "توقّف إذا شعرت بألم في الركبتين أو أسفل الظهر أو دوار.",
            hasJump = true,
            lowImpactNameAr = "مسير سريع مع رفع الركب (بدون قفز)",
            lowImpactDescriptionAr = "ارفع كل ركبة نحو مستوى الخصر بخطوات نشيطة متتالية مع بقاء قدم على الأرض دائمًا."
        ),
        Exercise(
            id = "butt_kicks",
            nameAr = "ركل الخلف",
            category = ExerciseCategory.CARDIO,
            primaryMuscle = MuscleGroup.HAMSTRINGS,
            targetMusclesAr = "الأفخاذ الخلفية واللياقة الهوائية",
            difficulty = DifficultyLevel.BEGINNER,
            isTimeBased = true,
            baseRepsOrSeconds = 30,
            repTempoSeconds = 1.2f,
            stepsAr = listOf(
                "قف مستقيمًا والقدمان بعرض الوركين مع شدّ خفيف للبطن.",
                "اثنِ الركبة وارفع الكعب الأيمن للخلف باتجاه الأرداف مع إبقاء الفخذين متقاربين.",
                "بدّل للقدم اليسرى بإيقاع خفيف ومرن على مقدمة القدم.",
                "حرّك ذراعيك كالجري الخفيف وتنفس بانتظام."
            ),
            commonMistakesAr = listOf(
                "دفع الركبة للأمام بدل إبقاء الفخذ متجهًا للأسفل.",
                "الانحناء للأمام وتقويس الكتفين."
            ),
            mistakeCueAr = "انحناء الصدر للأمام وتقويس الظهر",
            easierVariationAr = "أدِّ ثني الكعب للخلف بخطوة ثابتة دون جري أو قفز.",
            harderVariationAr = "زِد سرعة التبديل مع شدّ عضلات الفخذ الخلفي في كل ركلة.",
            safetyWarningAr = "أوقف التمرين عند الشعور بألم في مقدمة الركبة أو شدّ حاد في الفخذ الخلفي.",
            hasJump = true,
            lowImpactNameAr = "ثني الكعب للخلف بدون قفز",
            lowImpactDescriptionAr = "انقل وزنك لقدم واحدة واثنِ الكعب الآخر نحو الأرداف ثم بدّل بإيقاع نشيط بدون قفز."
        ),
        Exercise(
            id = "modified_burpee",
            nameAr = "بيربي مبسّط",
            category = ExerciseCategory.CARDIO,
            primaryMuscle = MuscleGroup.CARDIO_FULL,
            targetMusclesAr = "الجسم بالكامل: البطن، الأرجل، الكتفان واللياقة القلبية",
            difficulty = DifficultyLevel.ADVANCED,
            isTimeBased = false,
            baseRepsOrSeconds = 8,
            repTempoSeconds = 3.6f,
            stepsAr = listOf(
                "من الوقوف، انزل بوضع السكوات وضع يديك بثبات على الأرض أمام قدميك.",
                "ارجع بقدميك للخلف (بالقفز الخفيف أو بالخطوة) إلى وضعية البلانك المرتفع مع شدّ البطن.",
                "أعد قدميك للأمام نحو يديك ثم قف باستقامة وارفع ذراعيك للأعلى.",
                "حافظ على ثبات الحوض في وضعية البلانك دون سقوط أسفل الظهر."
            ),
            commonMistakesAr = listOf(
                "هبوط أسفل الظهر وتقوّسه بقوة عند الانتقال لوضعية البلانك.",
                "الهبوط العنيف على الرسغين أو الركبتين."
            ),
            mistakeCueAr = "سقوط الحوض وتقوّس الظهر في مرحلة البلانك",
            easierVariationAr = "ضع يديك على كرسي ثابت وارجع بالخطوة للخلف ثم قف بدون قفز.",
            harderVariationAr = "أضف قفزة عمودية خفيفة عند الوقوف مع هبوط ناعم.",
            safetyWarningAr = "أوقف التمرين فورًا عند الشعور بدوخة، ضيق نفس شديد، أو ألم في أسفل الظهر أو الرسغين.",
            hasJump = true,
            lowImpactNameAr = "بيربي بالخطوة بدون قفز",
            lowImpactDescriptionAr = "انزل للسكوات، اخطُ بقدم ثم الأخرى للخلف إلى البلانك، ثم اخطُ للأمام وقف مع رفع الذراعين دون أي قفز."
        ),
        Exercise(
            id = "skater_jumps",
            nameAr = "قفز المتزلج",
            category = ExerciseCategory.CARDIO,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "الأرداف الجانبية، الساقان، التوازن واللياقة",
            difficulty = DifficultyLevel.INTERMEDIATE,
            isTimeBased = true,
            baseRepsOrSeconds = 30,
            repTempoSeconds = 2.0f,
            stepsAr = listOf(
                "ابدأ بوقفة رياضية مع ثني خفيف في الركبتين وميل بسيط في الجذع للأمام.",
                "اقفز جانبيًا نحو اليمين واهبط بنعومة على القدم اليمنى مع مرور القدم اليسرى خلفها.",
                "أرجح ذراعيك للتوازن واثبت لحظة للتحكم قبل القفز نحو اليسار.",
                "أبقِ الركبة متجهة للأمام وتجنب سقوطها للداخل."
            ),
            commonMistakesAr = listOf(
                "الهبوط الصلب على كاحل غير مستقر أو انحناء الركبة للداخل.",
                "تقويس الظهر بالكامل نحو الأرض."
            ),
            mistakeCueAr = "انهيار الركبة للداخل وتقويس الظهر",
            easierVariationAr = "أدِّ خطوة جانبية واسعة بدون قفز مع تثبيت القدم الخلفية على الأرض للتوازن.",
            harderVariationAr = "وسّع المسافة الجانبية والمس الأرض برفق باليد المعاكسة مع إبقاء الظهر مستقيمًا.",
            safetyWarningAr = "أوقف التمرين عند أي التواء أو ألم في الكاحل أو الركبة." ,
            hasJump = true,
            lowImpactNameAr = "خطوة المتزلج الجانبية (بدون قفز)",
            lowImpactDescriptionAr = "اخْطُ خطوة جانبية واسعة مع ثني خفيف في الركبة وتمرير القدم الأخرى للخلف بسلاسة دون قفز."
        ),
        Exercise(
            id = "jump_squat",
            nameAr = "سكوات مع قفزة",
            category = ExerciseCategory.CARDIO,
            primaryMuscle = MuscleGroup.GLUTES,
            targetMusclesAr = "المؤخرة، الأفخاذ الأمامية والقدرة الانفجارية",
            difficulty = DifficultyLevel.ADVANCED,
            isTimeBased = false,
            baseRepsOrSeconds = 10,
            repTempoSeconds = 2.6f,
            stepsAr = listOf(
                "انزل في وضعية سكوات صحيحة مع دفع الوركين للخلف وإبقاء الصدر مرفوعًا.",
                "ادفع الأرض بقوة للأعلى في قفزة خفيفة ومستقيمة مع أرجحة الذراعين للخلف.",
                "اهبط بنعومة على مقدمة القدم ثم الكعب وانتقل فورًا لثني الركبتين لامتصاص الصدمة.",
                "حافظ على استقامة الركبتين في اتجاه أصابع القدم في كل تكرار."
            ),
            commonMistakesAr = listOf(
                "الهبوط على ركبتين مستقيمتين تمامًا مما يسبب صدمة قوية للمفاصل.",
                "انغلاق الركبتين للداخل لحظة القفز أو الهبوط."
            ),
            mistakeCueAr = "الهبوط القاسي بركبتين مقفولتين ومائلتين للداخل",
            easierVariationAr = "أدِّ السكوات مع رفع الكعبين على أطراف الأصابع دون مغادرة الأرض.",
            harderVariationAr = "أضف ثباتًا لمدة ثانية في أسفل السكوات قبل كل قفزة.",
            safetyWarningAr = "تجنب القفز وأوقف التمرين إذا كان لديك ألم في الركبتين أو الكاحلين أو أسفل الظهر.",
            hasJump = true,
            lowImpactNameAr = "سكوات مع رفع الكعبين (بدون قفز)",
            lowImpactDescriptionAr = "انزل في سكوات متحكم بها ثم اصعد بقوة وارتفع على أطراف أصابع القدمين مع مدّ الذراعين دون قفز."
        )
    )

    val exercisesById: Map<String, Exercise> = allExercises.associateBy { it.id }

    fun getById(id: String): Exercise = exercisesById[id] ?: allExercises.first()

    val warmupLibrary: List<WarmupCooldownItem> = listOf(
        WarmupCooldownItem(
            id = "warmup_march",
            nameAr = "مشي نشيط مع تحريك الذراعين",
            isWarmup = true,
            durationSeconds = 60,
            instructionAr = "امشِ في مكانك بإيقاع مريح مع رفع الركبتين قليلًا وتنفس عميق لرفع حرارة الجسم.",
            animationRefId = "high_knees"
        ),
        WarmupCooldownItem(
            id = "warmup_jacks_soft",
            nameAr = "خطوة جانبية وفتح الصدر",
            isWarmup = true,
            durationSeconds = 60,
            instructionAr = "اخْطُ للجانبين برفق مع رفع الذراعين لتهيئة الكتفين والوركين دون إجهاد.",
            animationRefId = "jumping_jacks"
        ),
        WarmupCooldownItem(
            id = "warmup_hip_mobility",
            nameAr = "سكوات خفيف لتهيئة المفاصل",
            isWarmup = true,
            durationSeconds = 60,
            instructionAr = "انزل نصف سكوات بطيئة وسلسة لتنشيط الركبتين والأرداف قبل بدء الجلسة.",
            animationRefId = "squat"
        ),
        WarmupCooldownItem(
            id = "warmup_core_wake",
            nameAr = "تنشيط المركز (بيرد دوق بطيء)",
            isWarmup = true,
            durationSeconds = 60,
            instructionAr = "مدّ الذراع والساق المعاكسة ببطء لتنبيه عضلات البطن العميقة وحماية أسفل الظهر.",
            animationRefId = "bird_dog"
        )
    )

    val cooldownLibrary: List<WarmupCooldownItem> = listOf(
        WarmupCooldownItem(
            id = "cooldown_glute_stretch",
            nameAr = "إطالة الأرداف وأسفل الظهر",
            isWarmup = false,
            durationSeconds = 60,
            instructionAr = "استلقِ على ظهرك واسحب ركبتيك برفق نحو الصدر مع تنفس بطيء وعميق.",
            animationRefId = "glute_bridge"
        ),
        WarmupCooldownItem(
            id = "cooldown_hamstring",
            nameAr = "إطالة الأفخاذ الخلفية والورك",
            isWarmup = false,
            durationSeconds = 60,
            instructionAr = "تمدّد بلطف دون ألم مع إرخاء الكتفين والزفير البطيء لتهدئة نبض القلب.",
            animationRefId = "clamshell"
        ),
        WarmupCooldownItem(
            id = "cooldown_core_breath",
            nameAr = "تنفس عميق وتهدئة المركز",
            isWarmup = false,
            durationSeconds = 60,
            instructionAr = "خذ شهيقًا بطيئًا من الأنف ٤ ثوانٍ وزفيرًا هادئًا ٦ ثوانٍ لإرخاء كامل الجسم.",
            animationRefId = "bird_dog"
        )
    )
}
