package hypercell.intern.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Entity
//@Table(name = "orders_products")
//@Data
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//@IdClass(OrdersProducts.Pk.class)
//public class OrdersProducts {
//    @Id
//    private Long productId;
//    @Id
//    private Long orderId;
//
//    static class Pk {
//        private Long productId;
//        private Long orderId;
//    }
//}

@Entity
@Table(name = "orders_products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdersProducts {
    @EmbeddedId
    private Pk id;

    @Embeddable
    static class Pk {
        private Long productId;
        private Long orderId;
    }
}
