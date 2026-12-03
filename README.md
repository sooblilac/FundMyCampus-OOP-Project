
<h1 align="center">⋆｡°✩ FundMyCampus ✩°｡⋆</h1>
<h3 align="center">A College Scholarship Eligibility System</h3>
<p align="center"><strong>OOP101: Object-Oriented Programming • CS2102</strong></p>
<p align="center">Ma. Ysabelle P. Ferrer • Mary Therese Unica I. Galvez • Desiree C. Tabura</p>

<p align="center">✦ ───────────────────────── ✦</p>

<h2>𑣲⋆ ── About FundMyCampus</h2>

<p><b>FundMyCampus</b> is a Java console-based system that helps college students identify scholarships they may be eligible for based on their qualifications. By providing information such as their General Weighted Average (GWA), family income, and other relevant details, students can quickly discover scholarship opportunities that best match their profile.
The system was developed to address a common challenge among students: the difficulty of finding reliable and organized scholarship information. Since scholarship opportunities are often scattered across multiple platforms, many students miss educational assistance simply because they are unaware of available programs.
FundMyCampus serves as a centralized eligibility checker, helping students explore scholarships that fit their qualifications and review the requirements needed for application.</p>

> <i>"Every student deserves access to opportunities that support their educational journey." ✧ </i>


<h2>.✦ ݁˖ ── Main Features</h2>
<h3> Scholarship Matching ⋆✴︎˚｡⋆</h3>

<p>Students can enter their academic and personal information, after which the system:</p>

<ul>
    <li>Evaluates scholarship eligibility</li>
    <li>Analyzes qualification requirements</li>
    <li>Recommends the most suitable scholarships for the student</li>
</ul>

<h3> Documents Checker ⋆✴︎˚｡⋆</h3>

<p>After receiving scholarship recommendations, students can:</p>

<ul>
    <li>View documentary requirements</li>
    <li>Check scholarship qualifications</li>
    <li>Prepare necessary application documents</li>
</ul>

<table align="center">
  <tr>
    <th>Type</th>
    <th>Scholarships</th>
  </tr>
  <tr>
    <td>Academic</td>
    <td>DOST-SEI, DOST-JLSS, SM Foundation</td>
  </tr>
  <tr>
    <td>Socioeconomic</td>
    <td>CHED Scholarship, Tulong Dunong, TES, Ayala Foundation, Megaworld Scholarship</td>
  </tr>
  <tr>
    <td>OFW</td>
    <td>EDSP Category 1, EDSP Category 2, ODSP Category 1, ODSP Category 2, CMWSP</td>
  </tr>
</table>

<h2>.✦ ݁˖ ── Technologies Used</h2>

<table align="center">
    <tr>
        <th>Technology</th>
        <th>Purpose</th>
    </tr>
    <tr>
        <td>Java</td>
        <td>Main programming language used to develop FundMyCampus.</td>
    </tr>
    <tr>
        <td>Visual Studio Code</td>
        <td>Used for writing, testing, and maintaining source code.</td>
    </tr>
    <tr>
        <td>Sublime Text</td>
        <td>Additional text editor used during development.</td>
    </tr>
    <tr>
        <td>GitHub</td>
        <td>Version control, project management, and team collaboration.</td>
    </tr>
</table>

<h2>𖹭.ᐟ ── Meet the Creators</h2>
<p>FundMyCampus was developed by students from Batangas State University - Alangilan Campus.</p>
<p align="center">⏔⏔⏔ ꒰ ᧔ෆ᧓ ꒱ ⏔⏔⏔</p>

<table>
  <tr>
  <td width="250" align="center">
  <img src="creators/Ysabelle.png" width="200">
  </td>

<td>
<a href="https://github.com/sooblilac">Ma. Ysabelle P. Ferrer</a> is responsible for maintaining the project's documentation and ensuring that all records remain organized and accessible. Responsibilities include README development, progress documentation, project records, and maintaining supporting materials throughout the development of FundMyCampus.
</td>

</tr>
</table>

<br>

<table>
  <tr>
  <td width="250" align="center">
  <img src="creators/Therese.png" width="200">
  </td>

