package com.example.nammaskillllll.ui

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.nammaskillllll.data.SampleData
import com.example.nammaskillllll.models.*

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = null,
            modifier = Modifier.size(100.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Welcome to Namma-Skill", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Empowering rural youth through skills", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))
        PasswordField(password) { password = it }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = onLoginSuccess,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Login")
        }
        
        TextButton(onClick = { /* Handle Registration */ }) {
            Text("New user? Register here")
        }
    }
}

@Composable
fun PasswordField(password: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = password,
        onValueChange = onValueChange,
        label = { Text("Password") },
        visualTransformation = PasswordVisualTransformation(),
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: CourseViewModel,
    onViewCourse: (String) -> Unit,
    onInterested: (CourseBatch) -> Unit
) {
    val courses by viewModel.filteredCourses.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedTrade by viewModel.selectedTrade.collectAsState()
    val selectedDuration by viewModel.selectedDuration.collectAsState()

    val trades = listOf("All", "Electrician", "Sewing", "Coding", "Mobile Repair", "Welding", "Beauty")
    val durations = listOf("All", "Short Term", "Long Term")

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(16.dp)
        ) {
            Text(
                "Namma-Skill",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Find job-ready training near you",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                placeholder = { Text("Search courses or trades") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                Text(
                    "Categories",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(trades) { trade ->
                        FilterChip(
                            selected = selectedTrade == trade,
                            onClick = { viewModel.onTradeSelected(trade) },
                            label = { Text(trade) }
                        )
                    }
                }
            }

            item {
                Text(
                    "Duration",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    durations.forEachIndexed { index, duration ->
                        SegmentedButton(
                            selected = selectedDuration == duration,
                            onClick = { viewModel.onDurationSelected(duration) },
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = durations.size)
                        ) {
                            Text(duration)
                        }
                    }
                }
            }

            item {
                Text(
                    "Upcoming Batches",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Bold
                )
            }

            items(courses) { course ->
                CourseCard(
                    course = course,
                    onView = { onViewCourse(course.id) },
                    onInterested = { onInterested(course) }
                )
            }
        }
    }
}

@Composable
fun CourseCard(
    course: CourseBatch,
    onView: () -> Unit,
    onInterested: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    course.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                JobStatusBadge(course.jobStatus)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(course.trade, color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.bodyMedium)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            
            InfoRow(Icons.Default.Home, "${course.center.name}, ${course.center.district}")
            InfoRow(Icons.Default.DateRange, "Starts: ${course.startDate}")
            InfoRow(Icons.Default.Info, "Duration: ${if(course.durationType == DurationType.SHORT_TERM) "Short Term" else "Long Term"}")
            InfoRow(Icons.Default.CheckCircle, "Eligibility: ${course.eligibility}")

            Spacer(modifier = Modifier.height(16.dp))
            
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onView,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("View")
                }
                OutlinedButton(
                    onClick = onInterested,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Interested")
                }
            }
        }
    }
}

