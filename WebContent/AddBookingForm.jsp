<%@ page import="java.util.*, model.*" %>
<%@ page session="true" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String username = (String) session.getAttribute("username");
    String name = (String) session.getAttribute("name");

    UserDao dao = new UserDao();
    List<AddServices> services = dao.getAllServices();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Book Appointment</title>
    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/flatpickr/dist/flatpickr.min.css">
    <script src="https://cdn.jsdelivr.net/npm/flatpickr"></script>
    <style>
        body {
            background-color: #f7f7f7;
        }
        .step-card {
            max-width: 900px;
            margin: 20px auto;
            padding: 30px;
            background: white;
            border-radius: 15px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        .service-card {
            border: 1px solid #ccc;
            border-radius: 15px;
            margin: 10px;
            padding: 15px;
            text-align: center;
            transition: transform 0.3s;
            cursor: pointer;
        }
        .service-card:hover {
            transform: scale(1.03);
            box-shadow: 0 0 8px rgba(0,0,0,0.2);
        }
        .service-selected {
            border: 2px solid #007bff;
            background-color: #e6f0ff;
        }
        .calendar-cell {
            padding: 10px;
            border: 1px solid #ddd;
            margin: 5px;
            cursor: pointer;
            border-radius: 8px;
        }
        .calendar-cell:hover {
            background-color: #f0f8ff;
        }
        .calendar-cell.selected {
            background-color: #007bff;
            color: white;
        }
        
    </style>
    <script>
    const contextPath = '<%= request.getContextPath() %>';
</script>
    
</head>
<body>

<div class="container" id="booking-container">

    <!-- Step 1: Select Services -->
    <div id="step1" class="step-card">
        <h4 class="text-center">Step 1: Select Services</h4>
        <div class="row justify-content-center">
            <% for (AddServices service : services) { %>
                <div class="col-md-4">
                    <div class="service-card" data-id="<%= service.getSid() %>">
                        <img src="<%= service.getImagePath() %>" class="img-fluid mb-2" style="max-height: 120px;">
                        <h5 style="color: #000000;"><%= service.getServiceName() %></h5>
                        <p>₹ <%= service.getServicePrice() %></p>
                    </div>
                </div>
            <% } %>
        </div>
        <div class="text-center mt-4">
            <button class="btn btn-primary" onclick="nextStep(2)">Next</button>
        </div>
    </div>
    
    <%
    List<String> recommendedServices = (List<String>) request.getAttribute("recommendedServices");
    List<String> recommendedStaff = (List<String>) request.getAttribute("recommendedStaff");

    if (recommendedServices != null && !recommendedServices.isEmpty()) {
%>
    <div class="step-card">
        <h4 class="text-center">Top-Rated Services You Might Like:</h4>
        <ul class="text-center list-unstyled">
        <% for (String service : recommendedServices) { %>
            <li><%= service %></li>
        <% } %>
        </ul>
    </div>
<% } %>

<% if (recommendedStaff != null && !recommendedStaff.isEmpty()) { %>
    <div class="step-card">
        <h4 class="text-center">Top-Rated Staff Members:</h4>
        <ul class="text-center list-unstyled">
        <% for (String staff : recommendedStaff) { %>
            <li><%= staff %></li>
        <% } %>
        </ul>
    </div>
<% } %>

    <!-- Step 2: Select Staff -->
    <div id="step2" class="step-card" style="display: none;">
        <h4 class="text-center">Select Staff</h4>
        <div id="staffSelection" class="text-center">Loading staff...</div>
        <div class="text-center mt-4">
            <button class="btn btn-secondary" onclick="prevStep(1)">Back</button>
            <button class="btn btn-primary" onclick="nextStep(3)">Next</button>
        </div>
    </div>

    <!-- Step 3: Select Date -->
    <div id="step3" class="step-card" style="display: none;">
        <h4 class="text-center">Step 3: Select Appointment Date</h4>
        <input type="text" id="appointmentDate" class="form-control text-center" placeholder="Select a date">
        <div class="text-center mt-4">
            <button class="btn btn-secondary" onclick="prevStep(2)">Back</button>
            <button class="btn btn-primary" onclick="nextStep(4)">Next</button>
        </div>
    </div>

    <!-- Step 4: Select Time Slot -->
    <div id="step4" class="step-card" style="display: none;">
        <h4 class="text-center">Step 4: Select Time Slot</h4>
        <div id="calendarSlots" class="d-flex flex-wrap justify-content-center">
            <!-- Time slot buttons will appear here -->
        </div>
        <div class="text-center mt-4">
            <button class="btn btn-secondary" onclick="prevStep(3)">Back</button>
            <button class="btn btn-success" id="nextToReview" onclick="reviewDetails()" >Next</button>

        </div>
    </div>

    <!-- Step 5: Review & Book -->
    <div id="step5" class="step-card" style="display: none;">
    <h4 class="text-center">Step 5: Review & Book</h4>
    <div id="summary" class="text-center mb-3"></div>
    

    <form action="BookAppointmentServlet" method="post" id="bookingForm">
        <!-- User info: pass username and userId from session -->
        <input type="hidden" name="name" value="<%= session.getAttribute("name") %>">
		<input type="hidden" name="userId" value="<%= session.getAttribute("userId") %>">
		<input type="hidden" name="username" value="<%= session.getAttribute("username") %>">	

        <!-- Services selected (comma-separated service IDs) -->
        <input type="hidden" name="services" id="selectedServices">
        <!-- Staff selected (comma-separated staff IDs) -->
        <input type="hidden" name="serviceNames" id="selectedServiceNames">
        <input type="hidden" name="staff" id="selectedStaff">
         
		<input type="hidden" name="staffNames" id="selectedStaffNames"> 
		
		<input type="hidden" name="price" id="totalPrice">
        <!-- Date selected -->
        <input type="hidden" name="date" id="selectedDate">
        <!-- Time selected -->
        <input type="hidden" name="time" id="selectedTime">

        <div class="d-flex justify-content-center">
        <button type="button" class="btn btn-secondary me-2" onclick="prevStep(4)">Back</button>
    <button type="submit" class="btn btn-success">Book Appointment</button>
  </div>
    </form>
</div>


</div>

<script>
let services = [];
let staff = new Set();
let date = '';
let time = '';
let serviceDetails = {};
let staffDetails = {};

document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.service-card').forEach(card => {
        card.addEventListener('click', () => {
            const sid = card.getAttribute('data-id').toString();
            const name = card.querySelector('h5').textContent.trim();
            const price = card.querySelector('p').textContent.replace(/[^\d]/g, "");

            if (services.includes(sid)) {
                services = services.filter(id => id !== sid);
                card.classList.remove('service-selected');
                delete serviceDetails[sid];
            } else {
                services.push(sid);
                card.classList.add('service-selected');
                serviceDetails[sid] = { name, price };
            }

            window.selectedServices = [...services];
            window.selectedServiceNames = Object.values(serviceDetails).map(s => s.name);
            window.selectedServicePrices = Object.values(serviceDetails).map(s => s.price);
        });
    });
});

