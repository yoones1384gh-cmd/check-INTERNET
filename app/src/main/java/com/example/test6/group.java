package com.example.test6;

import java.util.List;

public class group {
    private String groupName;
    private List<user> users;

    public group(String groupName, List<user> users) {
        this.groupName = groupName;
        this.users = users;
    }

    public String getGroupName() {
        return groupName;
    }

    public List<user> getUsers() {
        return users;
    }
}