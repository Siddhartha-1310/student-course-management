# PDF Content Draft

## 1. Introduction

In this project, I developed a Spring Boot based web application for managing students and courses. The main idea of the project is to perform create, read, and update operations with a proper database connection and a simple user interface using JSP. I used H2 database for simplicity, so the project can run fast without extra database setup.

The project is based on two entities: `Student` and `Course`. These two entities are connected with a many-to-many relationship because one student can join many courses and one course can have many students.

## 2. Entity Relationship Design

The entity relationship in this project is `Student <-> Course`. I implemented it using JPA `@ManyToMany` annotation and a join table named `student_course`.

### Student side

- A student has basic details like name, email, age, and department.
- A student can be linked with multiple courses.

### Course side

- A course has title, code, credits, and instructor name.
- A course can be linked with multiple students.

### Why many-to-many was used

This relation was used because in real college systems, it is normal that:

- one student studies more than one subject
- one subject is attended by many students

So this mapping was the most suitable one for the requirement.

## 3. Implementation Details

### Create Operation

For create operation, I made two JSP pages:

- `add-student.jsp`
- `add-course.jsp`

In the student form, user can enter student details and also select multiple courses using checkboxes. In the course form, user can enter course details and connect multiple students.

Validation is done using annotations like:

- `@NotBlank`
- `@Email`
- `@Min`
- `@Max`
- `@Pattern`

This helps in stopping invalid data from going into the database.

### Read Operation

For read operation, I created `list.jsp`. This page shows:

- all students
- all courses
- student-course relationship

I also used a custom `INNER JOIN` query in repository using `@Query`. This query fetches only those students who are actually enrolled in at least one course. That part is shown separately on the list page, so it becomes easy to understand the join concept.

### Update Operation

For update operation, I provided `Edit` buttons in both tables. When the button is clicked, the old data loads into `edit.jsp`. Then the user can modify the values and save again.

This part was useful because it showed how existing data can be updated in Spring MVC form binding.

## 4. Screenshots Explanation

### Home page screenshot

The home page shows a small dashboard with count cards and navigation buttons. It gives a quick idea of what is available in the project.

### Add student screenshot

This screenshot shows student form fields and the course checkbox section. It helps to explain how many-to-many relationship is given from UI side.

### Add course screenshot

This screenshot shows the course form and student selection area. It proves that the relation can be managed from both entities.

### List page screenshot

This is probably the most important screenshot because it shows students, courses, and the relationships in table format.

### Edit page screenshot

This screenshot shows already stored data coming back into the form. It explains the update flow.

### Error page screenshot

This screenshot shows global exception handling when duplicate data is entered.

## 5. Challenges Faced

### JSP configuration

One challenge was configuring JSP with Spring Boot because by default many people now use Thymeleaf. For JSP, proper view resolver, JSTL dependency, and correct folder structure were needed.

### Many-to-Many mapping

Another challenge was handling the many-to-many mapping in a clean way. It was important to maintain both sides of the relationship properly, otherwise student-course data could become inconsistent.

### Exception handling

Handling duplicate email or duplicate course code was also a little tricky. I solved it using `DataIntegrityViolationException` and a global `@ControllerAdvice` class.

## 6. Conclusion

To conclude, this project helped in understanding how Spring Boot can be used with JSP, JPA, and H2 database for a proper CRUD web application. I learned about entity mapping, join tables, validation, form handling, exception handling, and basic unit testing.

The final application is simple, but it covers many important concepts which are useful in Java full stack development and also good for academic submission.
