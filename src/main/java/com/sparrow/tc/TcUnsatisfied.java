package com.sparrow.tc;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Transfer control TC fixture "unsatisfied".
 * Analyze it in the target project only. Expected result: below the criteria.
 * The weaknesses are intentional: SQL injection, OS command injection, hard-coded password,
 * path traversal and a weak hash.
 */
public class TcUnsatisfied {

    private static final String DB_PASSWORD = "tc-unsatisfied-P@ssw0rd";

    public ResultSet findUser(String name) throws SQLException {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost/tc", "root", DB_PASSWORD);
        Statement st = con.createStatement();
        return st.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
    }

    public Process ping(String host) throws IOException {
        return Runtime.getRuntime().exec("ping -c 1 " + host);
    }

    public FileInputStream open(String fileName) throws IOException {
        return new FileInputStream(new File("/var/tc/files/" + fileName));
    }

    public byte[] digest(String text) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("MD5").digest(text.getBytes());
    }
}
