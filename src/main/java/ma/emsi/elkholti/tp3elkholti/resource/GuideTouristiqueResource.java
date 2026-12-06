package ma.emsi.elkholti.tp3elkholti.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

@Path("/guide")
public class GuideTouristiqueResource {

    /**
     * Retourne un tableau contenant le nom du lieu demandé.
     *
     * @param villeOuPays nom de la ville ou du pays
     * @return tableau contenant le nom du lieu
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces("application/json")
    public String[] endroitsDeVisite(
            @PathParam("ville_ou_pays") String villeOuPays) {

        return new String[]{villeOuPays};
    }
}