<td>
<a href="https://github.com/aryseica">Mary Therese Unica I. Galvez</a> is responsible for designing the overall structure and presentation of the system. Responsibilities include organizing outputs, planning user experience, designing scholarship presentation formats, and ensuring that the system remains intuitive and accessible to students.
</td>
</tr>
</table>

<br>

<table>
  <tr>
  <td width="250" align="center">
  <img src="creators/Desiree.jpg" width="200">
  </td>

<td>
<a href="https://github.com/Desiree-T">Desiree C. Tabura</a> is responsible for implementing the core functionalities of FundMyCampus. Responsibilities include writing and maintaining the source code, integrating system features, implementing scholarship evaluation logic, and ensuring the reliability of the application.
</td>
</tr>
</table>

<h3>✧ Team Collaboration ✧</h3>
<p>Although each member was assigned a primary responsibility, FundMyCampus was developed through collaborative effort. Documentation, system design, testing, debugging, and implementation were shared among all members throughout the project's development.</p>
<p><b>Disclaimer:</b> The photo used in this document is for illustrative purposes only and does not represent the actual team members. This is the link to the website where the <a href="https://picrew.me/en/image_maker/173830">character</a> is created.</p>

<p align="center">✦ ───────────────────────── ✦</p>

<h2>.✦ ݁˖ ── Object-Oriented Programming Concepts Applied</h2>
<h3>₊˚⊹♡ Four Principals of OOP</h3>
<p><b>✦ Encapsulation:</b> Student and the scholarship classes keep their fields private to protect the applicant's data and the scholarship rules. All changes go through validated public methods, and the constructors call those same setters, so an invalid object can never be created. <code>getScholarshipRequirements()</code> returns a defensive copy so outside code cannot modify the internal list. In <code>AcademicScholarship</code> and <code>OFWScholarship</code>, the setters for the GWA and year-level limits are private, so the limits cannot change after the object is created.
</p>
Example code:

``` java
public class Student {
    private double studentGWA;

    public void setStudentGWA(double studentGWA) {
        if (studentGWA < 1.0 || studentGWA > 5.0)
            throw new IllegalArgumentException("GWA should be between 1.0 and 5.0.");
        this.studentGWA = studentGWA;
    }
}
```

<p><b>✦ Abstraction:</b> It is applied through the <code>Scholarship</code> class, which serves as the abstract parent class for every different types of scholarships. It holds shared attributes, such as the scholarship name and documentary requirements, and defines abstract methods for evaluating eligibility and retrieving qualifications. The subclasses, <code>AcademicScholarship</code>, <code>OFWScholarship</code>, and <code>SocioeconomicScholarship</code>, implement these methods according to their own eligibility criteria. This allows us to maintain a shared structure while keeping the specific eligibility rules separate, making the system more organized, maintainable, and easier to extend </p>

<p><b>✦ Inheritance:</b> The system utilizes inheritance to create specialized scholarship types that inherit common attributes and behaviors from the base <code>Scholarship</code> class. <code>AcademicScholarship</code>, <code>OFWScholarship</code>, and <code>SocioeconomicScholarship</code> are subclasses that extend the functionality of the parent class while reusing its shared features. This approach reduces code duplication, resulting in cleaner, more organized code that is easier to maintain, modify, and scale as the system evolves.</p>
<p>Example code:</p>

``` java
public class AcademicScholarship extends Scholarship {
    // Implementation for academic scholarship
}
```

<p><b>✦ Polymorphism:</b> The system used Polymorphism to allow different scholarship types to be treated uniformly. Using the the method <code>evaluateEligibility</code>, different scholarship objects can be interacted with through a common interface.</p>


<h3>₊˚⊹♡ Additional OOP Concepts</h3>
<p><b>✦ Exception Handling:</b> It is implemented in this project to manage invalid inputs and errors during excecution. We use try-catch blocks in ScholarshipElegibility to handle incorrect data types and IllegalArgumentException to catch values that does not meet the validation rules in Student, such as GWA or year level. This allows the program to display error messages and let users re-enter their information instead of stopping the program to run, making the system more stable.</p>
<p><b>✦ Arrays/ Data Structures:</b> Array lists such as <code>eligiblePrograms</code>, <code>Requirements</code> are used to store and manage eligible programs and requirements. This allows for efficient storage and retrieval of data, making the system more scalable.</p>

