package rutas;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import modelos.Pedido;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;


@RegisterForReflection
@ApplicationScoped
public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        onException().handled(true)
                .log("Ha ocurrido una excepcion: ${exception}")
                        .end();

        /*from("direct:rutaInicial")
                .to("http:localhost.com")
                .end();*/

        from("direct:rutaInicial")
                .doTry()
                .to("http:localhost.com")
                .doCatch(Exception.class)
                .log("Ha ocurrido una excepcion local: ${exception}")
                .end()
                .end();
    }
}
