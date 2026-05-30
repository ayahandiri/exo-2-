package fr.mickaelbaron.jaxrstutorialexercice2;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Optional;

@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
public class TrainBookingResource {

    @POST
    public TrainBooking createTrainBooking(TrainBooking trainBooking) {
        System.out.println("TrainBookingResource.createTrainBooking()");

        Optional<Train> findFirst = TrainBookingDB.getTrainById(trainBooking.getTrainId());
        if (!findFirst.isPresent()) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }

        TrainBooking newBookTrain = new TrainBooking();
        newBookTrain.setNumberPlaces(trainBooking.getNumberPlaces());
        newBookTrain.setTrainId(findFirst.get().getId());
        newBookTrain.setId(Long.toString(System.currentTimeMillis()));

        TrainBookingDB.getTrainBookings().add(newBookTrain);
        return newBookTrain;
    }

    @GET
    public List<TrainBooking> getTrainBookings() {
        System.out.println("TrainBookingResource.getTrainBookings()");
        return TrainBookingDB.getTrainBookings();
    }

    @GET
    @Path("/{id}")
    public TrainBooking getTrainBooking(@PathParam("id") String trainBookingId) {
        System.out.println("TrainBookingResource.getTrainBooking()");
        return TrainBookingDB.getTrainBookingById(trainBookingId)
                .orElseThrow(() -> new WebApplicationException(Response.Status.NOT_FOUND));
    }

    @DELETE
    @Path("/{id}")
    public Response removeTrainBooking(@PathParam("id") String trainBookingId) {
        System.out.println("TrainBookingResource.removeTrainBooking()");
        Optional<TrainBooking> findFirst = TrainBookingDB.getTrainBookingById(trainBookingId);
        findFirst.ifPresent(tb -> TrainBookingDB.getTrainBookings().remove(tb));
        return Response.noContent().build();
    }
}