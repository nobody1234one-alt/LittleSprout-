package com.example.data

object SafetyHealthData {

    val checklistItems: List<SafetyChecklistItem> = listOf(
        // Living Area
        SafetyChecklistItem("s_liv_1", SafetyRoom.LIVING, "Anchor tall furniture & TVs to wall studs", "Cruising and pulling up on bookshelves or consoles causes dangerous tip-overs."),
        SafetyChecklistItem("s_liv_2", SafetyRoom.LIVING, "Cover electrical outlets & conceal cords", "Use sliding tamper-resistant covers or box shields; keep phone chargers out of reach."),
        SafetyChecklistItem("s_liv_3", SafetyRoom.LIVING, "Add soft corner guards to sharp tables", "Protects wobbling sitters and new standing cruisers from forehead bumps."),
        SafetyChecklistItem("s_liv_4", SafetyRoom.LIVING, "Install hardware-mounted gates at stairs", "Pressure gates can slip under pushing weight at the top of staircases."),
        SafetyChecklistItem("s_liv_5", SafetyRoom.LIVING, "Secure window blind cords & lock windows", "Eliminates strangulation hazards and keeps windows limited to under 4 inches opening."),
        // Kitchen & Dining
        SafetyChecklistItem("s_kit_1", SafetyRoom.KITCHEN, "Lock lower cabinets & cleaning drawers", "Move detergents, dish pods, trash bags, and sharp utensils above waist height."),
        SafetyChecklistItem("s_kit_2", SafetyRoom.KITCHEN, "Cook on back burners with handles turned in", "Prevents curious toddlers from grabbing hot pans or boiling water."),
        SafetyChecklistItem("s_kit_3", SafetyRoom.KITCHEN, "Fasten high chair 5-point harness every meal", "Prevents sudden standing climbs and backward falls out of the chair."),
        SafetyChecklistItem("s_kit_4", SafetyRoom.KITCHEN, "Do the toilet-paper-roll choke scan", "Sweep floor for coins, magnets, button batteries, pet kibble, and fallen grapes."),
        // Sleep & Nursery
        SafetyChecklistItem("s_bed_1", SafetyRoom.BEDROOM, "Lower crib mattress before pulling up", "Keeps baby safely contained as standing and leaning over the rail begins."),
        SafetyChecklistItem("s_bed_2", SafetyRoom.BEDROOM, "Keep crib completely bare (fitted sheet only)", "Zero pillows, bumpers, quilts, or stuffed animals before 12 months."),
        SafetyChecklistItem("s_bed_3", SafetyRoom.BEDROOM, "Place crib away from windows & hanging art", "Eliminates reach to curtains, cords, monitors, or framed wall glass."),
        SafetyChecklistItem("s_bed_4", SafetyRoom.BEDROOM, "Keep smoke & carbon monoxide alarms tested", "Test batteries monthly on every sleeping floor."),
        // Bath & Changing
        SafetyChecklistItem("s_bath_1", SafetyRoom.BATH, "Set water heater max to 120°F (49°C)", "Prevents accidental scald burns when turning faucets."),
        SafetyChecklistItem("s_bath_2", SafetyRoom.BATH, "Use non-slip bath mat & soft spout cover", "Protects active seated bathers from sudden slips and head bumps."),
        SafetyChecklistItem("s_bath_3", SafetyRoom.BATH, "Lock toilet lids & store meds up high", "Always keep medicines, vitamins, and mouthwash locked away in child-resistant bottles."),
        SafetyChecklistItem("s_bath_4", SafetyRoom.BATH, "Never leave unattended near any water", "Empty buckets, kiddie pools, and bathtubs immediately after use."),
        // On the Go
        SafetyChecklistItem("s_trv_1", SafetyRoom.TRAVEL, "Keep car seat rear-facing & pinch-tested", "Safest position protecting delicate neck and spine in sudden stops."),
        SafetyChecklistItem("s_trv_2", SafetyRoom.TRAVEL, "Remove bulky coats before buckling in", "Puffy fabric compresses in a crash, leaving dangerous harness slack."),
        SafetyChecklistItem("s_trv_3", SafetyRoom.TRAVEL, "Check sunscreen & stroller shade after 6m", "Mineral SPF 30+ and sun hats protect sensitive baby skin outdoors."),
    )

    val gaggingVsChoking: List<EmergencyComparison> = listOf(
        EmergencyComparison(
            aspect = "Sound",
            gagging = "Noisy: coughing, retching, sputtering, crying",
            choking = "Silent or high-pitched whistle — cannot cry or cough effectively",
        ),
        EmergencyComparison(
            aspect = "Face Color",
            gagging = "Turns bright red or flushed from effort",
            choking = "Turns pale, dusky gray, or bluish around lips",
        ),
        EmergencyComparison(
            aspect = "Airflow",
            gagging = "Air is moving — normal protective reflex learning solids",
            choking = "Airway blocked — urgent medical emergency",
        ),
        EmergencyComparison(
            aspect = "What To Do",
            gagging = "Stay calm, do NOT sweep fingers in mouth (may push food back). Let baby work it forward and offer gentle verbal reassurance.",
            choking = "Call emergency services (911/local). For infants under 1 year: give 5 firm back blows between shoulder blades (face down, head lower than chest), then 5 two-finger chest thrusts. Repeat until object clears.",
        ),
    )

