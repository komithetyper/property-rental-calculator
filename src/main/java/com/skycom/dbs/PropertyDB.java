package com.skycom.dbs;

import com.skycom.utils.DBConnection;
import java.sql.Connection;

public class PropertyDB {
    Connection connection = DBConnection.getConnection();
}
