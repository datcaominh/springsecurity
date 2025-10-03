5 @Data
6 @AllArgsConstructor
7 @NoArgsConstructor
8 @Entity
9 @Table(name = "Products")
10 public class Product {
11 @Id
12 @GeneratedValue(strategy = GenerationType.IDENTITY)
13 private Long id;
14 @Column(columnDefinition = "nvarchar(255)")
15 private String name;
16 @Column(columnDefinition = "nvarchar(255)")
17 private String brand;
18 @Column(columnDefinition = "nvarchar(255)")
19 private String madein;
20 private float price;
21 
22 }