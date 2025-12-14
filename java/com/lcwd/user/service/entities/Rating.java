package com.lcwd.user.service.entities;




public class Rating {

	private long ratingId;

	private long userId;
	private long hotelId;
	private int rating;
	private String feedback;
	private Hotel hotel;

	public Rating() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Rating(long ratingId, long userId, long hotelId, int rating, String feedback,com.lcwd.user.service.entities.Hotel hotel) {
		super();
		this.ratingId = ratingId;
		this.userId = userId;
		this.hotelId = hotelId;
		this.rating = rating;
		this.feedback = feedback;
		this.hotel=hotel;
	}

	public long getRatingId() {
		return ratingId;
	}

	public long getUserId() {
		return userId;
	}

	public long getHotelId() {
		return hotelId;
	}

	public int getRating() {
		return rating;
	}

	public String getFeedback() {
		return feedback;
	}

	public void setRatingId(long ratingId) {
		this.ratingId = ratingId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public void setHotelId(long hotelId) {
		this.hotelId = hotelId;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
	}

}
