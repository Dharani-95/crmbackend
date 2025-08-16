package com.login360.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import javax.sql.DataSource;
import java.sql.SQLException;

@ControllerAdvice
public class DatabaseExceptionHandler {

    @Autowired
    private DataSource dataSource;

    @ExceptionHandler({ DataAccessResourceFailureException.class })
    public void handleDatabaseConnectionFailure(DataAccessResourceFailureException ex) {
        Throwable rootCause = getRootCause(ex);
        if (rootCause instanceof SQLException sqlEx && isConnectionIssue(sqlEx)) {
            System.err.println("⚠️ Connection issue detected. Attempting to reset connection pool...");
            resetConnectionPool();
        }
    }

    private boolean isConnectionIssue(SQLException ex) {
        return ex.getSQLState() != null && ex.getSQLState().startsWith("08");
    }

    private void resetConnectionPool() {
        if (dataSource instanceof HikariDataSource hikariDataSource) {
            hikariDataSource.getHikariPoolMXBean().softEvictConnections();
            System.out.println("✅ Soft-evicted connections. New connections will be created automatically.");
        }
    }

    private Throwable getRootCause(Throwable throwable) {
        Throwable cause = throwable.getCause();
        if (cause != null && cause != throwable) {
            return getRootCause(cause);
        }
        return throwable;
    }
}