function prevStep(step) {
    document.querySelectorAll('.step-card').forEach(card => card.style.display = 'none');
    document.getElementById('step' + step).style.display = 'block';
}

function nextStep(step) {
    document.querySelectorAll('.step-card').forEach(card => card.style.display = 'none');
    document.getElementById('step' + step).style.display = 'block';

    if (step === 2) loadStaff();

    if (step === 4) {
        setTimeout(() => {
            const selectedServiceIds = [...services];
            const selectedStaffIds = [];

            selectedServiceIds.forEach(serviceId => {
                const dropdown = document.querySelector('select[data-service-id="' + String(serviceId) + '"]');
                if (!dropdown || !dropdown.value || isNaN(dropdown.value)) return;
                selectedStaffIds.push(parseInt(dropdown.value));
            });

            const selectedDate = document.getElementById("appointmentDate").value;
            staff = new Set(selectedStaffIds);
            date = selectedDate;
            window.selectedStaff = new Set(selectedStaffIds);
            window.selectedDate = selectedDate;

            document.getElementById("selectedServices").value = selectedServiceIds.join(",");
            document.getElementById("selectedStaff").value = selectedStaffIds.join(",");
            document.getElementById("selectedDate").value = selectedDate;

            loadCalendar(selectedDate, selectedServiceIds, selectedStaffIds);
        }, 100);
    }
}

function loadStaff() {
    if (services.length === 0) {
        document.getElementById("staffSelection").innerHTML = "<p>Please select at least one service.</p>";
        return;
    }

    fetch(contextPath + "/GetStaffByService", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: "services=" + encodeURIComponent(services.join(","))
    })
    .then(res => res.json())
    .then(serviceStaffMap => {
        const container = document.getElementById("staffSelection");
        container.innerHTML = '';

        Object.keys(serviceStaffMap).forEach(serviceId => {
            const staffList = serviceStaffMap[serviceId];

            const label = document.createElement('label');
            label.textContent = `Select staff for service ID ${serviceId}:`;
            label.style.display = 'block';
            label.style.marginTop = '10px';

            const select = document.createElement('select');
            select.setAttribute('data-service-id', serviceId);
            select.className = 'form-select mb-3';

            const placeholderOption = document.createElement('option');
            placeholderOption.value = "";
            placeholderOption.textContent = "-- Select Staff --";
            placeholderOption.disabled = true;
            placeholderOption.selected = true;
            select.appendChild(placeholderOption);

            staffList.forEach(staff => {
                const option = document.createElement('option');
                option.value = staff.staff_id;
                option.textContent = staff.sname;
                select.appendChild(option);
            });

            container.appendChild(label);
            container.appendChild(select);

            select.addEventListener('change', () => {
                const selects = document.querySelectorAll('#staffSelection select');
                const selectedStaffIds = [];
                const selectedStaffNames = [];

                selects.forEach(s => {
                    if (s.value) {
                        selectedStaffIds.push(parseInt(s.value));
                        selectedStaffNames.push(s.options[s.selectedIndex].textContent);
                    }
                });

                window.selectedStaff = new Set(selectedStaffIds);
                window.selectedStaffNames = selectedStaffNames;
            });
        });
    })
    .catch(err => {
        console.error("Error loading staff:", err);
        document.getElementById("staffSelection").innerHTML = "<p>Error loading staff. Please try again later.</p>";
    });
}

