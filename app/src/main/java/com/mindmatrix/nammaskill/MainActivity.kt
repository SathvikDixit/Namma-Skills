package com.mindmatrix.nammaskill

import android.Manifest
import android.app.Activity
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import kotlin.math.roundToInt

private data class Trade(
    val id: String,
    val label: String,
    val color: Int
)

private data class Course(
    val id: Int,
    val title: String,
    val trade: String,
    val duration: String,
    val durationLabel: String,
    val starts: String,
    val center: String,
    val town: String,
    val distance: String,
    val stipend: String,
    val seats: Int,
    val guarantee: Boolean,
    val trainer: String,
    val contact: String,
    val x: Float,
    val y: Float,
    val outcomes: List<String>,
    val eligibility: String,
    val summary: String
)

private data class Story(
    val name: String,
    val village: String,
    val trade: String,
    val outcome: String,
    val earnings: String,
    val accent: Int
)

private data class CandidateProfile(
    var name: String = "Ravi Kumar",
    var village: String = "Honnenahalli",
    var mobile: String = "+91 98765 43210",
    var education: String = "PUC completed",
    var skills: String = "Basic tools, Kannada and English reading",
    var goal: String = "start local self-employment within three months"
)

class MainActivity : Activity() {
    private lateinit var contentHost: FrameLayout
    private lateinit var bottomNav: LinearLayout

    private val trades = listOf(
        Trade("all", "All", Color.rgb(51, 65, 85)),
        Trade("electrician", "Electrician", Color.rgb(15, 118, 110)),
        Trade("tailoring", "Tailoring", Color.rgb(190, 18, 60)),
        Trade("coding", "Coding", Color.rgb(37, 99, 235)),
        Trade("mobile", "Mobile Repair", Color.rgb(124, 45, 18)),
        Trade("food", "Food Processing", Color.rgb(180, 83, 9)),
        Trade("farm", "Farm Tools", Color.rgb(21, 128, 61))
    )

    private val courses = listOf(
        Course(
            id = 1,
            title = "Solar Electrician Starter Batch",
            trade = "electrician",
            duration = "short",
            durationLabel = "45 days",
            starts = "May 14",
            center = "Kaveri Rural Skill Centre",
            town = "Mandya",
            distance = "4.2 km",
            stipend = "Rs 1,500",
            seats = 12,
            guarantee = true,
            trainer = "Ramesh K.",
            contact = "+91 90000 11001",
            x = 68f,
            y = 42f,
            outcomes = listOf("House wiring basics", "Solar panel servicing", "Tool kit orientation"),
            eligibility = "SSLC pass or hands-on electrical interest",
            summary = "Short-term course for youth who want quick entry into wiring, inverter support, and solar maintenance work."
        ),
        Course(
            id = 2,
            title = "Industrial Sewing and Boutique Setup",
            trade = "tailoring",
            duration = "long",
            durationLabel = "90 days",
            starts = "May 21",
            center = "Sri Lakshmi Vocational Hub",
            town = "Maddur",
            distance = "9.8 km",
            stipend = "Rs 2,000",
            seats = 18,
            guarantee = true,
            trainer = "Shaila M.",
            contact = "+91 90000 11002",
            x = 42f,
            y = 58f,
            outcomes = listOf("Machine operation", "Blouse and uniform stitching", "Self-employment pricing"),
            eligibility = "Open to beginners",
            summary = "Longer course with practice hours, order handling, and micro-business support for home-based tailoring."
        ),
        Course(
            id = 3,
            title = "Mobile Phone Repair Counter",
            trade = "mobile",
            duration = "short",
            durationLabel = "30 days",
            starts = "May 11",
            center = "Taluk Youth Training Room",
            town = "Srirangapatna",
            distance = "6.5 km",
            stipend = "Rs 1,000",
            seats = 9,
            guarantee = false,
            trainer = "Imran P.",
            contact = "+91 90000 11003",
            x = 58f,
            y = 27f,
            outcomes = listOf("Screen replacement", "Battery diagnostics", "Counter service workflow"),
            eligibility = "PUC preferred",
            summary = "Fast practical batch for common smartphone repairs and service desk basics."
        ),
        Course(
            id = 4,
            title = "Village Web Services Assistant",
            trade = "coding",
            duration = "long",
            durationLabel = "75 days",
            starts = "Jun 03",
            center = "Digital Grama Lab",
            town = "Pandavapura",
            distance = "13.1 km",
            stipend = "Rs 2,500",
            seats = 15,
            guarantee = true,
            trainer = "Nandini S.",
            contact = "+91 90000 11004",
            x = 32f,
            y = 34f,
            outcomes = listOf("HTML forms", "Government portal support", "Basic data entry automation"),
            eligibility = "Basic computer knowledge",
            summary = "Builds digital service skills for village kiosks, local shops, and small business support work."
        ),
        Course(
            id = 5,
            title = "Millet Snacks and Packaging",
            trade = "food",
            duration = "short",
            durationLabel = "21 days",
            starts = "May 18",
            center = "Women Enterprise Kitchen",
            town = "Nagamangala",
            distance = "18.4 km",
            stipend = "Rs 800",
            seats = 20,
            guarantee = false,
            trainer = "Geetha R.",
            contact = "+91 90000 11005",
            x = 75f,
            y = 70f,
            outcomes = listOf("Hygiene process", "Batch costing", "Local shop supply"),
            eligibility = "Open to self-help group members",
            summary = "Hands-on food processing course for small group businesses and local packaged snacks."
        ),
        Course(
            id = 6,
            title = "Farm Pump and Sprayer Service",
            trade = "farm",
            duration = "short",
            durationLabel = "35 days",
            starts = "Jun 09",
            center = "Krishi Equipment Shed",
            town = "Malavalli",
            distance = "21.0 km",
            stipend = "Rs 1,200",
            seats = 10,
            guarantee = true,
            trainer = "Devaraj H.",
            contact = "+91 90000 11006",
            x = 50f,
            y = 78f,
            outcomes = listOf("Pump repair", "Sprayer maintenance", "Seasonal service planning"),
            eligibility = "Mechanical interest",
            summary = "Practical repair training for youth who want seasonal farm equipment service income."
        )
    )

