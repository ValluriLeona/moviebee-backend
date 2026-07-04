package coms.moviebees.dto;

public class BookingRequest {

	private Long movieId;

	private Long userId;

	private int people;
	
    public BookingRequest() {
    }

	public Long getMovieId() {
		return movieId;
	}

	public void setMovieId(Long movieId) {
		this.movieId = movieId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public int getPeople() {
		return people;
	}

	public void setPeople(int people) {
		this.people = people;
	}

   
    
}