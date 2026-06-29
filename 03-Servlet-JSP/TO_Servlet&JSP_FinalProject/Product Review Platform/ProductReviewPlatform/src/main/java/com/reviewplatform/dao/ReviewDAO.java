package com.reviewplatform.dao;

import com.reviewplatform.model.Review;
import com.reviewplatform.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReviewDAO {

	public boolean addReview(Review review) {
		String sql = "INSERT INTO reviews (product_id, user_id, rating, comment) VALUES (?, ?, ?, ?)";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, review.getProductId());
			pstmt.setInt(2, review.getUserId());
			pstmt.setInt(3, review.getRating());
			pstmt.setString(4, review.getComment());

			return pstmt.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Review> getProductReviews(int productId) {
		List<Review> reviews = new ArrayList<>();
		String sql = "SELECT r.*, u.username FROM reviews r " + "JOIN users u ON r.user_id = u.id "
				+ "WHERE r.product_id = ? ORDER BY r.created_at DESC";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, productId);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				Review review = new Review();
				review.setId(rs.getInt("id"));
				review.setProductId(rs.getInt("product_id"));
				review.setUserId(rs.getInt("user_id"));
				review.setRating(rs.getInt("rating"));
				review.setComment(rs.getString("comment"));
				review.setCreatedAt(rs.getTimestamp("created_at"));
				review.setUsername(rs.getString("username"));
				reviews.add(review);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return reviews;
	}

	public double getAverageRating(int productId) {
		String sql = "SELECT AVG(rating) as avg FROM reviews WHERE product_id = ?";

		try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, productId);
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				return rs.getDouble("avg");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0.0;
	}
}