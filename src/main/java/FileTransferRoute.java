import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.main.Main;
// Importamos la clase 'simple' que faltaba
// No static import needed; use the DSL's transform().simple(...) form

public class FileTransferRoute extends RouteBuilder {

    public static void main(String[] args) throws Exception {
        Main main = new Main();
        main.configure().addRoutesBuilder(new FileTransferRoute());
        
        main.run(args);
    }

    @Override
    public void configure() throws Exception {   
    from("file:C:\\Cursos\\IntegracionSistemas\\camel-lab\\input?noop=true&idempotent=false")
        .log("Procesando archivo: ${file:name}")
    .transform().simple("${bodyAs(String).toUpperCase()}")
        .to("file:C:\\Cursos\\IntegracionSistemas\\camel-lab\\output");
    }
}