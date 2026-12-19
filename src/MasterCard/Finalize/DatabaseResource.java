package MasterCard.Finalize;

public class DatabaseResource implements AutoCloseable{
    public static void main(String[] args) throws Exception {
        try(DatabaseResource databaseResource = new DatabaseResource()){
            System.out.println("Using Resource.");
        }
    }

    @Override
    public void close() throws Exception {
        System.out.println("Resource Closed.");
    }
}

//Java Automatically calls the close() method
//Earlier for garbage collection we were using the finalize() method to collect the garbage.
//That's been deprecated since Java 9 due to some limitations and instead of that we are now using the AutoCloseable Interface
//close() This method is invoked automatically on objects managed by the try-with-resources statement.
