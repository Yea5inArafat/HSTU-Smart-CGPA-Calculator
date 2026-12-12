HSTU Smart CGPA Calculator

<p align="center">
  <strong>Your Academic Journey, Calculated.</strong>
</p><p align="center">
  A smart academic performance management and CGPA calculator built for students of Hajee Mohammad Danesh Science & Technology University (HSTU), Bangladesh.
</p><p align="center">
  <a href="https://mycg-hstu.vercel.app/">Live Demo</a> ·
  <a href="https://github.com/Yea5inArafat/HSTU-Smart-CGPA-Calculator">GitHub Repository</a> ·
  <a href="https://yea5inarafat.vercel.app/">Developer Portfolio</a>
</p>---

Overview

HSTU Smart CGPA is an academic performance management application designed to make semester-wise result tracking, SGPA and CGPA calculation, and academic planning easier for HSTU students.

Instead of manually calculating grades and maintaining scattered academic records, students can organize their courses, import supported result files, track academic progress, and explore future CGPA possibilities in one place.

The goal is simple: make academic performance tracking easier, more transparent, and more accessible.

Features

Academic Result Management

- Import academic results from supported MyInfo HTML files.
- Support for MHT/MHTML result files where the backend parser is available.
- Manually add, edit, and manage course information.
- Organize academic records semester-wise.
- Manage multiple student profiles.

SGPA & CGPA Calculator

- Automatic semester-wise SGPA calculation.
- Credit-weighted overall CGPA calculation.
- Course-wise grade and grade-point management.
- Configurable grading scale.
- Repeat-course calculation policy support.
- Excludes unpublished or missing grades from GPA calculations.

Academic Planning

- Target CGPA planner.
- Calculate the required GPA for remaining semesters.
- What-if grade simulation.
- Track completed and registered credits.
- Analyze academic progress.

Reports & Data Management

- Academic performance visualization.
- CSV, PDF, and JSON export support.
- JSON backup and restore.
- Academic record management.

User Experience

- Responsive interface for desktop and mobile.
- Light and dark themes.
- Bengali and English language support.
- Semester-based academic dashboard.
- Modern interface with interactive charts and icons.

---

Live Application

Platform| Link
Main Website| [mycg-hstu.vercel.app] (https://mycg-hstu.vercel.app/)
Alternative Website| [hstu-cgpa-calculator.vercel.app] (https://hstu-cgpa-calculator.vercel.app/)
Source Code| [GitHub Repository] (https://github.com/Yea5inArafat/HSTU-Smart-CGPA-Calculator)

The availability of live deployments may change.

---

Technology Stack

The repository contains frontend tooling and Java/Spring Boot backend configuration.

Category| Technologies
Frontend| React 19, TypeScript
Build Tool| Vite
Styling| Tailwind CSS
Icons| Lucide React
Animation| Motion
Charts| Chart.js
Backend Configuration| Java 21, Spring Boot 3.4.3
Backend Framework| Spring MVC
Database| SQLite
ORM| Spring Data JPA, Hibernate
HTML Parsing| Jsoup
MHT/MHTML Parsing| Apache Mime4j
PDF Generation| OpenPDF
Build Tool| Maven
Additional Runtime| Node.js, Express

---

Getting Started

Follow these instructions to set up the project locally.

Prerequisites

Install the following tools:

- "Git" (https://git-scm.com/)
- "Node.js 22" (https://nodejs.org/)
- "Java JDK 21" (https://adoptium.net/)
- "Apache Maven" (https://maven.apache.org/)

Verify the installations:

git --version
node --version
npm --version
java -version
mvn -version

1. Clone the Repository

git clone https://github.com/Yea5inArafat/HSTU-Smart-CGPA-Calculator.git

2. Navigate to the Project

cd HSTU-Smart-CGPA-Calculator

3. Install Frontend Dependencies

npm install

4. Configure Environment Variables

Check the ".env.example" file in the repository.

Create your local ".env" file if required and configure the necessary environment variables.

Important: Never commit API keys, passwords, tokens, or private environment files to GitHub.

5. Start the Development Server

npm run dev

Open the local URL displayed in your terminal.

6. Build for Production

npm run build

To preview the production build:

npm run preview

7. Java Backend (Where Applicable)

The repository also includes a Maven/Spring Boot configuration.

To run the Java application:

mvn spring-boot:run

To run tests:

mvn clean test

To build the Java application:

mvn clean package

Use the backend setup that corresponds to the active application configuration.

---

Importing Academic Results

Students can import supported academic result files from the HSTU MyInfo portal.

Import Workflow

1. Visit the official [HSTU MyInfo Portal] (https://myinfo.hstu.ac.bd/home/past_examinations).
2. Access your academic examination results.
3. Save the result page in a supported HTML or MHT/MHTML format.
4. Open HSTU Smart CGPA.
5. Select the result import option.
6. Upload the saved file.
7. Review the extracted academic information.
8. Confirm the information before saving.

Manual course entry is also available as an alternative.

Privacy Reminder: Never provide your MyInfo password, OTP, session cookies, or authentication tokens to this application.

---

CGPA Calculation Method

The calculator uses credit-weighted grade points.

Semester GPA (SGPA)

[
SGPA = \frac{\sum(Credit \times GradePoint)}{\sum Credit}
]

Cumulative GPA (CGPA)

[
CGPA = \frac{Total\ Quality\ Points}{Total\ Included\ Credits}
]

Overall CGPA is calculated using course-level credits and grade points, rather than taking a simple average of semester GPAs.

Calculation results depend on the selected grading scale and repeat-course policy. Students should verify these settings against the applicable official HSTU academic regulations.

---

Data Privacy & Security

Academic records are personal information. Protecting them is important.

- Never share your MyInfo password or authentication credentials.
- Review imported files before saving academic information.
- Do not upload personal academic records to public repositories.
- Keep private backups and database files out of version control.
- Use only trusted devices when accessing personal academic records.
- Verify the application's data storage and privacy behavior before using it on shared devices.

This project is an independent student-developed application. It should not be treated as an official university authentication or result service.

---

Disclaimer

HSTU Smart CGPA is an independent student-developed project.

It is not an official HSTU application and is not affiliated with, endorsed by, or maintained by Hajee Mohammad Danesh Science & Technology University unless officially authorized.

All calculated results are intended for personal academic tracking and planning purposes. Always verify official grades, examination results, and academic regulations through the university's official platforms.

---

Future Improvements

Potential future enhancements include:

- Improved academic analytics and visual reports.
- More comprehensive result-import support.
- Enhanced mobile experience.
- Improved data backup and recovery.
- Secure multi-user authentication and authorization.
- More flexible academic planning tools.
- Better validation of grading rules against official regulations.

---

Feedback & Contributions

Suggestions, bug reports, and feature requests are welcome.

If you discover a bug or have an idea to improve the application:

1. Open the "GitHub Issues" (https://github.com/Yea5inArafat/HSTU-Smart-CGPA-Calculator/issues) page.
2. Describe the issue or feature request.
3. Include relevant details and screenshots when possible.

Contributions and constructive feedback are appreciated.

---

Developer

Md. Yeasin Arafat

CSE Student | Developer | HSTU

<p>
  <a href="https://yea5inarafat.vercel.app/">Portfolio</a> ·
  <a href="https://github.com/Yea5inArafat">GitHub</a> ·
  <a href="https://www.facebook.com/Yea5inArafat">Facebook</a>
</p>---

<p align="center">
  <strong>HSTU Smart CGPA</strong><br>
  Your Academic Journey, Calculated.
</p><p align="center">
  Made with care for the HSTU student community.
</p>
