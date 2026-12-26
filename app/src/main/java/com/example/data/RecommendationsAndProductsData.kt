package com.example.data

import androidx.compose.runtime.Immutable
import com.example.data.local.ProductItemEntity

@Immutable
data class AgeRecommendation(
    val month: Int,
    val focusHeadline: String,
    val topFoodPick: String,
    val topActivity: String,
    val sleepAdjustment: String,
    val parentSelfCare: String,
    val productSpotlight: String,
)

object RecommendationsAndProductsData {

    val ageRecommendations: List<AgeRecommendation> = listOf(
        AgeRecommendation(
            month = 6,
            focusHeadline = "Build iron stores & confident tripod sitting",
            topFoodPick = "Iron-fortified oatmeal thinned with milk + mashed avocado spear",
            topActivity = "Supported sitting treasure basket with wooden spoon & soft scarf",
            sleepAdjustment = "Aim for 2–2.5 hr wake windows and 3 predictable naps",
            parentSelfCare = "Keep one ready-to-grab bottle of water and protein snack at feeding spots.",
            productSpotlight = "High chair with adjustable footrest + silicone pre-loaded spoon",
        ),
        AgeRecommendation(
            month = 7,
            focusHeadline = "Practice independent sitting & early allergen exposure",
            topFoodPick = "Well-cooked egg strip + plain whole-milk yogurt with smashed berry",
            topActivity = "Container dump-and-fill play with large soft balls in a muffin tin",
            sleepAdjustment = "Watch for the 3-to-2 nap shift when nap 3 pushes bedtime past 8 PM",
            parentSelfCare = "Trade one evening bath or bedtime duty every other night with a partner or helper.",
            productSpotlight = "Hardware-mounted stair gate planning + soft silicone bath mat",
        ),
        AgeRecommendation(
            month = 8,
            focusHeadline = "Support crawling confidence & calm separation goodbyes",
            topFoodPick = "Flaked low-mercury salmon + soft roasted zucchini & pasta spirals",
            topActivity = "Firm pillow crawling obstacle course + peekaboo around doorways",
            sleepAdjustment = "Stay steady during the 8-month sleep regression—avoid brand-new night props",
            parentSelfCare = "Lower expectations during growth spurts; a short stroller walk resets everyone's mood.",
            productSpotlight = "Furniture wall anchor straps + foam floor play mat",
        ),
        AgeRecommendation(
            month = 9,
            focusHeadline = "Fuel the pincer grasp & prepare for pulling to stand",
            topFoodPick = "Soft diced pear, mashed black beans & quartered/flattened blueberries",
            topActivity = "Painter's tape peel rescue on a baking sheet for thumb-finger precision",
            sleepAdjustment = "Settle cleanly into 2 restorative naps with 2.75–3.25 hr wake windows",
            parentSelfCare = "Bring notes on babbling, pointing & sleep to the 9-month checkup.",
            productSpotlight = "Drop crib mattress all the way down + straw cup for daily water",
        ),
        AgeRecommendation(
            month = 10,
            focusHeadline = "Safe cruising space & solids-before-milk rhythm",
            topFoodPick = "Mini oatmeal banana pancakes + soft shredded dark-meat chicken",
            topActivity = "Couch-to-ottoman cruising bridge + barefoot rug balance play",
            sleepAdjustment = "Keep morning sunlight bright within 30 minutes of waking to anchor 2 naps",
            parentSelfCare = "Set up one gated 'Yes Space' so you can sip hot coffee safely nearby.",
            productSpotlight = "Outlet box covers + cabinet latches on lower kitchen drawers",
        ),
        AgeRecommendation(
            month = 11,
            focusHeadline = "Encourage first words, choices & cup independence",
            topFoodPick = "Egg veggie muffin bite + toast strips with thin peanut butter swirl",
            topActivity = "Weighted push wagon + 'blue cup or green cup?' tiny choices",
            sleepAdjustment = "Phase out falling asleep with bottles to protect emerging enamel",
            parentSelfCare = "Write down 2 funny baby habits this month—year one flies by so fast!",
            productSpotlight = "Soft flexible-sole outdoor shoes + pull-up diapers for wiggly changes",
        ),
        AgeRecommendation(
            month = 12,
            focusHeadline = "Celebrate year one & shift smoothly to family meals",
            topFoodPick = "Balanced low-sodium family dinner + max 16 oz whole milk/day",
            topActivity = "Toddler scavenger walk + bath water pouring with unbreakable cups",
            sleepAdjustment = "Keep 2 naps if working well; shift to 1 midday nap only when consistently fighting nap 1",
            parentSelfCare = "Schedule baby's first dentist visit & take a moment to celebrate your first year!",
            productSpotlight = "Open training cup + mineral SPF 30+ sunscreen for sunny park walks",
        ),
    )

    fun recommendationFor(month: Int): AgeRecommendation =
        ageRecommendations.firstOrNull { it.month == month } ?: ageRecommendations.first()

    val productCategories: List<String> = listOf(
        "All",
        "Feeding",
        "Sleep",
        "Safety",
        "Health & Remedies",
        "Play & Grooming",
        "Travel",
    )

