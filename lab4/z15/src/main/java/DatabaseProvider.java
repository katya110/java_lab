public interface DatabaseProvider {
    DbConnection getConnection() throws DataAccessException;
}
