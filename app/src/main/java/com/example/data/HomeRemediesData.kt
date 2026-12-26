package com.example.data

import androidx.compose.runtime.Immutable

@Immutable
data class HomeRemedy(
    val id: String,
    val condition: String,
    val summary: String,
    val safeRemedies: List<String>,
    val avoidList: List<String>,
    val callDoctorWhen: String,
)

@Immutable
data class CareInstructionCard(
    val id: String,
    val title: String,
    val timing: String,
    val checklist: List<String>,
    val safetyNote: String,
)

object HomeRemediesData {

    val remedies: List<HomeRemedy> = listOf(
        HomeRemedy(
            id = "rem_nose",
            condition = "Stuffy / Congested Nose",
            summary = "Babies breathe mostly through their noses, so gentle moisture before feeds helps tremendously.",
            safeRemedies = listOf(
                "Spray 1–2 drops of sterile saline mist in each nostril, wait 30 seconds, then gently suction with a bulb or tube aspirator.",
                "Run a clean cool-mist humidifier overnight at 40–50% humidity.",
                "Sit together in a warm steamy bathroom for 10 minutes before bedtime feed.",
                "Offer extra breast milk, formula, or water sips (6m+) to thin mucus naturally.",
            ),
            avoidList = listOf(
                "Over-the-counter decongestants or menthol rubs designed for adults.",
                "Over-suctioning more than 3–4 times a day (can irritate delicate nostril linings).",
                "Essential oils directly on skin or face near baby's nose.",
            ),
            callDoctorWhen = "Ribs pulling in while breathing, fast panting (>60/min), flaring nostrils, refusal to drink, or fever over 102°F.",
        ),
        HomeRemedy(
            id = "rem_teething",
            condition = "Teething Pain & Drool Rash",
            summary = "Cool pressure and barrier balm soothe swollen gums and damp chin skin safely.",
            safeRemedies = listOf(
                "Chill (never freeze rock-solid) a wet clean washcloth or solid silicone teether in the fridge.",
                "Massage sore swollen gums gently with a freshly washed fingertip or knuckle for 1–2 minutes.",
                "Dab drool gently—don't wipe—and coat chin/cheeks with plain petroleum jelly or fragrance-free balm before naps.",
                "Offer a cold mashed pear or chilled mesh/silicone feeder for older infants enjoying solids.",
            ),
            avoidList = listOf(
                "Amber teething necklaces (strangulation and choking hazard).",
                "Benzocaine or lidocaine numbing gels (unsafe for infants).",
                "Liquid-filled teethers that can leak or rock-hard frozen plastic that bruises gums.",
            ),
            callDoctorWhen = "True fever over 100.4°F (38°C), diarrhea, severe ear tugging, or inconsolable crying—these usually signal illness, not teeth.",
        ),
        HomeRemedy(
            id = "rem_diaper_rash",
            condition = "Mild Diaper Rash",
            summary = "Dry air plus a thick zinc oxide barrier heals most redness within 2–3 days.",
            safeRemedies = listOf(
                "Give 10–15 minutes of bare-bottom fresh air time on a washable towel once or twice daily.",
                "Rinse with warm plain water from a squeeze bottle instead of rubbing with wipes.",
                "Pat completely dry (or gently air-fan) before applying a thick frosting-like layer of zinc oxide cream.",
                "Change wet/dirty diapers promptly—especially after acidic fruit or berry solids.",
            ),
            avoidList = listOf(
                "Scented wipes, alcohol wipes, baby powder, or cornstarch.",
                "Tight plastic covers that trap moisture against irritated folds.",
            ),
            callDoctorWhen = "Blisters, pus, oozing honey-colored crusts, worsening bright red patches with satellite dots (yeast), or no improvement after 3–4 days.",
        ),
        HomeRemedy(
            id = "rem_constipation",
            condition = "Occasional Constipation",
            summary = "Starting solids often shifts bowel habits—hydration and P-fruits gently loosen hard stools.",
            safeRemedies = listOf(
                "Offer the 'P' fruits mashed or pureed: Pear, Prune, Peach, or Plum.",
                "Add 2–4 oz extra plain water daily in an open or straw cup (safe from 6–12 months).",
                "Do gentle bicycle legs and warm tummy massage clockwise around the belly button.",
                "Try a warm 10-minute evening bath to relax pelvic floor muscles.",
            ),
            avoidList = listOf(
                "Laxatives, mineral oil, or suppositories unless explicitly directed by your pediatrician.",
                "Too much banana, white rice, or applesauce on heavy solid-food days.",
            ),
            callDoctorWhen = "Hard pellet stools causing pain/tears, blood streaks, swollen rigid belly, vomiting, or more than 5 days without a stool alongside discomfort.",
        ),
        HomeRemedy(
            id = "rem_gas",
            condition = "Gas & Tummy Discomfort",
            summary = "Swallowed air from fast drinking or new veggies can trap bubbles temporarily.",
            safeRemedies = listOf(
                "Lie baby on their back and softly cycle legs in slow bicycle motions, then gently tuck knees toward tummy.",
                "Pause midway through bottles to burp gently over your shoulder or upright on your lap.",
                "Place a warm (never hot) dry washcloth on baby's belly over clothing for soothing comfort.",
                "Offer supervised tummy time 20 minutes after feeds—gentle belly pressure helps bubbles pass.",
            ),
            avoidList = listOf(
                "Herbal teas or homeopathic gripe waters without checking ingredients with your pediatrician.",
            ),
            callDoctorWhen = "Severe inconsolable crying pulling legs up repeatedly for over 2 hours, fever, green vomit, or hard distended belly.",
        ),
        HomeRemedy(
            id = "rem_dry_skin",
            condition = "Dry Skin & Mild Eczema",
            summary = "Soak-and-seal moisturizing rebuilds your baby's delicate outer skin barrier.",
            safeRemedies = listOf(
                "Keep baths short (5–10 min), lukewarm (not hot), with fragrance-free gentle cleanser.",
                "Pat skin barely damp and seal in thick fragrance-free cream or ointment within 3 minutes.",
                "Wash baby clothes in dye-free, fragrance-free liquid detergent with an extra rinse.",
                "Dress in soft breathable 100% cotton layers to prevent sweat irritation.",
            ),
            avoidList = listOf(
                "Bubble baths, fragranced lotions, fabric softeners, or scratchy wool directly on skin.",
            ),
            callDoctorWhen = "Raw cracked skin, oozing yellow crusts, severe itching interfering with sleep, or patches spreading rapidly.",
        ),
        HomeRemedy(
            id = "rem_cradle_cap",
            condition = "Cradle Cap Flakes",
            summary = "Harmless oily scalp scales that loosen smoothly with gentle softening.",
            safeRemedies = listOf(
                "Massage a few drops of plain baby oil, mineral oil, or olive oil onto flakes 15 minutes before bath.",
                "Loosen flakes softly with a clean super-soft silicone brush or damp washcloth during bath.",
                "Wash hair with mild fragrance-free baby shampoo and rinse thoroughly.",
            ),
            avoidList = listOf(
                "Picking or scratching dry scales off with fingernails (causes bleeding and infection).",
            ),
            callDoctorWhen = "Thick inflamed yellow crusts spreading behind ears/eyebrows, foul odor, redness, or swelling.",
        ),
        HomeRemedy(
            id = "rem_cough",
            condition = "Mild Cough (6–12m Safe Care)",
            summary = "Moisture and extra fluids ease mild viral coughs while airways clear themselves naturally.",
            safeRemedies = listOf(
                "Cool-mist humidifier beside the crib plus warm steamy shower sit before naps.",
                "Extra milk feeds and warm (not hot) water sips at 6m+ keep throat tissues moist.",
                "Clear post-nasal drip using saline spray and gentle suction before bedtime.",
            ),
            avoidList = listOf(
                "NEVER give honey to any baby under 12 months old (infant botulism risk!).",
                "Over-the-counter cough or cold syrups (unsafe under age 4).",
            ),
            callDoctorWhen = "Wheezing, barking seal-like cough, fast/labored breathing, fever lasting 3+ days, or cough worsening after day 5.",
        ),
        HomeRemedy(
            id = "rem_hiccups",
            condition = "Hiccups & Gentle Spit-Up",
            summary = "Almost always bothers parents more than baby—tiny diaphragms are still maturing.",
            safeRemedies = listOf(
                "Hold baby upright against your chest for 10–15 minutes after feeds.",
                "Offer a calm slow sip of milk or water (6m+) or pacifier to relax the diaphragm.",
                "Burp gently between food courses during fast eating.",
            ),
            avoidList = listOf(
                "Startling baby, holding upside down, or offering lemon/sugar folk cures.",
            ),
            callDoctorWhen = "Forceful projectile vomiting, green/yellow vomit, poor weight gain, or crying in pain with every spit-up.",
        ),
        HomeRemedy(
            id = "rem_heat_rash",
            condition = "Heat Rash (Prickly Heat)",
            summary = "Tiny pink bumps in neck rolls or creases clear swiftly once skin cools down.",
            safeRemedies = listOf(
                "Dress baby in a single loose cotton onesie or let them hang out in a diaper in a cool room.",
                "Take a cool-lukewarm rinse bath and air-dry completely without heavy greasy ointments.",
                "Keep a gentle fan circulating air indirectly in the room (not blasting straight on baby).",
            ),
            avoidList = listOf(
                "Thick petroleum ointments on active heat rash (can trap heat and plug sweat ducts).",
            ),
            callDoctorWhen = "Rash accompanied by fever, blisters, pus, or lasting longer than 3 days after cooling off.",
        ),
    )

