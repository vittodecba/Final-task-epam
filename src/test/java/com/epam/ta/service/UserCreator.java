package com.epam.ta.service;

import com.epam.ta.model.User;

public class UserCreator {

    public static User withCredentialsFromProperty() {

        return new User(
                TestDataReader.getTestData("testdata.user.username"),
                TestDataReader.getTestData("testdata.user.password")
        );
    }
}