flatpickr("#appointmentDate", {
    minDate: "today",
    onChange: (dates, dateStr) => {
        date = dateStr;
        window.selectedDate = dateStr;
    }
});

function loadCalendar(selectedDate, selectedServiceIds, selectedStaffIds) {
    const container = document.getElementById("calendarSlots");
    container.innerHTML = '';
    document.getElementById("nextToReview").disabled = true;

    const requestData = {
        date: selectedDate,
        services: selectedServiceIds,
        staff: selectedStaffIds
    };

    fetch("AvailableSlotsServlet", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(requestData)
    })
    .then(res => res.json())
    .then(data => {
        container.innerHTML = '';

        if (!data.timeSlots || data.timeSlots.length === 0) {
            container.innerHTML = "<p>No available time slots for selected date and services.</p>";
            return;
        }

        data.timeSlots.forEach(time => {
            const btn = document.createElement("button");
            btn.type = "button";
            btn.className = "btn btn-outline-primary m-2";
            btn.textContent = time;
            btn.onclick = () => {
                const selected = container.querySelector(".btn-primary");
                if (selected) selected.classList.remove("btn-primary");
                btn.classList.add("btn-primary");
                window.selectedTimeSlot = time;
                document.getElementById("nextToReview").disabled = false;
            };
            container.appendChild(btn);
        });
    })
    .catch(err => {
        console.error("Error loading time slots:", err);
        container.innerHTML = "<p>Error loading available time slots.</p>";
    });
}

function reviewDetails() {
    const selectedServiceIds = window.selectedServices || [];
    const serviceSummary = selectedServiceIds.map(sid => {
        sid = sid.toString(); // 👈 force match
        return serviceDetails[sid]?.name || "";
    }).filter(Boolean);

    const servicePrices = selectedServiceIds.map(sid => {
        sid = sid.toString(); // 👈 force match
        return parseFloat(serviceDetails[sid]?.price || "0");
    });


    const selectedStaffIds = [];
    const staffSummary = [];

    const selects = document.querySelectorAll('#staffSelection select');
    selects.forEach(s => {
        if (s.value) {
            selectedStaffIds.push(parseInt(s.value));
            const selectedOption = s.options[s.selectedIndex];
            staffSummary.push(selectedOption.textContent);
        }
    });

    const selectedDate = window.selectedDate || document.getElementById("appointmentDate").value;
    const selectedTime = window.selectedTimeSlot || "";

    const totalPrice = servicePrices.reduce((sum, p) => sum + p, 0);

    if (selectedServiceIds.length === 0 || selectedStaffIds.length === 0 || !selectedDate || !selectedTime) {
        alert("⚠️ Please make sure you've selected services, staff, date, and time.");
        return;
    }

    // Set hidden input values
    document.getElementById("selectedServices").value = selectedServiceIds.join(",");
    document.getElementById("selectedServiceNames").value = serviceSummary.join(",");
    document.getElementById("selectedStaff").value = selectedStaffIds.join(",");
    document.getElementById("selectedStaffNames").value = staffSummary.join(",");
    document.getElementById("selectedDate").value = selectedDate;
    document.getElementById("selectedTime").value = selectedTime;
    document.getElementById("totalPrice").value = servicePrices.join(",");

    // 🧠 Wait for the page to show step 5, THEN inject summary
    nextStep(5);  // switch screen first

 // delay DOM injection to ensure transition completes
 setTimeout(() => {
     console.log("🔎 [Step 5] Trying to load review summary...");

     const summaryDiv = document.getElementById("summary");

     if (!summaryDiv) {
         console.log("❌ Summary div not found!");
         return;
     }

     console.log("✅ Found summary div");

     // Logging the values to be displayed
     console.log("📦 serviceSummary:", serviceSummary);
     console.log("👨‍🔧 staffSummary:", staffSummary);
     console.log("📅 selectedDate:", selectedDate);
     console.log("⏰ selectedTime:", selectedTime);
     console.log("💰 totalPrice:", totalPrice);

     // Construct the content
     const summaryContent =
    '<div class="text-center">' +
    '<p><strong>Services:</strong> ' + serviceSummary.join(", ") + '</p>' +
    '<p><strong>Staff:</strong> ' + staffSummary.join(", ") + '</p>' +
    '<p><strong>Date:</strong> ' + selectedDate + '</p>' +
    '<p><strong>Time:</strong> ' + selectedTime + '</p>' +
    '<p><strong>Total Price:</strong> ₹' + totalPrice + '</p>' +
    '</div>';


     summaryDiv.innerHTML = summaryContent;

     console.log("✅ Final summary content (from DOM):", summaryDiv.innerHTML);
 }, 200);

}

</script>
</body>
</html>
