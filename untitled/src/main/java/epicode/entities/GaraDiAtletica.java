import java.util.Set;

@Entity
@DiscriminatorValue("GARA_ATLETICA")
public class GaraDiAtletica extends Evento {

    @ElementCollection
    @CollectionTable(name = "atleti_gara", joinColumns = @JoinColumn(name = "evento_id"))
    @Column(name = "atleta")
    private Set<String> atleti;

    private String vincitore;

    public GaraDiAtletica() {}

    public GaraDiAtletica(String titolo, LocalDate dataEvento, String descrizione,
                          TipoEvento tipoEvento, int numeroMassimoPartecipanti,
                          Set<String> atleti, String vincitore) {
        super(titolo, dataEvento, descrizione, tipoEvento, numeroMassimoPartecipanti);
        this.atleti = atleti;
        this.vincitore = vincitore;
    }