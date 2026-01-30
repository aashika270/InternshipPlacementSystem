package dao;

import model.Internship;
import java.util.List;

public interface InternshipDAO {
    void addInternship(Internship internship);

    List<Internship> getAllInternships();
}
