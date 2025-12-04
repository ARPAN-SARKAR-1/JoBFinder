// Mock data for demo purposes since backend might not be running populated
const mockJobs = [
    { id: 1, title: "Software Engineer", employer: "Tech Corp", description: "Looking for Java dev", skills: "Java, Spring" },
    { id: 2, title: "Frontend Developer", employer: "Creative Agency", description: "React expert needed", skills: "React, CSS" },
    { id: 3, title: "Data Analyst", employer: "DataInc", description: "SQL and Python", skills: "Python, SQL" }
];

let currentIndex = 0;
const cardTitle = document.getElementById('card-title');
const cardSubtitle = document.getElementById('card-subtitle');
const cardDesc = document.getElementById('card-desc');
const cardSkills = document.getElementById('card-skills');
const currentCard = document.getElementById('current-card');

function loadCard() {
    // In real app, fetch from /api/jobs
    if (currentIndex < mockJobs.length) {
        const job = mockJobs[currentIndex];
        cardTitle.innerText = job.title;
        cardSubtitle.innerText = job.employer;
        cardDesc.innerText = job.description;
        cardSkills.innerText = "Skills: " + job.skills;
        currentCard.style.transform = 'translateX(0) rotate(0)';
        currentCard.style.opacity = '1';
    } else {
        cardTitle.innerText = "No more jobs!";
        cardSubtitle.innerText = "";
        cardDesc.innerText = "Check back later.";
        cardSkills.innerText = "";
        document.querySelector('.buttons').style.display = 'none';
    }
}

document.getElementById('left-btn').onclick = () => swipe('LEFT');
document.getElementById('right-btn').onclick = () => swipe('RIGHT');

function swipe(direction) {
    const card = document.getElementById('current-card');

    // Visual animation
    const translateX = direction === 'LEFT' ? -200 : 200;
    const rotate = direction === 'LEFT' ? -20 : 20;
    card.style.transform = `translateX(${translateX}px) rotate(${rotate}deg)`;
    card.style.opacity = '0';

    // Send to backend
    // fetch("/api/swipe", {
    //     method: "POST",
    //     headers: {"Content-Type": "application/json"},
    //     body: JSON.stringify({
    //         userId: 1, // logged in user ID
    //         targetId: mockJobs[currentIndex].id,
    //         direction: direction,
    //         role: "employee",
    //         targetType: "job"
    //     })
    // });

    console.log(`Swiped ${direction} on job ${mockJobs[currentIndex].id}`);

    setTimeout(() => {
        currentIndex++;
        loadCard();
    }, 300);
}

function logout() {
    window.location.href = 'login.html';
}

// Initial load
loadCard();
