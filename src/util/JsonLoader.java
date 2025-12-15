package util;

import com.google.gson.*;
import model.ActorRole;
import model.Director;
import model.Movie;

import java.io.*;
import java.util.*;

public class JsonLoader {

    public static List<Movie> load(String path) {
        try (Reader reader = new FileReader(path)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray arr = root.getAsJsonArray("movies");

            List<Movie> movies = new ArrayList<>();

            for (JsonElement e : arr) {
                JsonObject o = e.getAsJsonObject();

                String name = o.get("name").getAsString();
                int year = o.get("year").getAsInt();
                String desc = o.get("description").getAsString();

                Director director = new Director(
                        o.getAsJsonObject("director")
                                .get("fullName").getAsString()
                );

                List<ActorRole> cast = new ArrayList<>();
                for (JsonElement c : o.getAsJsonArray("cast")) {
                    JsonObject co = c.getAsJsonObject();
                    cast.add(new ActorRole(
                            co.get("fullName").getAsString(),
                            co.get("role").getAsString()
                    ));
                }

                movies.add(new Movie(name, year, desc, director, cast));
            }
            return movies;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
