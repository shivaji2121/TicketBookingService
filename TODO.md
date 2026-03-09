# TODO - Remove Unnecessary Entities

## Task: Remove unnecessary entities and optimize the Movie Ticket Booking application

### Steps:
- [x] Analyze the codebase to identify unnecessary entities
- [x] Delete MovieTheater.java (unused duplicate entity)
- [x] Delete SeatStatus.java (moved enum inline to Seats.java)
- [x] Delete BookingStatus.java (moved enum inline to BookingsEntity.java)
- [x] Update Seats.java to define SeatStatus enum inline
- [x] Update BookingsEntity.java to define BookingStatus enum inline
- [x] Update SeatsRepository.java to use inline enum reference
- [x] Verify the application compiles correctly

## Progress:
- Analysis completed: Found MovieTheater is unused and duplicates Theater entity
- SeatStatus and BookingStatus enums moved inline to reduce file count
- 3 files deleted (MovieTheater.java, SeatStatus.java, BookingStatus.java)
- Entity folder reduced from 8 files to 5 files
- All changes completed successfully