@Composable
fun InfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun JobStatusBadge(status: JobStatus) {
    val (color, text) = when (status) {
        JobStatus.PLACEMENT_LINKED -> Color(0xFF4CAF50) to "Placement Linked"
        JobStatus.JOB_ASSISTANCE -> Color(0xFF2196F3) to "Job Assistance"
        JobStatus.SELF_EMPLOYMENT -> Color(0xFFFF9800) to "Self Employment"
    }
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(4.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, color)
    ) {
        Text(
            text = text,
            color = color,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            fontWeight = FontWeight.Bold
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(
    courseId: String,
    viewModel: CourseViewModel,
    onBack: () -> Unit,
    onApply: (String) -> Unit,
    onInterested: (CourseBatch) -> Unit
) {
    val course = viewModel.getCourseById(courseId) ?: return

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Course Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                Text(course.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                JobStatusBadge(course.jobStatus)
                Spacer(modifier = Modifier.height(16.dp))
                
                DetailItem("Training Center", course.center.name)
                DetailItem("District", course.center.district)
                DetailItem("Start Date", course.startDate)
                DetailItem("Duration", if(course.durationType == DurationType.SHORT_TERM) "Short Term" else "Long Term")
                DetailItem("Eligibility", course.eligibility)
                DetailItem("Seats Available", course.seatsAvailable.toString())
                
                Spacer(modifier = Modifier.height(16.dp))
                Text("About Course", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(course.description, style = MaterialTheme.typography.bodyMedium)
                
                Spacer(modifier = Modifier.height(16.dp))
                Text("What you will learn", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                course.skillsLearned.forEach { skill ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Green)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(skill)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Center Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(course.center.address)
                        Text("Phone: ${course.center.phone}")
                        Text("Distance: ${course.center.distanceKm} km away")
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(onClick = { /* Open Map */ }, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Default.LocationOn, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Open Map")
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = { onApply(course.id) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Apply Now")
                    }
                    OutlinedButton(
                        onClick = { onInterested(course) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("I am interested")
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text("$label: ", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApplyScreen(
    courseId: String,
    viewModel: CourseViewModel,
    onBack: () -> Unit,
    onSummaryGenerated: (CandidateProfile, String) -> Unit
) {
    val course = viewModel.getCourseById(courseId) ?: return
    
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var education by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf<String?>(null) }
    var ageError by remember { mutableStateOf<String?>(null) }
    var mobileError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Candidate Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Applying for: ${course.title}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it; nameError = null },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                isError = nameError != null,
                supportingText = { if (nameError != null) Text(nameError!!) }
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = age,
                onValueChange = { age = it; ageError = null },
                label = { Text("Age") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = ageError != null,
                supportingText = { if (ageError != null) Text(ageError!!) }
            )

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = mobile,
                onValueChange = { mobile = it; mobileError = null },
                label = { Text("Mobile Number") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                isError = mobileError != null,
                supportingText = { if (mobileError != null) Text(mobileError!!) }
            )

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = village,
                onValueChange = { village = it },
                label = { Text("Village / Town") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = education,
                onValueChange = { education = it },
                label = { Text("Education") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = experience,
                onValueChange = { experience = it },
                label = { Text("Previous Experience (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    var isValid = true
                    if (name.isBlank()) { nameError = "Name cannot be empty"; isValid = false }
                    val ageInt = age.toIntOrNull()
                    if (ageInt == null || ageInt < 16 || ageInt > 60) { ageError = "Age must be between 16 and 60"; isValid = false }
                    if (mobile.length != 10) { mobileError = "Mobile number must be 10 digits"; isValid = false }
                    
                    if (isValid) {
                        onSummaryGenerated(
                            CandidateProfile(name, age, mobile, village, education, course.trade, experience),
                            courseId
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate Candidate Summary")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryScreen(
    profile: CandidateProfile,
    courseId: String,
    viewModel: CourseViewModel,
    onHome: () -> Unit
) {
    val course = viewModel.getCourseById(courseId) ?: return
    val context = LocalContext.current

    val summaryText = """
        CANDIDATE SUMMARY
        Name: ${profile.fullName}
        Age: ${profile.age}
        Mobile: ${profile.mobile}
        Village: ${profile.village}
        Education: ${profile.education}
        Trade: ${profile.preferredTrade}
        Course: ${course.title}
        Center: ${course.center.name}
        Batch Starts: ${course.startDate}
    """.trimIndent()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Candidate Summary") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Candidate Summary", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    SummaryRow("Name", profile.fullName)
                    SummaryRow("Age", profile.age)
                    SummaryRow("Mobile", profile.mobile)
                    SummaryRow("Village", profile.village)
                    SummaryRow("Education", profile.education)
                    SummaryRow("Course", course.title)
                    SummaryRow("Center", course.center.name)
                    SummaryRow("Start Date", course.startDate)
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Interest Note: Candidate is highly interested in this vocational training batch.", 
                        style = MaterialTheme.typography.bodySmall, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = {
                    val sendIntent: Intent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, summaryText)
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, null)
                    context.startActivity(shareIntent)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Share, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Share Summary")
            }
            
            OutlinedButton(
                onClick = onHome,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back to Home")
            }
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text("$label: ", fontWeight = FontWeight.Bold, modifier = Modifier.width(100.dp))
        Text(value)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CentersScreen() {
    val centers = SampleData.centers
    
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Skill Centers") }) }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            item {
                // Simulated Map UI
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(48.dp), tint = Color.Red)
                        Text("Simulated Map View", color = Color.DarkGray)
                    }
                }
            }
            
            items(centers) { center ->
                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(center.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(center.address)
                        Text("${center.distanceKm} km away", color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { /* Call Center */ }) {
                            Icon(Icons.Default.Call, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Call Center")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoriesScreen() {
    val stories = SampleData.successStories
    
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Success Stories") }) }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(stories) { story ->
                ElevatedCard(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                                .background(Color(story.colorHex)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Face, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color.White)
                        }
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(story.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(story.course, color = MaterialTheme.colorScheme.secondary)
                            AssistChip(
                                onClick = { },
                                label = { Text(story.outcome) },
                                leadingIcon = { Icon(Icons.Default.Star, null, modifier = Modifier.size(16.dp)) }
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("\"${story.quote}\"", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(120.dp), tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text("User Profile", style = MaterialTheme.typography.headlineMedium)
        Text("Registered as: Candidate", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
            Text("Logout")
        }
    }
}
