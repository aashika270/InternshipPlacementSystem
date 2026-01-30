package service;

import model.Placement;
import java.util.List;

public interface PlacementService {
    void addPlacement(Placement placement);

    List<Placement> getAllPlacements();
}
