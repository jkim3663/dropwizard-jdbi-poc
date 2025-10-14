package org.poc.resources;

import com.codahale.metrics.annotation.Timed;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jdbi.v3.sqlobject.transaction.Transaction;
import org.poc.core.User;
import org.poc.db.UserDAO;

import javax.print.attribute.standard.Media;
import java.util.Optional;

@Path("/user")
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {
    private final UserDAO userDAO;

    public UserResource(UserDAO userDAO) {
        this.userDAO = userDAO;
        userDAO.createTable();
    }

    @Transaction
    @POST
    @Timed
    public Response addUser(@NotNull @Valid User user) {
        try {
            userDAO.addUser(user.getName());
            return Response.ok("Success", MediaType.APPLICATION_JSON).build();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return Response.serverError().build();
        }
    }

    @Transaction
    @DELETE
    @Path("/name/{name}")
    @Timed
    public Response deleteUserByName(@PathParam("name") String name) {
        try {
            userDAO.deleteUserByName(name);
            return Response.ok("Delete User Success", MediaType.APPLICATION_JSON).build();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return Response.serverError().build();
        }
    }

    @GET
    @Path("/id/{id}")
    @Timed
    public User getUserById(@PathParam("id") int id) {
        Optional<User> user = userDAO.getUserById(id);
        return user.orElse(null);
    }

    @GET
    @Path("/name/{name}")
    @Timed
    public User getUserByName(@PathParam("name") String name) {
        Optional<User> user = userDAO.getUserByName(name);
        return user.orElse(null);
    }
}
