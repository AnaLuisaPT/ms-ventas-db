package cl.duoc.ms_ventas_db;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/db/ventas")
public class VentaController {

    @Autowired
    private VentaRepository repository;

    @GetMapping
    public List<Venta> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Venta guardar(@RequestBody Venta venta) {
        venta.setFecha(LocalDateTime.now());
        venta.setEstado("PENDIENTE");
        return repository.save(venta);
    }

    @GetMapping("/{id}")
    public Venta buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}/confirmar")
    public Venta confirmarPago(@PathVariable Long id) {
        Venta v = repository.findById(id).orElse(null);
        if(v != null) {
            v.setEstado("PAGADO");
            return repository.save(v);
        }
        return null;
    }
}