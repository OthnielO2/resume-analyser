# 📄 Resume Analyser  

AI-powered tool that helps job seekers **analyze their resumes against job descriptions**.  
Upload your resume and a job description → get a **match score** + list of **missing keywords**.  

---

## 🚀 Features  
- 🔐 **Authentication (JWT)** – Register & login system with secure password hashing.  
- 📂 **Resume Upload** – Upload `.pdf` or `.docx` resumes.  
- 📝 **Job Description Input** – Paste or type job descriptions.  
- 🤖 **Keyword Matching** – Compares resume content with job description.  
- 📊 **Results Panel** – Match percentage + missing skills displayed.  
- 🎨 **Responsive UI** – Built with React + TailwindCSS.  

---

## 🏗️ Tech Stack  

### Backend  
- Java 17 + Spring Boot  
- PostgreSQL  
- JWT (JSON Web Tokens) for authentication  
- Apache POI + PDFBox for resume parsing  

### Frontend  
- React + Vite  
- TailwindCSS  
- Fetch API for backend integration  

---

## 📂 Project Structure  
resume-analyser/
│── backend/ # Spring Boot + PostgreSQL backend
│── frontend/ # React + Tailwind frontend
│── README.md # Project documentation
│── .gitignore # Global ignore file


---

## ⚙️ Setup Instructions  

### 1️⃣ Backend (Spring Boot)
```bash
cd backend
# Build + run
./mvnw spring-boot:run

Backend will start on 👉 http://localhost:8080

Make sure PostgreSQL is running locally and update DB credentials in:
backend/src/main/resources/application.properties


### 2️⃣ Frontend (React + Vite)
cd frontend
npm install
npm run dev


### End-to-End Test

Register/Login a user.

Upload Resume (.pdf or .docx).

Paste Job Description.

See Match % + Missing Keywords displayed in dashboard.