    val careInstructions: List<CareInstructionCard> = listOf(
        CareInstructionCard(
            id = "ci_morning",
            title = "Daily Morning Care Flow",
            timing = "First 30 min after waking",
            checklist = listOf(
                "Open curtains for natural daylight to anchor tonight's circadian sleep rhythm.",
                "Change overnight diaper, check skin creases, and apply light morning moisturizer if dry.",
                "Offer main milk feed calmly before morning tasting breakfast (6–9m) or breakfast first (10–12m).",
                "Wipe gums or brush emerging teeth with a rice-grain smear of fluoride toothpaste.",
            ),
            safetyNote = "Check crib sheet freshness and keep morning hot drinks high out of lap reach.",
        ),
        CareInstructionCard(
            id = "ci_fever_dosing",
            title = "Fever & Medicine Safety Rules",
            timing = "Whenever giving OTC medicine",
            checklist = listOf(
                "Confirm exact weight-based dose with your pediatrician—never dose by age alone.",
                "Use ONLY the plastic dosing syringe included inside the medicine box (never kitchen spoons).",
                "Log the exact time and dose immediately in the Track tab so caregivers never double-dose.",
                "Double-check concentration label: infant ibuprofen (6m+ only) vs. infant acetaminophen.",
            ),
            safetyNote = "Store all medicines locked up high in original child-resistant caps; keep poison control handy.",
        ),
        CareInstructionCard(
            id = "ci_post_vaccine",
            title = "Post-Vaccine Comfort Care",
            timing = "First 24–48 hrs after shots",
            checklist = listOf(
                "Offer extra skin-to-skin cuddles, calm quiet play, and more frequent milk feeds.",
                "Apply a cool damp washcloth gently to a sore thigh injection spot for 10 minutes.",
                "Dress baby in soft light cotton layers in case a mild low-grade fever appears.",
                "Track temperature & mood in the Track tab if baby seems extra sleepy or warm.",
            ),
            safetyNote = "Call your clinic for swelling spreading far beyond the site, fever over 104°F, or inconsolable crying past 3 hours.",
        ),
        CareInstructionCard(
            id = "ci_solids_hygiene",
            title = "Safe Food Prep & Cleanup",
            timing = "Every mealtime",
            checklist = listOf(
                "Wash baby's hands and parent hands before and after meals.",
                "Test heated purees/steamed veggies on your inner wrist—lukewarm is always safest.",
                "Discard leftover spoon-touched jarred food after 2 hours at room temperature.",
                "Check high chair straps snug and feet resting firmly on footrest before first bite.",
            ),
            safetyNote = "Never add honey, whole grapes, popcorn, or thick globs of peanut butter under 12 months.",
        ),
        CareInstructionCard(
            id = "ci_bedtime",
            title = "Wind-Down Bedtime Routine",
            timing = "20–30 min before sleep",
            checklist = listOf(
                "Dim lights and switch voices softer right after dinner or evening bath.",
                "Warm bath or damp wipe, fragrance-free cream massage, clean dry diaper, sleep sack.",
                "Brush teeth gently *after* the final milk feed when baby has erupting teeth.",
                "Place baby on their back in an empty firm crib with soft white noise (under 50 dB).",
            ),
            safetyNote = "Always keep pillows, quilts, crib bumpers, and stuffed toys outside the crib under 12 months.",
        ),
    )
}
