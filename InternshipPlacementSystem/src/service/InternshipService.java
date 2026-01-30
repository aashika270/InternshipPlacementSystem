package service;

import model.Internship;
import java.util.List;

public interface InternshipService {
    void addInternship(Internship internship);

    List<Internship> getAllInternships();
}
