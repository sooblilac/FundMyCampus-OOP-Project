<h1>FundMyCampus: A College Scholarship Eligibility System ✧</h1>

FundMyCampus is a Java console-based system wherein college students can check their eligibility for specific scholarships by filling in the required information requested by the system, such as GWA, annual family income, year level, and program. After the system evaluates the inputs, students can check the required documents of scholarships they are eligible for.

Most college students are unaware of the scholarships they are eligible for. Scholarship information is scattered across websites, making it difficult for students to find educational assistance and often causing them to overlook opportunities best suited to their needs. This project aims to build a system that will help incoming and current college students to identify scholarships that would best fit their qualifications, ensuring that they do not forego financial aid due to lack of references.

✿ **College students** are encouraged to use this system to aid them in the search for available scholarships best suited for them.

===========================================
### FundMyCollege's Main Features .✦ ݁˖
✧ Scholarship Matching - Students do not need much browsing with **FundMyCampus**! After filling in the information needed, the system immediately evaluates their eligibility for scholarship. It then lists every scholarship that the student is eligible for.

✧ Documents Checker - From the list of matched scholarships, the student can pick any one and see the documents or requirements they must prepare. They are given the liberty to check as many scholarships as they like.

Type of scholarships in the catalog
| Type | Scholarships |
|---|---|
| Academic | DOST-SEI, DOST-JLSS, SM Foundation |
| OFW | EDSP Category 1, EDSP Category 2, ODSP Category 1, ODSP Category 2, CMWSP |
| Socioeconomic | CHED Scholarship, Tulong Dunong, TES, Ayala Foundation, Megaworld Scholarship |

===========================================
### Technologies behind FundMyCampus .✦ ݁˖
In constructing **FundMyCampus**, the team used Java as the programming language, Visual Studio Code and Sublime Text for source-code editing, and GitHub so that the team can easily access updated codes.

===========================================
### Meet the Creators! ♡‧₊˚
**FundMyCampus** is a Java console-based system made by Ma. Ysabelle P. Ferrer, Mary Therese Unica I. Galvez, and Desiree C. Tabura.

♡ *Ysabelle* is tasked in documentation! Creating and maintaining the README, screenshotting progresses of the code during creation phase.

♡ *Therese* is the system designer! She is the one assigned in designing the system, such as the formats and structure on how the system will show the scholarships.

♡ *Desiree* is the lead programmer! She is the one coding the system that the group proposed.

However, these roles are **not** fixed to them. Therese can be in the documentation, whilst Desiree being a system designer, and Ysabelle being a programmer. The roles are assigned as each member will lead that area.

===========================================
### Object-Oriented Programming Concepts applied to FundMyCampus .✦ ݁˖
✧ The Four Pillars of OOP 

**Encapsulation** ෆ⁠╹⁠ ⁠.̮⁠ ⁠╹⁠ෆ

Student and the scholarship classes keep their fields private to protect the applicant's data and the scholarship rules. All changes go through validated public methods, and the constructors call those same setters, so an invalid object can never be created. getScholarshipRequirements() returns a defensive copy so outside code cannot modify the internal list. In AcademicScholarship and OFWScholarship, the setters for the GWA and year-level limits are private, so the limits cannot change after the object is created.

Example code:

```java
public class Student {
    private double studentGWA;

    public void setStudentGWA(double studentGWA) {
        if (studentGWA < 1.0 || studentGWA > 5.0)
            throw new IllegalArgumentException("GWA should be between 1.0 and 5.0.");
        this.studentGWA = studentGWA;
    }
}

```
✧ Arrays

✧ Exception Handling

===========================================
### How to Use FundMyCampus? .✦ ݁˖
A friendly guide on how to use our system!

✧ Fill in the information the system asks for. Make sure to enter correct data to avoid mismatching of scholarships. Type your program exactly as it appears in the official program name (e.g. BS Computer Science), since some scholarships only accept specific programs.

✧ If you type something invalid, the system will tell you what went wrong and ask again. Just re-enter the information.

✧ After the system runs, wait for it! Don't quit the terminal!

✧ The system will show every scholarship you are eligible for. It then asks which scholarship's requirements you want to check. Enter the number of the scholarship you want.

✧ You can check as many scholarships as you like. When you are done, enter **0** to exit.

✧ If you wish, copy the requirements from the console and paste it in your notes so that you do not have to check every time.

===========================================
### Snippets of FundMyCampus ˗ˏˋ✩ˎˊ˗

(photo) (photo)

===========================================
### What does FundMyCampus cannot do?  ݁₊ ⊹ . ݁˖ . ݁
While FundMyCampus can evaluate the student's eligibility for a scholarship and show the documents needed, it cannot guarantee the dates of when a certain organization (where a said scholarship is from) will open for applicants.

It runs solely in a console, rather than having a website or an app. Additionally, it does not save the student's logged data. When they quit the console, they will have to start again and fill in the details.

It also limits the scope of the scholarships. FundMyCampus only recognizes the nationwide scholarships, and not those of provided by provinces and municipalities.

Lastly, it only determines the student's qualification for the criteria, and it does not rank students.

===========================================
### Future of FundMyCampus .✦ ݁˖
If the team members wished to expound FundMyCampus' use, they might implement:

✧ Graphical User Interface/GUI

✧ Website

✧ Dates for (fixed) scholarships

✧ More scholarships

==========================================
### Project Contributors .✦ ݁˖
These are the tools that served great purpose to the project, and a personilty that helped the creation of **FundMyCampus**!

**Personality**

✧ Ms. Fatima Marie P. Agdon, MSCS - the team's professor in Object-Oriented Programming course. The person that guided the team all throughout the making of FundMyCampus.

✧ Ma. Ysabelle P. Ferrer

✧ Mary Therese Unica I. Galvez

✧ Desiree C. Tabura



**Tools**

✧ GeeksforGeeks

✧ W3Schools

