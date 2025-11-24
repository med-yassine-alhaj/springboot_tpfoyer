package tn.esprit.gestionfoyer.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.gestionfoyer.DTO.BlocDTO;
import tn.esprit.gestionfoyer.entities.Bloc;
import tn.esprit.gestionfoyer.services.BlocService;

import java.util.List;

@RestController
@RequestMapping("/Bloc")
@AllArgsConstructor
public class BlocController {

    final BlocService blocService;

    @PostMapping("/addBloc")
    Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addOrUpdateBloc(bloc);
    }

    @PutMapping("/updateBloc")
    Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.addOrUpdateBloc(bloc);
    }

    @DeleteMapping("/deleteBloc/{id}")
    void deleteBloc(@PathVariable("id") int idBloc) {
        blocService.deleteBloc(idBloc);
    }

    @GetMapping("/getAllBloc")
    List<Bloc> getAllBloc() {
        return blocService.findAllBloc();
    }

    @GetMapping("getBloc/{id}")
    Bloc getBloc(@PathVariable("id") int idBloc) {
        return blocService.findBlocById(idBloc);
    }

    @GetMapping("{id}")
    public BlocDTO findBlocDTOById(@PathVariable("id") long idBloc) {
        return blocService.findBlocDTOById(idBloc);
    }

    @PostMapping("/addBlocFoyer")
    Bloc addBlocFoyer(@RequestBody Bloc bloc) {
        return blocService.addBlocAndFoyer(bloc);
    }

    @PutMapping("/assignBF/{idBloc}/{idFoyer}")
    public Bloc affectBlocToFoyer(@PathVariable long idBloc,
                                  @PathVariable long idFoyer) {
        return blocService.affectBlocToFoyer(idBloc, idFoyer);
    }

    @PutMapping("/desBF/{idBloc}")
    public Bloc desAffectBlocToFoyer(@PathVariable long idBloc) {
        return blocService.desAffectBlocToFoyer(idBloc);
    }

    @PutMapping("/desfBF/{idBloc}/{idFoyer}")
    public Bloc desAffectBlocToFoyers(@PathVariable long idBloc, long idFoyer) {
        return blocService.desAffectBlocToFoyers(idBloc, idFoyer);
    }

    @GetMapping("/blocs/non-affectes")
    public List<Bloc> getBlocsNonAffectes() {
        return blocService.findByFoyerIsNull();
    }

    @GetMapping("/blocs/capacite/sup30")
    public List<Bloc> getBlocsCapaciteSup30() {
        return blocService.findByCapaciteGreaterThan30();
    }

    @GetMapping("/blocs/nom/commenceA")
    public List<Bloc> getBlocsCommencentParA() {
        return blocService.getBlocsCommencentParA();
    }
    @GetMapping("/blocs/commenceA&&capacite>30")
    public List<Bloc> getBlocsCommencentParA_AndCapaciteGreaterThan30() {
        return blocService.getBlocsCommencentParA_AndCapaciteGreaterThan30();
    }

}






















//////////////{
//  "nomBloc": "Bloc A",
//  "capaciteBloc": 120,
//  "foyers": {
//    "nomFoyer": "Foyer Central",
//    "capaciteFoyer": 400
//  }
//}