    val infantChokingSteps: List<CareStep> = listOf(
        CareStep(1, "Shout for help & call emergency services", "Ask someone nearby to call 911/emergency services immediately (or use speakerphone while acting)."),
        CareStep(2, "Position baby face-down", "Rest baby along your forearm supporting the jaw and head firmly (never covering mouth), tilted downward with head lower than chest."),
        CareStep(3, "Give 5 firm back blows", "Deliver 5 sharp blows between baby's shoulder blades using the heel of your free hand."),
        CareStep(4, "Flip carefully & give 5 chest thrusts", "Sandwich head/neck securely, turn face-up angled downward, and press 2 fingers straight down 1.5 inches on center of chest just below nipple line 5 times."),
        CareStep(5, "Check & repeat", "Look inside mouth *only* if you clearly see the object—never do a blind finger sweep. Repeat cycles until clear or baby cries/breathes. Take an infant CPR class locally for hands-on muscle memory!"),
    )

    val feverRows: List<FeverRow> = listOf(
        FeverRow("97.7–99.5°F (36.5–37.5°C)", "Normal Baby Temp", "Keep clothing light, stay hydrated, enjoy normal day.", false),
        FeverRow("99.6–100.3°F (37.6–37.9°C)", "Mildly Warm", "Common after warm baths, active crying, or warm rooms. Recheck in 30 minutes.", false),
        FeverRow("100.4–102°F (38.0–38.9°C)", "Low-Grade Fever", "Offer extra breast milk/formula/water, light cotton layer, calm cuddles. Treat discomfort (not just the number) per pediatrician guidance.", false),
        FeverRow("102.2–103.9°F (39.0–39.9°C)", "Moderate Fever", "Call your pediatrician for guidance, watch wet diapers (aim for 4–6+/24 hrs), keep baby resting comfortably.", true),
        FeverRow("104°F+ (40°C+) OR Any Red Flag", "Urgent Evaluation", "Seek immediate pediatric care—also urgent for ANY fever with trouble breathing, extreme lethargy, stiff neck, purple/unblanching rash, or dehydration (no wet diaper 6–8 hrs).", true),
    )

    val urgentRedFlags: List<String> = listOf(
        "Labored breathing: ribs pulling in, nostrils flaring, rapid panting, or grunting sounds.",
        "Unusual drowsiness, limpness, inconsolable high-pitched crying, or hard to wake.",
        "Signs of dehydration: fewer than 3–4 wet diapers in 24 hours, dry lips, or no tears when crying.",
        "Rash of tiny purple/dark red spots that does NOT fade when pressed with a clear glass.",
        "Repeated forceful vomiting, green/bloody vomit, or swelling of lips/tongue/eyes.",
        "Fall from a height (bed/changing table) followed by vomiting, uneven pupils, or behavior change.",
    )

    val checkupSchedule: List<VaccineCheckup> = listOf(
        VaccineCheckup(
            monthLabel = "6 Months",
            screenings = listOf("Length, weight & head circumference chart", "Vision gaze tracking & hip movement", "Solids & iron readiness review", "Postpartum caregiver check-in"),
            typicalVaccines = listOf("DTaP (3rd dose)", "Hib (3rd dose)", "Polio / IPV (3rd dose)", "PCV (3rd dose)", "Rotavirus (final/3rd)", "Hep B (3rd) & seasonal Flu/RSV if eligible"),
            parentQuestions = listOf("How should I introduce peanut and egg safely?", "Does my baby still need Vitamin D drops?", "What is my baby's weight-based fever medicine dose?"),
        ),
        VaccineCheckup(
            monthLabel = "9 Months",
            screenings = listOf("Formal developmental screening (sitting, babbling, eye contact, social cues)", "Growth curve review", "Oral health & fluoride check", "Possible early anemia/iron screening"),
            typicalVaccines = listOf("Catch-up doses if any were missed", "Seasonal Flu/COVID boosters per current schedule"),
            parentQuestions = listOf("How do I transition from 3 naps to 2?", "When should I lower the crib mattress all the way?", "Is my baby's babbling and pointing on track?"),
        ),
        VaccineCheckup(
            monthLabel = "12 Months",
            screenings = listOf("First birthday growth milestones", "Blood iron/hemoglobin & lead finger-prick check", "Walking/cruising & first-words check", "Dental home referral"),
            typicalVaccines = listOf("MMR (1st dose)", "Varicella / Chickenpox (1st dose)", "Hep A (1st dose)", "Hib & PCV booster doses"),
            parentQuestions = listOf("How should we transition to whole cow's milk or soy milk?", "When is it safe to drop bottles completely?", "How do we plan our first dentist visit?"),
        ),
    )
}
