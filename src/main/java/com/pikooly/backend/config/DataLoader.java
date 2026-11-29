package com.pikooly.backend.config;

import com.pikooly.backend.model.Product;
import com.pikooly.backend.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * DataLoader:
 * Implements CommandLineRunner.
 * Spring automatically executes the run() method when the application starts.
 * This seeds the H2 database with the initial Pikooly catalog products!
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataLoader(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            List<Product> initialProducts = List.of(
                new Product(
                    "trend_1",
                    "Blush Lily Rose Luxury Box",
                    "Flowers",
                    18500.0,
                    21000.0,
                    5.0,
                    42,
                    "🔥 Signature Luxury",
                    "assets/images/categories/e1be9239c853fb806f12da2fac77204ac28f18cca523ddb6f908869dd1d035ab.jpg",
                    "Exquisite blush oriental lilies and fresh velvet roses arranged in Pikooly signature handcrafted luxury keepsake box.",
                    true,
                    "Her"
                ),
                new Product(
                    "trend_2",
                    "Dutch Red Roses & Ferrero Rocher Bouquet",
                    "Flowers",
                    3600.0,
                    4200.0,
                    4.9,
                    86,
                    "🌹 Bestseller",
                    "assets/images/categories/flowers.png",
                    "20 imported scarlet red roses bundled with 16 Ferrero Rocher gold chocolates in premium Italian waterproof wrapping.",
                    true,
                    "Her"
                ),
                new Product(
                    "trend_3",
                    "Artisan Fresh Blueberry Cheesecake",
                    "Cake",
                    2400.0,
                    2800.0,
                    4.8,
                    58,
                    "🍰 Chef Pick",
                    "assets/images/categories/cake.png",
                    "Baked New York style cream cheese topped with real Canadian wild blueberry compote.",
                    true,
                    "All"
                ),
                new Product(
                    "trend_4",
                    "Luxury Velvet Midnight Chocolate Box",
                    "Chocolate",
                    3200.0,
                    3800.0,
                    5.0,
                    34,
                    "🍫 Artisanal",
                    "assets/images/categories/chocolate.png",
                    "Handcrafted Belgian dark chocolate truffles infused with espresso, roasted hazelnut and salted caramel.",
                    true,
                    "Him"
                ),
                new Product(
                    "trend_5",
                    "Sun-Kissed Golden Lily Bouquet",
                    "Flowers",
                    4500.0,
                    5200.0,
                    4.9,
                    29,
                    "⭐ Premium",
                    "assets/images/categories/98798f917e64ce8584a08d7a1c2bcb4d1dc23682193ca890ab7133d5001722af.jpg",
                    "Bright and cheerful Asiatic yellow lilies arranged with gypsophila and fresh eucalyptus leaves.",
                    true,
                    "Friends"
                ),
                new Product(
                    "trend_6",
                    "Hugo Boss Bottled EDT & Rose Combo",
                    "Combos",
                    8900.0,
                    10500.0,
                    4.9,
                    19,
                    "👔 For Him",
                    "assets/images/categories/combos.png",
                    "Original 100ml Hugo Boss Bottled Eau de Toilette paired with a bouquet of 12 red roses and gift bag.",
                    true,
                    "Him"
                ),
                new Product(
                    "trend_7",
                    "Pink Orchid & Strawberry Gateau Combo",
                    "Combos",
                    6200.0,
                    7100.0,
                    4.8,
                    44,
                    "🌸 Celebration",
                    "assets/images/categories/e1be9239c853fb806f12da2fac77204ac28f18cca523ddb6f908869dd1d035ab.jpg",
                    "Potted exotic phalaenopsis pink orchid accompanied by a 1kg fresh strawberry whipped cream gateau.",
                    true,
                    "Her"
                ),
                new Product(
                    "trend_8",
                    "Royal Oud Luxury Fragrance Set",
                    "Perfumes",
                    6800.0,
                    7900.0,
                    5.0,
                    27,
                    "👑 Royal",
                    "assets/images/categories/perfumes.png",
                    "Oriental amber, smokey cedar and rich Cambodian agarwood perfume in crystal bottle with velvet case.",
                    true,
                    "Him"
                ),
                new Product(
                    "trend_9",
                    "Jumbo Teddy Bear & Chocolate Hamper",
                    "Combos",
                    4950.0,
                    5800.0,
                    4.7,
                    62,
                    "🧸 Cute Gift",
                    "assets/images/categories/combos.png",
                    "3-foot ultra-soft plush cream teddy bear holding a wicker basket full of imported chocolates and treats.",
                    true,
                    "Kids"
                ),
                new Product(
                    "trend_10",
                    "Dior Rouge Lipstick & Floral Box",
                    "Makeup",
                    7400.0,
                    8500.0,
                    4.9,
                    31,
                    "💄 Glamour",
                    "assets/images/categories/makeup.png",
                    "Authentic Christian Dior Rouge 999 Velvet finish lipstick nestled inside a round preserved rose keepsake box.",
                    true,
                    "Her"
                ),
                new Product(
                    "trend_11",
                    "Assorted Macarons & Pastel Hydrangea",
                    "Combos",
                    5400.0,
                    6200.0,
                    4.8,
                    39,
                    "✨ Trending",
                    "assets/images/categories/98798f917e64ce8584a08d7a1c2bcb4d1dc23682193ca890ab7133d5001722af.jpg",
                    "Box of 12 French Parisian macarons with fresh baby pink and powder blue hydrangea stem arrangement.",
                    true,
                    "Her"
                ),
                new Product(
                    "trend_12",
                    "Belgian Chocolate Truffles Tower",
                    "Chocolate",
                    3900.0,
                    4600.0,
                    4.9,
                    51,
                    "🍫 Indulgence",
                    "assets/images/categories/chocolate.png",
                    "Three-tiered gold octagonal gift box containing 36 assorted gourmet chocolates and praline delights.",
                    true,
                    "All"
                )
            );

            productRepository.saveAll(initialProducts);
            System.out.println(">>> [Pikooly Backend] Successfully seeded " + initialProducts.size() + " products into H2 database!");
        }
    }
}