    val starterProducts: List<ProductItemEntity> = listOf(
        // Feeding
        ProductItemEntity("p_highchair", "High chair with footrest", "Feeding", "Essential", "90-90-90 posture with firm foot support lowers choking risk."),
        ProductItemEntity("p_spoons", "Soft silicone pre-loaded spoons", "Feeding", "Essential", "Gentle on tender gums and easy for tiny hands to grip."),
        ProductItemEntity("p_bowl", "Suction silicone bowl & plate", "Feeding", "Helpful", "Keeps bowls anchored during enthusiastic self-feeding practice."),
        ProductItemEntity("p_straw_cup", "Weighted straw & open training cup", "Feeding", "Essential", "Supports healthy oral motor muscles for water from 6 months."),
        ProductItemEntity("p_bib", "Sleeved wipeable bib & splat mat", "Feeding", "Helpful", "Makes messy avocado and pasta learning quick to clean."),
        ProductItemEntity("p_trays", "Silicone freezer cube trays", "Feeding", "Helpful", "Batch-freeze single portions of iron-rich purees and veggies."),
        // Sleep
        ProductItemEntity("p_mattress", "Firm flat crib mattress & fitted sheets", "Sleep", "Essential", "Safest bare-crib sleeping surface under 12 months."),
        ProductItemEntity("p_sleepsack", "Wearable sleep sack (tog-rated)", "Sleep", "Essential", "Warm safe alternative to loose blankets in the crib."),
        ProductItemEntity("p_blackout", "Blackout shades or curtains", "Sleep", "Helpful", "Helps protect daytime naps and early summer mornings."),
        ProductItemEntity("p_whitenoise", "White noise sound machine", "Sleep", "Helpful", "Masks household sounds (keep under 50 dB, 6+ ft away)."),
        ProductItemEntity("p_monitor", "Video or audio baby monitor", "Sleep", "Essential", "Peace of mind during naps while keeping cords far from crib."),
        // Safety
        ProductItemEntity("p_gates", "Hardware-mounted stair gates", "Safety", "Essential", "Safest top-of-stairs barrier once crawling speeds up."),
        ProductItemEntity("p_anchors", "Wall furniture & TV anti-tip straps", "Safety", "Essential", "Prevents dressers and bookshelves from tipping when pulled."),
        ProductItemEntity("p_outlets", "Sliding outlet covers & cord boxes", "Safety", "Essential", "Stops curious fingers from reaching electrical plugs."),
        ProductItemEntity("p_latches", "Lower cabinet & toilet lid locks", "Safety", "Essential", "Secures cleaning supplies, dish pods, and bathroom hazards."),
        ProductItemEntity("p_corners", "Soft silicone furniture corner guards", "Safety", "Helpful", "Cushions sharp coffee table corners for new cruisers."),
        ProductItemEntity("p_bathmat", "Non-slip bath mat & soft spout cover", "Safety", "Essential", "Prevents sudden tub slips during wiggly seated baths."),
        // Health & Remedies
        ProductItemEntity("p_thermometer", "Digital rectal/fast thermometer", "Health & Remedies", "Essential", "Most accurate temperature check for infants under age 1."),
        ProductItemEntity("p_saline", "Sterile saline nasal mist & aspirator", "Health & Remedies", "Essential", "Gentle first-line relief for stuffy noses before feeds."),
        ProductItemEntity("p_humidifier", "Cool-mist easy-clean humidifier", "Health & Remedies", "Helpful", "Soothes congestion, dry winter air, and mild coughs."),
        ProductItemEntity("p_zinc", "Zinc oxide diaper barrier cream", "Health & Remedies", "Essential", "Thick moisture seal heals redness and prevents overnight rash."),
        ProductItemEntity("p_balm", "Fragrance-free skin ointment/balm", "Health & Remedies", "Essential", "Locks in bath moisture and protects cheeks from drool rash."),
        ProductItemEntity("p_syringe", "Spare calibrated oral dosing syringe", "Health & Remedies", "Helpful", "Ensures exact pediatrician-prescribed liquid dosing."),
        // Play & Grooming
        ProductItemEntity("p_toothbrush", "Soft infant toothbrush & fluoride paste", "Play & Grooming", "Essential", "Start brushing the very first tooth with a rice-grain smear."),
        ProductItemEntity("p_nail", "Baby nail buffer or blunt clippers", "Play & Grooming", "Essential", "Stress-free nail trims prevent face scratches."),
        ProductItemEntity("p_playmat", "Firm washable floor play mat", "Play & Grooming", "Essential", "Comfortable 'Yes Space' for rolling, crawling, and balance."),
        ProductItemEntity("p_blocks", "Stacking cups, blocks & board books", "Play & Grooming", "Helpful", "Open-ended toys that nurture pincer grasp and speech."),
        // Travel
        ProductItemEntity("p_carseat", "Rear-facing convertible car seat", "Travel", "Essential", "Safest restraint protecting head, neck, and spine through age 2+."),
        ProductItemEntity("p_sun", "Mineral SPF 30+ sunscreen & sun hat", "Travel", "Essential", "Safe sun protection for exposed skin starting at 6 months."),
        ProductItemEntity("p_travelcrib", "Portable pack-and-play crib", "Travel", "Helpful", "Safe flat sleep surface anywhere away from home."),
    )
}
