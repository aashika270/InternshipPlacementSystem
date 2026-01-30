package service;

import dao.InternshipDAO;
import dao.InternshipDAOImpl;
import model.Internship;
import java.util.List;

public class InternshipServiceImpl implements InternshipService {

    InternshipDAO dao = new InternshipDAOImpl();

    public void addInternship(Internship internship) {
        dao.addInternship(internship);
    }

    public List<Internship> getAllInternships() {
        return dao.getAllInternships();
    }
}
