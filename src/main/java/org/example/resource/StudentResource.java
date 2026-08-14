package org.example.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.model.Student;

import java.util.ArrayList;
import java.util.List;

@Path("/students")
public class StudentResource {

    private static final List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(101, "Rahul", "Java"));
        students.add(new Student(102, "Priya", "Python"));
        students.add(new Student(103, "Arun", "SQL"));
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Student> getStudents(@QueryParam("course") String course) {

        if (course == null) {
            return students;
        }

        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (student.getCourse().equalsIgnoreCase(course)) {
                result.add(student);
            }
        }

        return result;
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStudent(@PathParam("id") int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return Response.ok(student).build();
            }
        }

        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addStudent(Student student) {

        students.add(student);

        return Response.status(Response.Status.CREATED). entity(student). build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateStudent(@PathParam("id") int id,
                                  Student updatedStudent) {

        for (Student student : students) {

            if (student.getId() == id) {

                student.setName(updatedStudent.getName());
                student.setCourse(updatedStudent.getCourse());

                return Response.ok(student).build();
            }
        }

        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteStudent(@PathParam("id") int id) {

        var iterator = students.iterator();

        while (iterator.hasNext()) {

            Student student = iterator.next();

            if (student.getId() == id) {

                iterator.remove();

                return Response.ok().build();
            }
        }

        return Response.status(Response.Status.NOT_FOUND).build();
    }


    @PATCH
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response patchStudent(@PathParam("id") int id, Student updatedStudent)
    {
        for (Student student : students)
        {
            if (student.getId() == id)
            {
                if (updatedStudent.getName() != null)
                {
                    student.setName(updatedStudent.getName());
                }

                if (updatedStudent.getCourse() != null)
                {
                    student.setCourse(updatedStudent.getCourse());
                }

                return Response.ok(student).build();
            }
        }

        return Response.status(Response.Status.NOT_FOUND).build();
    }
}