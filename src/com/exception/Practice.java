package com.exception;

public class Practice {

	String getUserById(int id) {

		try {
			if (id == 1) {
				return "Ram";
			} else if (id == 2) {
				return "shyam";
			} else if (id == 3) {
				return "hari";
			} else {
				throw new UserNotFoundException("User is not found with id  : " + id);
			}
		} catch (UserNotFoundException u) {
			System.out.println(u.getMessage());
		}
		throw new UserNotFoundException("User not found");
	}

	public static void main(String[] args) {

		Practice p = new Practice();

		try {
		String user = p.getUserById(4);
		System.out.println("User is : " + user);
		}catch(UserNotFoundException u)
		{
			System.out.println(u.getMessage());
		}
	}

}
