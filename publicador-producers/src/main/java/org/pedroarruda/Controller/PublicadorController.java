package org.pedroarruda.Controller;


import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.pedroarruda.DTO.PublicadorDTO;
import org.pedroarruda.Models.Publicador;
import org.pedroarruda.Producers.PublicadorProducers;

@Path("/publicador")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.TEXT_PLAIN)
public class PublicadorController {

    @Inject
    private PublicadorProducers publicadorProducers;


    @POST
    @Path("/salvar")
    public Response salvar(PublicadorDTO publicadorDTO){
        try{
            return Response.ok(publicadorProducers.enviarMensagemPublicadorSalvar(publicadorDTO)).build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