<h2>.✦ ݁˖ ── How to Use FundMyCampus</h2>

<p>You must have the following installed:</p>
<ul>
    <li>
        <a href="https://www.java.com/en/download/" target="_blank">
            Java Development Kit (JDK)
        </a>
    </li>
    <li>
        <a href="https://code.visualstudio.com/" target="_blank">
            Visual Studio Code
        </a>
        or
        <a href="https://www.sublimetext.com/" target="_blank">
            Sublime Text
        </a>
    </li>
</ul>

<h3>Installation</h3>

<ol>
    <li>Clone the source code from the GitHub repository.</li>
    <li>Open the project in your preferred IDE.</li>
    <li>Compile the Java source files.</li>
    <li>Run the main Java program.</li>
    <li>Follow the on-screen instructions to receive scholarship recommendations.</li>
</ol>

<pre>
git clone https://github.com/your-username/FundMyCampus.git
cd FundMyCampus/src

javac *.java
java Main
</pre>

<p><i>Replace <b>Main</b> with the project's actual main class name if necessary.</i></p><br>
<p><b>Notes while using the system:</b></p>
<p>✧ Fill in the information the system asks for. Make sure to enter correct data to avoid mismatching of scholarships. Type your program exactly as it appears in the official program name (e.g. BS Computer Science), since some scholarships only accept specific programs.</p>
<p>✧ If you type something invalid, the system will tell you what went wrong and ask again. Just re-enter the information.</p>
<p>✧ The system will show every scholarship you are eligible for. It then asks which scholarship's requirements you want to check. Enter the number of the scholarship you want.</p>
<p>✧ You can check as many scholarships as you like. When you are done, enter <code>0</code> to exit.</p>
<p>✧ If you wish, copy the requirements from the console and paste it in your notes so that you do not have to check every time.</p>

<h2>.✦ ݁˖ ── System Preview</h2>
<div align="center">
    <img src="screenshots/FundMyCampus 1.png" width="400">
    <img src="screenshots/FundMyCampus 2.png" width="400">
    <img src="screenshots/FundMyCampus 3.png" width="400">
</div>

<h2>.✦ ݁˖ ── Current Limitations</h2>

<p>While FundMyCampus can evaluate scholarship eligibility and display application requirements, the system has several limitations:</p>
<ul>
    <li>It cannot guarantee scholarship application schedules or opening dates.</li>
    <li>It does not have a graphical user interface (GUI).</li>
    <li>It is not available as a website or mobile application.</li>
    <li>Student data is not stored after the program closes.</li>
    <li>It only focuses on selected nationwide scholarship programs.</li>
    <li>Provincial and municipal scholarships are not currently included.</li>
    <li>It does not rank applicants against other students.</li>
    <li>It does not guarantee scholarship acceptance, as final decisions are made by scholarship providers.</li>
</ul>

<h2>.✦ ݁˖ ── Future Improvements</h2>

<p>Should the team develop future versions of FundMyCampus, they may include:</p>
<ul type="disc">
    <li>Graphical User Interface (GUI)</li>
    <li>Web-based platform</li>
    <li>Scholarship application timelines</li>
    <li>Expanded scholarship database</li>
    <li>User data storage and retrieval</li>
    <li>Additional scholarship categories and coverage</li>
</ul>

<h2>.✦ ݁˖ ── Acknowledgments</h2>
<h3>Adviser</h3>
<p>Ms. Fatima Marie P. Agdon, MSCS
<br>Professor, Object-Oriented Programming</br></p>

<h3>Resources</h3>
<ul>
    <li>GeeksforGeeks</li>
    <li>W3Schools</li>
</ul>

<br>

<div align="center">
    <p><i>Thank you for exploring FundMyCampus! We hope it helps you find the scholarships you deserve. ✨</i></p>
    <p><i>May the odds be ever in your favor! 💖</i></p>
</div>
