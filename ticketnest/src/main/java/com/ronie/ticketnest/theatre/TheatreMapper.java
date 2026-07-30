package com.ronie.ticketnest.theatre;


public class TheatreMapper {

    private TheatreMapper() {}

    public static TheatreResponse toResponse(Theatres theatre) {
        return new TheatreResponse(
        			theatre.getId(),
        			theatre.getName(),
                theatre.getOwner().getId(),
                theatre.getCity(),
                theatre.getLocation(),
                theatre.getCapacity(),
                theatre.getScreenType(),
                theatre.getRows(),
                theatre.getSeatsPerRow()
        );
    }
}