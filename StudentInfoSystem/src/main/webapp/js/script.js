// Switch tabs
function switchTab(tabName) {
    // Hide all tabs
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });
    
    // Remove active class from all buttons
    document.querySelectorAll('.tab-button').forEach(btn => {
        btn.classList.remove('active');
    });
    
    // Show selected tab
    document.getElementById(tabName + '-tab').classList.add('active');
    
    // Add active class to clicked button
    event.target.classList.add('active');
}

// Update subject name when student is selected
document.addEventListener('DOMContentLoaded', function() {
    const studentSelect = document.getElementById('scoreStudentId');
    const subjectInput = document.getElementById('displaySubject');
    
    if (studentSelect && subjectInput) {
        // Create a map of student data
        const studentData = {};
        
        // Populate student data from options
        Array.from(studentSelect.options).forEach(option => {
            if (option.value) {
                // Extract student info from option text (format: "ID - Name")
                const studentId = option.value;
                studentData[studentId] = option.text;
            }
        });
        
        studentSelect.addEventListener('change', function() {
            const studentId = this.value;
            if (studentId && studentData[studentId]) {
                // You can enhance this to show subject name
                // For now, just show selected student
                subjectInput.value = 'Subject for ' + studentData[studentId];
            } else {
                subjectInput.value = '';
            }
        });
    }
    
    // Auto-hide message after 5 seconds
    const message = document.querySelector('.message');
    if (message) {
        setTimeout(function() {
            message.style.display = 'none';
        }, 5000);
    }
});
