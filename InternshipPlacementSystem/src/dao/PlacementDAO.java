package dao;

import model.Placement;
import java.util.List;

public interface PlacementDAO {
    void addPlacement(Placement placement);

    List<Placement> getAllPlacements();
}
