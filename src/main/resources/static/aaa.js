const BASE_URL = "http://localhost:8080/students";

let allStudents = [];
let editingStudentId = null;

/* LOAD */
async function loadStudents() {
    const res = await fetch(BASE_URL);
    allStudents = await res.json();
    renderTable(allStudents);
}

/* RENDER TABLE */
function renderTable(students) {
    const table = document.getElementById("studentTable");
    table.innerHTML = "";

    students.forEach(s => {
        table.innerHTML += `
            <tr>
                <td>${s.id}</td>
                <td>
                    <img src="${s.imagePath || 'https://via.placeholder.com/50'}">
                </td>
                <td>${s.name}</td>
                <td>${s.email}</td>
                <td>${s.course}</td>
                <td>
                    <button onclick="editStudent(${s.id})">Edit</button>
                    <button onclick="deleteStudent(${s.id})">Delete</button>
                </td>
            </tr>
        `;
    });
}

/* ADD / UPDATE */
async function submitStudent() {
    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const course = document.getElementById("course").value;
    const image = document.getElementById("image").files[0];

    if (editingStudentId === null) {
        // CREATE
        const form = new FormData();
        form.append(
            "student",
            new Blob([JSON.stringify({ name, email, course })], { type: "application/json" })
        );
        if (image) form.append("image", image);

        await fetch(`${BASE_URL}/create`, {
            method: "POST",
            body: form
        });
    } else {
        // UPDATE (NO IMAGE)
        await fetch(`${BASE_URL}/update/${editingStudentId}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ name, email, course })
        });
    }

    closeModal();
    loadStudents();
}

/* EDIT */
async function editStudent(id) {
    const res = await fetch(`${BASE_URL}/${id}`);
    const s = await res.json();

    name.value = s.name;
    email.value = s.email;
    course.value = s.course;

    editingStudentId = id;
    document.getElementById("modalTitle").innerText = "Update Student";
    openModal();
}

/* DELETE */
async function deleteStudent(id) {
    if (!confirm("Delete this student?")) return;
    await fetch(`${BASE_URL}/${id}`, { method: "DELETE" });
    loadStudents();
}

/* SEARCH */
function searchStudent(value) {
    renderTable(
        allStudents.filter(s =>
            s.name.toLowerCase().includes(value.toLowerCase().getElementById)
        )
    );
}

/* MODAL */
function openModal() {
    document.getElementById("modal").style.display = "flex";
}

function closeModal() {
    document.getElementById("modal").style.display = "none";
    editingStudentId = null;
    document.getElementById("modalTitle").innerText = "Add Student";
    document.getElementById("name").value = "";
    document.getElementById("email").value = "";
    document.getElementById("course").value = "";
    document.getElementById("image").value = "";
}

/* INIT */
loadStudents();
