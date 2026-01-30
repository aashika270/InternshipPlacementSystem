package service;

import dao.PlacementDAO;
import dao.PlacementDAOImpl;
import model.Placement;
import java.util.List;

public class PlacementServiceImpl implements PlacementService {

    PlacementDAO dao = new PlacementDAOImpl();

    public void addPlacement(Placement placement) {
        dao.addPlacement(placement);
    }

    public List<Placement> getAllPlacements() {
        return dao.getAllPlacements();
    }
}
