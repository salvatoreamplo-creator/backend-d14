import epicode.entities.Event;
import epicode.entities.TipoEvento;

import java.time.LocalDate;

@Entity
@DiscriminatorValue("PARTITA_CALCIO")
public class PartitaDiCalcio extends Event {

    private String squadraCasa;
    private String squadraOspite;
    private String squadraVincente;

    private int numeroGolSquadraCasa;
    private int numeroGolSquadraOspite;

    public PartitaDiCalcio() {}

    public PartitaDiCalcio(String titolo, LocalDate dataEvento, String descrizione,
                           TipoEvento tipoEvento, int numeroMassimoPartecipanti,
                           String squadraCasa, String squadraOspite,
                           int numeroGolSquadraCasa, int numeroGolSquadraOspite) {

        super(titolo, dataEvento, descrizione, tipoEvento, numeroMassimoPartecipanti);
        this.squadraCasa = squadraCasa;
        this.squadraOspite = squadraOspite;
        this.numeroGolSquadraCasa = numeroGolSquadraCasa;
        this.numeroGolSquadraOspite = numeroGolSquadraOspite;

        if (numeroGolSquadraCasa > numeroGolSquadraOspite)
            this.squadraVincente = squadraCasa;
        else if (numeroGolSquadraCasa < numeroGolSquadraOspite)
            this.squadraVincente = squadraOspite;
        else
            this.squadraVincente = null;
    }