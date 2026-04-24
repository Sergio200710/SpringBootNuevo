package com.DAM.DAM1;

import com.DAM.DAM1.Dominio.Actor;
import com.DAM.DAM1.Dominio.Director;
import com.DAM.DAM1.Dominio.Pelicula;
import com.DAM.DAM1.Repositorio.ActorRepository;
import com.DAM.DAM1.Repositorio.DirectorRepository;
import com.DAM.DAM1.Repositorio.PeliculaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final PeliculaRepository peliculaRepo;
    private final ActorRepository actorRepo;
    private final DirectorRepository directorRepo;

    public DataLoader(PeliculaRepository peliculaRepo, ActorRepository actorRepo, DirectorRepository directorRepo) {
        this.peliculaRepo = peliculaRepo;
        this.actorRepo = actorRepo;
        this.directorRepo = directorRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (peliculaRepo.count() == 0) {
            peliculaRepo.save(new Pelicula(null, "Titanic", "Drama", null, 1997, 2256.0, "Titanic"));
            peliculaRepo.save(new Pelicula(null, "Forrest Gump", "Drama", null, 1994, 678.2, "Forrest Gump"));
            peliculaRepo.save(new Pelicula(null, "Fight Club", "Drama", null, 1999, 101.2, "Fight Club"));
            peliculaRepo.save(new Pelicula(null, "Gladiator", "Acción", null, 2000, 465.4, "Gladiator"));
            peliculaRepo.save(new Pelicula(null, "Jurassic Park", "Aventura", null, 1993, 1045.0, "Jurassic Park"));
            peliculaRepo.save(new Pelicula(null, "Goodfellas", "Crimen", null, 1990, 46.8, "Goodfellas"));
            peliculaRepo.save(new Pelicula(null, "The Shawshank Redemption", "Drama", null, 1994, 73.3, "The Shawshank Redemption"));
            peliculaRepo.save(new Pelicula(null, "The Lord of the Rings: The Fellowship of the Ring", "Fantasía", null, 2001, 887.8, "LOTR Fellowship"));
            peliculaRepo.save(new Pelicula(null, "Star Wars: A New Hope", "Sci-Fi", null, 1977, 775.4, "Star Wars IV"));
            peliculaRepo.save(new Pelicula(null, "Avengers: Endgame", "Acción", null, 2019, 2797.5, "Avengers Endgame"));
            System.out.println(">> 10 Películas insertadas correctamente.");
        }

        if (actorRepo.count() == 0) {
            actorRepo.save(new Actor(null, "Christian", "Bale", 50));
            actorRepo.save(new Actor(null, "Anne", "Hathaway", 41));
            actorRepo.save(new Actor(null, "Johnny", "Depp", 61));
            actorRepo.save(new Actor(null, "Emma", "Stone", 35));
            actorRepo.save(new Actor(null, "Hugh", "Jackman", 55));
            actorRepo.save(new Actor(null, "Will", "Smith", 55));
            actorRepo.save(new Actor(null, "Jennifer", "Lawrence", 33));
            actorRepo.save(new Actor(null, "Matt", "Damon", 53));
            actorRepo.save(new Actor(null, "Keanu", "Reeves", 59));
            actorRepo.save(new Actor(null, "Gal", "Gadot", 38));
            System.out.println(">> 10 Actores insertados correctamente.");
        }

        if (directorRepo.count() == 0) {
            directorRepo.save(new Director(null, "James", "Cameron", "Canadiense", 69));
            directorRepo.save(new Director(null, "Denis", "Villeneuve", "Canadiense", 56));
            directorRepo.save(new Director(null, "Alfonso", "Cuarón", "Mexicano", 62));
            directorRepo.save(new Director(null, "Guillermo", "del Toro", "Mexicano", 59));
            directorRepo.save(new Director(null, "Tim", "Burton", "Estadounidense", 65));
            directorRepo.save(new Director(null, "David", "Fincher", "Estadounidense", 61));
            directorRepo.save(new Director(null, "Wes", "Anderson", "Estadounidense", 55));
            directorRepo.save(new Director(null, "Peter", "Jackson", "Neozelandés", 62));
            directorRepo.save(new Director(null, "Lana", "Wachowski", "Estadounidense", 59));
            directorRepo.save(new Director(null, "Lilly", "Wachowski", "Estadounidense", 56));
            System.out.println(">> 10 Directores insertados correctamente.");
        }
    }
}
