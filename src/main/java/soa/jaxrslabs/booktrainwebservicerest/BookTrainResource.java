package soa.jaxrslabs.booktrainwebservicerest;

import java.util.List;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

@Produces(MediaType.APPLICATION_XML)
public class BookTrainResource {

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public Response createBookTrain(@QueryParam("numTrain") String numTrain,
                                    @QueryParam("numberPlaces") int numberPlaces) {
        System.out.println("createBookTrain");
        Train currentTrain = findTrain(numTrain);
        if (currentTrain == null) {
            return Response.status(Status.NO_CONTENT).build();
        }
        BookTrain newBookTrain = new BookTrain();
        newBookTrain.setNumberPlaces(numberPlaces);
        newBookTrain.setCurrentTrain(currentTrain);
        newBookTrain.setBookNumber(Long.toString(System.currentTimeMillis()));
        BookTrainBD.getBookTrains().add(newBookTrain);
        return Response.status(Status.OK).entity(newBookTrain.getBookNumber()).build();
    }

    @GET
    public Response getBookTrains() {
        System.out.println("getBookTrains");
        GenericEntity<List<BookTrain>> entity =
                new GenericEntity<List<BookTrain>>(BookTrainBD.getBookTrains()) {};
        return Response.status(Status.OK).entity(entity).build();
    }

    @GET
    @Path("{id}")
    public Response getBookTrain(@PathParam("id") String bookNumber) {
        System.out.println("getBookTrain");
        BookTrain current = findBookTrain(bookNumber);
        if (current == null) {
            return Response.status(Status.NO_CONTENT).build();
        }
        return Response.status(Status.OK).entity(current).build();
    }

    @PUT
    @Path("{id}")
    public Response updateBookTrain(@PathParam("id") String bookNumber,
                                    @QueryParam("numTrain") String numTrain,
                                    @QueryParam("numberPlaces") Integer numberPlaces) {
        System.out.println("updateBookTrain");
        BookTrain current = findBookTrain(bookNumber);
        if (current == null) {
            return Response.status(Status.NO_CONTENT).build();
        }
        if (numTrain != null && !numTrain.isEmpty()) {
            Train train = findTrain(numTrain);
            if (train == null) {
                return Response.status(Status.BAD_REQUEST)
                        .type(MediaType.TEXT_PLAIN)
                        .entity("Unknown train: " + numTrain)
                        .build();
            }
            current.setCurrentTrain(train);
        }
        if (numberPlaces != null) {
            current.setNumberPlaces(numberPlaces);
        }
        return Response.status(Status.OK).entity(current).build();
    }

    @DELETE
    @Path("{id}")
    public Response removeBookTrain(@PathParam("id") String bookNumber) {
        System.out.println("removeBookTrain");
        BookTrain currentBookTrain = findBookTrain(bookNumber);
        if (currentBookTrain == null) {
            return Response.status(Status.NO_CONTENT).build();
        }
        BookTrainBD.getBookTrains().remove(currentBookTrain);
        return Response.status(Status.ACCEPTED).build();
    }

    private Train findTrain(String numTrain) {
        for (Train current : BookTrainBD.getTrains()) {
            if (current.getNumTrain().equals(numTrain)) {
                return current;
            }
        }
        return null;
    }

    private BookTrain findBookTrain(String bookNumber) {
        for (BookTrain current : BookTrainBD.getBookTrains()) {
            if (current.getBookNumber().equals(bookNumber)) {
                return current;
            }
        }
        return null;
    }
}
