package pe.resteban.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.resteban.core.exception.NotFoundException;
import pe.resteban.core.response.ApiResponse;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/products")
public class ProductController {

    private static final List<String> PRODUCTS = List.of("Laptop", "Mouse", "Keyboard");
    private static final Set<String> VALID_IDS = Set.of("1", "2", "3");

    @GetMapping
    public ApiResponse<List<String>> getAll() {
        return ApiResponse.ok(PRODUCTS);
    }

    @GetMapping("/{id}")
    public ApiResponse<String> getById(@PathVariable String id) {
        if (!VALID_IDS.contains(id)) {
            throw new NotFoundException("Product", id);
        }
        int index = Integer.parseInt(id) - 1;
        return ApiResponse.ok(PRODUCTS.get(index));
    }
}
