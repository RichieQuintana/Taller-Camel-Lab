package edu.udla.isw;

import org.apache.camel.Exchange; 
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.main.Main;

public class FileTransferRoute extends RouteBuilder {

    public static void main(String args[]) throws Exception {
        Main main = new Main();
        main.configure().addRoutesBuilder(new FileTransferRoute()); 
        main.run(args);
    }

    @Override
    public void configure() {
        from("file:C:/Users/holaq/OneDrive/Documents/Semestre 9/Integracion de Sistemas/camellabs/lab01/input?noop=true&delay=500&readLock=none")
            .log("Procesando archivo: ${file:name}")
            .process(exchange -> {
            String body = exchange.getIn().getBody(String.class);
            if (body != null) {
                exchange.getIn().setBody(body.toUpperCase());
            }
        })
            .to("file:C:/Users/holaq/OneDrive/Documents/Semestre 9/Integracion de Sistemas/camellabs/lab01/output");

        from("file:C:/Users/holaq/OneDrive/Documents/Semestre 9/Integracion de Sistemas/camellabs/lab01/output?noop=true")
            .log("Archivando: ${file:name} a las ${date:now:yyyy-MM-dd HH:mm:ss}") 
            .filter(header("CamelFileName").endsWith(".csv")) 
            .to("file:C:/Users/holaq/OneDrive/Documents/Semestre 9/Integracion de Sistemas/camellabs/lab01/archived");
    }
}