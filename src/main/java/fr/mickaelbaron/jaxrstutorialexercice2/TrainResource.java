package fr.mickaelbaron.jaxrstutorialexercice2;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/trains")
@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
public class TrainResource {

    public TrainResource() { }

    @GET
    public List<Train> getTrains() {
        System.out.println("getTrains");
        return TrainBookingDB.getTrains();
    }

    @GET
    @Path("/trainid-{id}")
    public Train getTrain(@PathParam("id") String trainId) {
        System.out.println("getTrain");
        return TrainBookingDB.getTrainById(trainId)
                .orElseThrow(() -> new WebApplicationException(Response.Status.NOT_FOUND));
    }

    @GET
    @Path("/search")
    public Response searchTrainsByCriteria(@QueryParam("departure") String departure,
                                           @QueryParam("arrival") String arrival,
                                           @QueryParam("departure_time") String departureTime) {
        System.out.println("TrainResource.searchTrainsByCriteria()");
        List<Train> subset = TrainBookingDB.getTrains().subList(0, Math.min(2, TrainBookingDB.getTrains().size()));
        return Response.ok(subset)
                .header("departure", departure)
                .header("arrival", arrival)
                .header("departure_time", departureTime)
                .build();
    }

    @Path("/bookings")
    public TrainBookingResource getTrainBookingResource() {
        System.out.println("TrainResource.getTrainBookingResource()");
        return new TrainBookingResource();
    }
}