    private val stories = listOf(
        Story(
            name = "Asha",
            village = "Maddur",
            trade = "Tailoring",
            outcome = "Started uniform stitching orders for two nearby schools.",
            earnings = "Rs 12k/month",
            accent = Color.rgb(190, 18, 60)
        ),
        Story(
            name = "Manjunath",
            village = "Srirangapatna",
            trade = "Mobile Repair",
            outcome = "Runs an evening repair counter with a local stationery shop.",
            earnings = "Rs 9k/month",
            accent = Color.rgb(124, 45, 18)
        ),
        Story(
            name = "Kavya",
            village = "Pandavapura",
            trade = "Digital Services",
            outcome = "Handles forms, scanning, and online applications for her gram panchayat area.",
            earnings = "Rs 15k/month",
            accent = Color.rgb(37, 99, 235)
        )
    )

    private var activeTab = "courses"
    private var selectedTrade = "all"
    private var selectedDuration = "all"
    private var onlyGuarantee = false
    private var searchQuery = ""
    private var alertsEnabled = true
    private var activeCourse = courses.first()
    private var interestCourse = courses.first()
    private var profile = CandidateProfile()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createNotificationChannel()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.statusBarColor = SURFACE
            window.navigationBarColor = SURFACE
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(SURFACE)
            setPadding(dp(14), dp(12), dp(14), dp(10))
        }

        root.addView(buildHeader(), lpMatchWrap())

        contentHost = FrameLayout(this)
        root.addView(contentHost, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))

        bottomNav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            background = rounded(Color.WHITE, radius = 10, strokeColor = LINE)
            setPadding(dp(5), dp(5), dp(5), dp(5))
        }
        root.addView(bottomNav, lpMatch(dp(64)).withTop(dp(10)))

        setContentView(root)
        switchTab("courses")
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == NOTIFICATION_PERMISSION && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
            showTrainingNotification()
        }
    }

    private fun buildHeader(): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 0, 0, dp(10))
        }

        val logo = RainbowLogoView(this)
        row.addView(logo, LinearLayout.LayoutParams(dp(48), dp(42)).withRight(dp(10)))

        val titleGroup = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        titleGroup.addView(label("MindMatrix", 16f, WINE, true), lpMatchWrap())
        titleGroup.addView(label("Namma-Skill Tracker", 12f, INDIGO, true), lpMatchWrap())
        row.addView(titleGroup, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))

        val alertButton = smallButton(if (alertsEnabled) "Alerts On" else "Alerts")
        alertButton.setOnClickListener {
            alertsEnabled = !alertsEnabled
            if (alertsEnabled) {
                maybeAskNotificationPermission()
                Toast.makeText(this, "Training alerts enabled", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Training alerts paused", Toast.LENGTH_SHORT).show()
            }
            switchTab(activeTab)
        }
        row.addView(alertButton, LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(42)))
        return row
    }

    private fun switchTab(tab: String) {
        activeTab = tab
        renderBottomNav()
        when (tab) {
            "centers" -> showCenters()
            "stories" -> showStories()
            "apply" -> showApply()
            else -> showCourses()
        }
    }

    private fun renderBottomNav() {
        bottomNav.removeAllViews()
        listOf(
            "courses" to "Courses",
            "centers" to "Centers",
            "stories" to "Stories",
            "apply" to "Apply"
        ).forEach { (tab, label) ->
            val button = Button(this).apply {
                text = label
                textSize = 12f
                isAllCaps = false
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(if (activeTab == tab) TEAL else MUTED)
                background = rounded(if (activeTab == tab) MINT else Color.TRANSPARENT, radius = 8)
                setOnClickListener { switchTab(tab) }
            }
            bottomNav.addView(button, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f))
        }
    }

    private fun showCourses() {
        val page = createPage()
        addTitle(page, "Project 30", "Training Opportunity Tracker", "${filteredCourses().size} batches")

        if (alertsEnabled) {
            val next = upcomingCourse()
            val alert = label("Next ${tradeLabel(selectedTrade)} batch: ${next.title} on ${next.starts}", 13f, BROWN, true)
            alert.setPadding(dp(12), dp(10), dp(12), dp(10))
            alert.background = rounded(PALE_YELLOW, radius = 8, strokeColor = YELLOW_LINE)
            page.addView(alert, lpMatchWrap().withTop(dp(12)))
        }

        val search = EditText(this).apply {
            hint = "Search course, center, town"
            setSingleLine(true)
            setText(searchQuery)
            textSize = 14f
            setTextColor(TEXT)
            setHintTextColor(MUTED)
            background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
            setPadding(dp(12), 0, dp(12), 0)
        }
        page.addView(search, lpMatch(dp(48)).withTop(dp(12)))

        val courseList = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = s?.toString().orEmpty()
                renderCourseList(courseList)
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })

        page.addView(buildDurationRow(), lpMatch(dp(44)).withTop(dp(10)))
        page.addView(buildGuaranteeRow(courseList), lpMatchWrap().withTop(dp(10)))
        page.addView(buildTradeScroller(), lpMatchWrap().withTop(dp(10)))
        page.addView(courseList, lpMatchWrap().withTop(dp(10)))

        renderCourseList(courseList)
    }

    private fun buildDurationRow(): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            background = rounded(Color.rgb(232, 240, 239), radius = 8)
            setPadding(dp(4), dp(4), dp(4), dp(4))
        }
        listOf("all" to "All", "short" to "Short", "long" to "Long").forEach { (value, title) ->
            val button = Button(this).apply {
                text = title
                textSize = 13f
                isAllCaps = false
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(if (selectedDuration == value) TEAL else MUTED)
                background = rounded(if (selectedDuration == value) Color.WHITE else Color.TRANSPARENT, radius = 6)
                setOnClickListener {
                    selectedDuration = value
                    showCourses()
                }
            }
            row.addView(button, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f))
        }
        return row
    }

    private fun buildGuaranteeRow(courseList: LinearLayout): View {
        return Switch(this).apply {
            text = "Job guarantee batches only"
            textSize = 14f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(TEXT)
            isChecked = onlyGuarantee
            setPadding(dp(2), 0, 0, 0)
            setOnCheckedChangeListener { _, checked ->
                onlyGuarantee = checked
                renderCourseList(courseList)
            }
        }
    }

    private fun buildTradeScroller(): View {
        val scroll = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
        }
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        trades.forEach { trade ->
            val chip = Button(this).apply {
                text = trade.label
                textSize = 13f
                isAllCaps = false
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(if (selectedTrade == trade.id) TEAL else TEXT)
                background = rounded(
                    if (selectedTrade == trade.id) MINT else Color.WHITE,
                    radius = 8,
                    strokeColor = if (selectedTrade == trade.id) TEAL else LINE
                )
                setOnClickListener {
                    selectedTrade = trade.id
                    showCourses()
                }
            }
            row.addView(chip, LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(40)).withRight(dp(8)))
        }
        scroll.addView(row, lpWrapWrap())
        return scroll
    }

    private fun renderCourseList(container: LinearLayout) {
        container.removeAllViews()
        val visibleCourses = filteredCourses()
        if (visibleCourses.isEmpty()) {
            val empty = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(dp(20), dp(28), dp(20), dp(28))
                background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
            }
            empty.addView(label("No matching batches", 18f, TEXT, true), lpWrapWrap())
            empty.addView(label("Try another trade or duration.", 14f, MUTED, false).withTopPadding(dp(8)), lpWrapWrap())
            container.addView(empty, lpMatchWrap())
            return
        }

        visibleCourses.forEach { course ->
            container.addView(courseCard(course), lpMatchWrap().withBottom(dp(10)))
        }
    }

    private fun courseCard(course: Course): View {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(
                Color.WHITE,
                radius = 8,
                strokeColor = if (course.id == activeCourse.id) TEAL else LINE,
                strokeWidth = if (course.id == activeCourse.id) 2 else 1
            )
            isClickable = true
            setOnClickListener {
                activeCourse = course
                switchTab("centers")
            }
        }

        val body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(10))
        }
        body.addView(label(course.title, 17f, TEXT, true), lpMatchWrap())
        body.addView(label("${course.center} - ${course.town}", 13f, MUTED, false), lpMatchWrap().withTop(dp(5)))
        body.addView(metaText("${course.durationLabel}  |  ${course.distance}  |  ${if (course.guarantee) "Job guarantee" else "Counselling support"}"), lpMatchWrap().withTop(dp(8)))
        card.addView(body, lpMatchWrap())

        val actions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(8), dp(12), dp(12))
        }
        actions.addView(label("${course.seats} seats - Starts ${course.starts}", 12f, MUTED, true), LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))

        val button = filledButton("Interested")
        button.setOnClickListener {
            markInterest(course)
        }
        actions.addView(button, LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(40)))
        card.addView(actions, lpMatchWrap())
        return card
    }

    private fun showCenters() {
        val page = createPage()
        addTitle(page, "Center Map", "${activeCourse.town} district view", activeCourse.distance)

        val map = FrameLayout(this).apply {
            background = rounded(Color.rgb(237, 247, 239), radius = 8, strokeColor = LINE)
            clipToOutline = true
        }
        map.addView(DistrictMapView(this), FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        courses.forEachIndexed { index, course ->
            val marker = TextView(this).apply {
                text = (index + 1).toString()
                gravity = Gravity.CENTER
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(Color.WHITE)
                background = oval(if (course.id == activeCourse.id) TEAL else WINE)
                elevation = dp(4).toFloat()
                setOnClickListener {
                    activeCourse = course
                    showCenters()
                }
            }
            map.addView(marker, FrameLayout.LayoutParams(dp(34), dp(34)))
            map.post {
                marker.x = (map.width * course.x / 100f) - dp(17)
                marker.y = (map.height * course.y / 100f) - dp(17)
            }
        }
        page.addView(map, lpMatch(dp(280)).withTop(dp(12)))

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
        }
        card.addView(label(activeCourse.center, 19f, TEXT, true), lpMatchWrap())
        card.addView(label(activeCourse.summary, 14f, BODY, false), lpMatchWrap().withTop(dp(8)))

        val detailRows = listOf(
            "Trainer" to activeCourse.trainer,
            "Eligibility" to activeCourse.eligibility,
            "Stipend" to activeCourse.stipend,
            "Contact" to activeCourse.contact
        )
        detailRows.forEach { (name, value) ->
            card.addView(infoRow(name, value), lpMatchWrap().withTop(dp(9)))
        }

        card.addView(label("Outcomes", 15f, TEXT, true), lpMatchWrap().withTop(dp(12)))
        activeCourse.outcomes.forEach { outcome ->
            card.addView(label("- $outcome", 14f, BODY, false), lpMatchWrap().withTop(dp(5)))
        }

        val summaryButton = filledButton("Generate candidate summary")
        summaryButton.setOnClickListener {
            markInterest(activeCourse)
        }
        card.addView(summaryButton, lpMatch(dp(46)).withTop(dp(14)))
        page.addView(card, lpMatchWrap().withTop(dp(12)))
    }

    private fun showStories() {
        val page = createPage()
        addTitle(page, "Success Stories", "Local outcomes", "3 alumni")

        stories.forEachIndexed { index, story ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
            }
            card.addView(StoryVisualView(this, story.accent, index), LinearLayout.LayoutParams(dp(112), dp(146)))

            val textGroup = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(12), dp(12), dp(12), dp(12))
            }
            textGroup.addView(pill(story.trade, story.accent), lpWrapWrap())
            textGroup.addView(label("${story.name}, ${story.village}", 16f, TEXT, true), lpMatchWrap().withTop(dp(9)))
            textGroup.addView(label(story.outcome, 13f, BODY, false), lpMatchWrap().withTop(dp(6)))
            textGroup.addView(label(story.earnings, 14f, TEAL, true), lpMatchWrap().withTop(dp(8)))
            card.addView(textGroup, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
            page.addView(card, lpMatchWrap().withTop(if (index == 0) dp(12) else dp(10)))
        }
    }

    private fun showApply() {
        val page = createPage()
        addTitle(page, "Apply", "Candidate profile", interestCourse.starts)

        val selectedCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = rounded(MINT, radius = 8, strokeColor = Color.rgb(125, 211, 199))
        }
        selectedCard.addView(label("Selected batch", 12f, TEAL, true), lpMatchWrap())
        selectedCard.addView(label(interestCourse.title, 17f, TEXT, true), lpMatchWrap().withTop(dp(5)))
        selectedCard.addView(label("${interestCourse.center} - ${interestCourse.town}", 13f, BODY, false), lpMatchWrap().withTop(dp(5)))
        page.addView(selectedCard, lpMatchWrap().withTop(dp(12)))

        val summaryText = label(candidateSummary(), 14f, BODY, false)
        fun refreshSummary() {
            summaryText.text = candidateSummary()
        }

        page.addView(inputField("Name", profile.name) {
            profile.name = it
            refreshSummary()
        }, lpMatchWrap().withTop(dp(12)))
        page.addView(inputField("Village", profile.village) {
            profile.village = it
            refreshSummary()
        }, lpMatchWrap().withTop(dp(10)))
        page.addView(inputField("Mobile", profile.mobile) {
            profile.mobile = it
            refreshSummary()
        }, lpMatchWrap().withTop(dp(10)))
        page.addView(inputField("Education", profile.education) {
            profile.education = it
            refreshSummary()
        }, lpMatchWrap().withTop(dp(10)))
        page.addView(inputField("Skills", profile.skills) {
            profile.skills = it
            refreshSummary()
        }, lpMatchWrap().withTop(dp(10)))
        page.addView(inputField("Goal", profile.goal) {
            profile.goal = it
            refreshSummary()
        }, lpMatchWrap().withTop(dp(10)))

        val summaryCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
        }
        summaryCard.addView(label("Generated Summary", 12f, MUTED, true), lpMatchWrap())
        summaryCard.addView(summaryText, lpMatchWrap().withTop(dp(8)))

        val actions = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }
        val copy = darkButton("Copy")
        copy.setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("Candidate Summary", candidateSummary()))
            Toast.makeText(this, "Candidate summary copied", Toast.LENGTH_SHORT).show()
        }
        actions.addView(copy, LinearLayout.LayoutParams(0, dp(44), 1f).withRight(dp(8)))

        val send = filledButton("Send")
        send.setOnClickListener {
            Toast.makeText(this, "Center notified for counselling call", Toast.LENGTH_SHORT).show()
        }
        actions.addView(send, LinearLayout.LayoutParams(0, dp(44), 1f))
        summaryCard.addView(actions, lpMatchWrap().withTop(dp(12)))
        page.addView(summaryCard, lpMatchWrap().withTop(dp(14)))

        val impact = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
        }
        impact.addView(label("Impact goals", 17f, TEXT, true), lpMatchWrap())
        listOf(
            "Skill India bridge for rural youth",
            "Faster job-ready course discovery",
            "Equal opportunity across villages"
        ).forEach {
            impact.addView(label("- $it", 14f, BODY, false), lpMatchWrap().withTop(dp(8)))
        }
        page.addView(impact, lpMatchWrap().withTop(dp(14)))
    }

    private fun markInterest(course: Course) {
        activeCourse = course
        interestCourse = course
        if (alertsEnabled) {
            maybeAskNotificationPermission()
        }
        Toast.makeText(this, "Candidate summary generated for ${course.center}", Toast.LENGTH_SHORT).show()
        switchTab("apply")
    }

    private fun candidateSummary(): String {
        return "${profile.name} from ${profile.village} is interested in ${interestCourse.title} at ${interestCourse.center}, ${interestCourse.town}. " +
            "The candidate has ${profile.education.lowercase()} and current skills in ${profile.skills.lowercase()}. " +
            "Goal: ${profile.goal}. Suggested fit: ${interestCourse.durationLabel} ${tradeLabel(interestCourse.trade)} batch starting ${interestCourse.starts}, " +
            "with outcomes in ${interestCourse.outcomes.joinToString(", ")}. Please call ${profile.mobile} for counselling and seat confirmation."
    }

    private fun filteredCourses(): List<Course> {
        val query = searchQuery.trim().lowercase()
        return courses.filter { course ->
            val matchesTrade = selectedTrade == "all" || course.trade == selectedTrade
            val matchesDuration = selectedDuration == "all" || course.duration == selectedDuration
            val matchesGuarantee = !onlyGuarantee || course.guarantee
            val haystack = "${course.title} ${course.center} ${course.town} ${course.trade}".lowercase()
            matchesTrade && matchesDuration && matchesGuarantee && haystack.contains(query)
        }
    }

    private fun upcomingCourse(): Course {
        return courses.firstOrNull { selectedTrade == "all" || it.trade == selectedTrade } ?: courses.first()
    }

    private fun tradeLabel(id: String): String {
        return trades.firstOrNull { it.id == id }?.label ?: "Skill"
    }

    private fun createPage(): LinearLayout {
        contentHost.removeAllViews()
        val scroll = ScrollView(this).apply {
            isFillViewport = false
            clipToPadding = false
        }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(4), 0, dp(18))
        }
        scroll.addView(page, lpMatchWrap())
        contentHost.addView(scroll, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        return page
    }

    private fun addTitle(parent: LinearLayout, eyebrow: String, title: String, stat: String) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val titleBlock = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        titleBlock.addView(label(eyebrow.uppercase(), 11f, MUTED, true), lpMatchWrap())
        titleBlock.addView(label(title, 24f, TEXT, true), lpMatchWrap().withTop(dp(4)))
        row.addView(titleBlock, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))

        val statView = label(stat, 13f, TEAL, true).apply {
            gravity = Gravity.CENTER
            setPadding(dp(10), 0, dp(10), 0)
            background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
        }
        row.addView(statView, LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(48)))
        parent.addView(row, lpMatchWrap())
    }

    private fun inputField(title: String, value: String, onChange: (String) -> Unit): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        box.addView(label(title.uppercase(), 11f, MUTED, true), lpMatchWrap())
        val edit = EditText(this).apply {
            setText(value)
            textSize = 14f
            setSingleLine(true)
            setTextColor(TEXT)
            background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
            setPadding(dp(12), 0, dp(12), 0)
        }
        edit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                onChange(s?.toString().orEmpty())
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
        box.addView(edit, lpMatch(dp(46)).withTop(dp(5)))
        return box
    }

    private fun infoRow(title: String, value: String): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(10), dp(9), dp(10), dp(9))
            background = rounded(Color.rgb(248, 250, 252), radius = 8, strokeColor = Color.rgb(229, 237, 237))
        }
        row.addView(label(title.uppercase(), 10f, MUTED, true), lpMatchWrap())
        row.addView(label(value, 14f, TEXT, true), lpMatchWrap().withTop(dp(4)))
        return row
    }

    private fun pill(text: String, color: Int): View {
        return label(text, 11f, color, true).apply {
            setPadding(dp(9), dp(5), dp(9), dp(5))
            background = rounded(lighten(color), radius = 30)
        }
    }

    private fun metaText(text: String): TextView {
        return label(text, 12f, BODY, true).apply {
            setPadding(dp(9), dp(6), dp(9), dp(6))
            background = rounded(Color.rgb(241, 245, 249), radius = 30)
        }
    }

    private fun label(text: String, sizeSp: Float, color: Int, bold: Boolean): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = sizeSp
            setTextColor(color)
            includeFontPadding = true
            setLineSpacing(0f, 1.12f)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }
    }

    private fun smallButton(text: String): Button {
        return Button(this).apply {
            this.text = text
            textSize = 12f
            isAllCaps = false
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(TEAL)
            background = rounded(Color.WHITE, radius = 8, strokeColor = LINE)
            setPadding(dp(10), 0, dp(10), 0)
        }
    }

    private fun filledButton(text: String): Button {
        return Button(this).apply {
            this.text = text
            textSize = 13f
            isAllCaps = false
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            background = rounded(TEAL, radius = 8)
            setPadding(dp(12), 0, dp(12), 0)
        }
    }

    private fun darkButton(text: String): Button {
        return filledButton(text).apply {
            background = rounded(TEXT, radius = 8)
        }
    }

    private fun rounded(
        color: Int,
        radius: Int = 8,
        strokeColor: Int? = null,
        strokeWidth: Int = 1
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            if (strokeColor != null) {
                setStroke(dp(strokeWidth), strokeColor)
            }
        }
    }

    private fun oval(color: Int): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(color)
        }
    }

    private fun maybeAskNotificationPermission() {
        if (!alertsEnabled) return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), NOTIFICATION_PERMISSION)
            return
        }
        showTrainingNotification()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Training alerts",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Upcoming vocational course batch alerts"
            }
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    @Suppress("DEPRECATION")
    private fun showTrainingNotification() {
        val course = upcomingCourse()
        val manager = getSystemService(NotificationManager::class.java)
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, CHANNEL_ID)
        } else {
            Notification.Builder(this)
        }
        builder
            .setSmallIcon(R.drawable.ic_stat_skill)
            .setContentTitle("Next Namma-Skill batch")
            .setContentText("${course.title} starts on ${course.starts}.")
            .setAutoCancel(true)

        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            builder.setPriority(Notification.PRIORITY_DEFAULT)
        }
        manager.notify(1001, builder.build())
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).roundToInt()
    }

    private fun lighten(color: Int): Int {
        val red = (Color.red(color) * 0.12f + 255 * 0.88f).roundToInt()
        val green = (Color.green(color) * 0.12f + 255 * 0.88f).roundToInt()
        val blue = (Color.blue(color) * 0.12f + 255 * 0.88f).roundToInt()
        return Color.rgb(red, green, blue)
    }

    private fun lpMatchWrap(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
    }

    private fun lpMatch(height: Int): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, height)
    }

    private fun lpWrapWrap(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT)
    }

    private fun LinearLayout.LayoutParams.withTop(value: Int): LinearLayout.LayoutParams {
        topMargin = value
        return this
    }

    private fun LinearLayout.LayoutParams.withBottom(value: Int): LinearLayout.LayoutParams {
        bottomMargin = value
        return this
    }

    private fun LinearLayout.LayoutParams.withRight(value: Int): LinearLayout.LayoutParams {
        rightMargin = value
        return this
    }

    private fun TextView.withTopPadding(value: Int): TextView {
        setPadding(paddingLeft, value, paddingRight, paddingBottom)
        return this
    }

    private class RainbowLogoView(context: Context) : View(context) {
        private val redPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(127, 29, 29)
            style = Paint.Style.STROKE
            strokeWidth = 5f * resources.displayMetrics.density
            strokeCap = Paint.Cap.ROUND
        }
        private val bluePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(49, 46, 129)
            style = Paint.Style.STROKE
            strokeWidth = 4f * resources.displayMetrics.density
            strokeCap = Paint.Cap.ROUND
        }
        private val goldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(245, 158, 11)
            style = Paint.Style.STROKE
            strokeWidth = 4f * resources.displayMetrics.density
            strokeCap = Paint.Cap.ROUND
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val w = width.toFloat()
            val h = height.toFloat()
            canvas.drawArc(4f, 5f, w - 4f, h * 1.42f, 200f, 140f, false, redPaint)
            canvas.drawArc(10f, 12f, w - 10f, h * 1.22f, 205f, 130f, false, bluePaint)
            canvas.drawArc(17f, 20f, w - 17f, h * 1.03f, 208f, 124f, false, goldPaint)
        }
    }

    private class DistrictMapView(context: Context) : View(context) {
        private val gridPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(45, 21, 128, 61)
            strokeWidth = 1f * resources.displayMetrics.density
        }
        private val roadPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(95, 120, 113, 108)
            strokeWidth = 7f * resources.displayMetrics.density
            strokeCap = Paint.Cap.ROUND
        }
        private val riverPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(85, 37, 99, 235)
            strokeWidth = 13f * resources.displayMetrics.density
            strokeCap = Paint.Cap.ROUND
        }
        private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(120, 15, 23, 42)
            textSize = 14f * resources.displayMetrics.scaledDensity
            typeface = Typeface.DEFAULT_BOLD
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val step = 44f * resources.displayMetrics.density
            var x = 0f
            while (x < width) {
                canvas.drawLine(x, 0f, x, height.toFloat(), gridPaint)
                x += step
            }
            var y = 0f
            while (y < height) {
                canvas.drawLine(0f, y, width.toFloat(), y, gridPaint)
                y += step
            }

            val river = Path().apply {
                moveTo(-20f, height * 0.58f)
                cubicTo(width * 0.24f, height * 0.42f, width * 0.58f, height * 0.73f, width + 20f, height * 0.5f)
            }
            canvas.drawPath(river, riverPaint)
            canvas.drawLine(width * 0.07f, height * 0.32f, width * 0.91f, height * 0.62f, roadPaint)
            canvas.drawLine(width * 0.2f, height * 0.78f, width * 0.9f, height * 0.28f, roadPaint)
            canvas.drawText("Mandya District", 18f, height - 20f, textPaint)
        }
    }

    private class StoryVisualView(context: Context, private val accent: Int, private val variant: Int) : View(context) {
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            paint.style = Paint.Style.FILL
            paint.color = lightenStatic(accent)
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)

            paint.color = Color.WHITE
            canvas.drawCircle(width * 0.5f, height * 0.34f, width * 0.18f, paint)
            paint.color = accent
            canvas.drawRoundRect(
                width * 0.26f,
                height * 0.56f,
                width * 0.74f,
                height * 0.9f,
                16f,
                16f,
                paint
            )

            paint.color = Color.argb(190, 255, 255, 255)
            val toolY = if (variant == 1) height * 0.18f else height * 0.78f
            canvas.drawRoundRect(width * 0.12f, toolY, width * 0.88f, toolY + 10f, 8f, 8f, paint)
        }

        private fun lightenStatic(color: Int): Int {
            val red = (Color.red(color) * 0.14f + 255 * 0.86f).roundToInt()
            val green = (Color.green(color) * 0.14f + 255 * 0.86f).roundToInt()
            val blue = (Color.blue(color) * 0.14f + 255 * 0.86f).roundToInt()
            return Color.rgb(red, green, blue)
        }
    }

    private companion object {
        const val CHANNEL_ID = "training_alerts"
        const val NOTIFICATION_PERMISSION = 40

        val SURFACE: Int = Color.rgb(248, 250, 252)
        val TEXT: Int = Color.rgb(23, 32, 51)
        val BODY: Int = Color.rgb(71, 85, 105)
        val MUTED: Int = Color.rgb(100, 116, 139)
        val LINE: Int = Color.rgb(216, 226, 226)
        val TEAL: Int = Color.rgb(15, 118, 110)
        val MINT: Int = Color.rgb(236, 253, 245)
        val WINE: Int = Color.rgb(127, 29, 29)
        val INDIGO: Int = Color.rgb(49, 46, 129)
        val GOLD: Int = Color.rgb(245, 158, 11)
        val BROWN: Int = Color.rgb(113, 63, 18)
        val PALE_YELLOW: Int = Color.rgb(255, 251, 235)
        val YELLOW_LINE: Int = Color.rgb(253, 230, 138)
    }
}
