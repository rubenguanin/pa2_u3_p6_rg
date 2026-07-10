package ec.com.uce.domain.model;

import org.hibernate.annotations.Collate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "curso")
public class Curso extends PanacheEntityBase {

    @Id
    @SequenceGenerator(name = "seq_curso_generator", sequenceName = "seq_curso", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_curso_generator")

    @Column(name = "curs_id")
    private Integer id;
    @Column(name = "curs_nombre")
    private String nombre;
    @Column(name = "curs_docente")
    private String docente;
    @Column(name = "curs_creditos")
    private Integer creditos;
    @Column(name = "curs_modalidad")
    private String modalidad;
    @Column(name = "curs_jornada")
    private String jornada;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    public Integer getCreditos() {
        return creditos;
    }

    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    @Override
    public String toString() {
        return "Curso [id=" + id + ", nombre=" + nombre + ", docente=" + docente + ", creditos=" + creditos
                + ", modalidad=" + modalidad + ", jornada=" + jornada + "]";
    }

}
