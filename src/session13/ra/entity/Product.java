package session13.ra.entity;

import session13.ra.presentation.ProductManagement;

import java.util.Scanner;

public class Product {
    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
    }

    public Product(int productId, String productName, float price, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void inputData(Scanner scanner) {
        this.productId = generateIdIdentity();
        this.productName = inputProductName(scanner);
        this.price = inputPrice(scanner);
        this.category = inputCategory(scanner);
        this.quantity = inputQuantity(scanner);
    }

    public int generateIdIdentity() {
        if (ProductManagement.listProducts.isEmpty()) {
            return 1;
        }
        //Trả về mã lớn nhất + 1
        int maxId = ProductManagement.listProducts.get(0).getProductId();
        for (int i = 1; i < ProductManagement.listProducts.size(); i++) {
            if (maxId < ProductManagement.listProducts.get(i).getProductId()) {
                maxId = ProductManagement.listProducts.get(i).getProductId();
            }
        }
        return maxId + 1;
    }

    public String inputProductName(Scanner scanner) {
        System.out.println("Nhập vào tên sản phẩm:");
        do {
            String productName = scanner.nextLine();
            if (productName.length() >= 10 && productName.length() <= 50) {
                //Kiểm tra có trùng hay không
                boolean isExist = false;
                for (Product product : ProductManagement.listProducts) {
                    if (product.getProductName().equals(productName)) {
                        isExist = true;
                        break;
                    }
                }
                if (!isExist) {
                    return productName;
                }
                System.err.println("Tên sản phẩm đã tồn tại, vui lòng nhập lại");
            } else {
                System.err.println("Tên danh mục phải có độ dài từ 10-50 ký tự, vui lòng nhập lại");
            }
        } while (true);
    }

    public float inputPrice(Scanner scanner) {
        System.out.println("Nhập vào giá sản phẩm:");
        do {
            if (scanner.hasNextFloat()) {
                float price = scanner.nextFloat();
                scanner.nextLine();
                if (price > 0) {
                    return price;
                }
                System.err.println("Giá sản phẩm phải lớn hơn 0, vui lòng nhập lại");
            } else {
                System.err.println("Giá sản phẩm phải là số thực, vui lòng nhập lại");
            }
        } while (true);
    }

    public String inputCategory(Scanner scanner) {
        System.out.println("Nhập vào tên danh mục sản phẩm:");
        do {
            String category = scanner.nextLine();
            if (category.length() <= 200) {
                return category;
            }
            System.err.println("Tên danh mục tối đa 200 ký tự, vui lòng nhập lại");
        } while (true);
    }

    public int inputQuantity(Scanner scanner) {
        System.out.println("Nhập vào số lượng tồn kho: ");
        do {
            if (scanner.hasNextInt()) {
                int quantity = scanner.nextInt();
                scanner.nextLine();
                if (quantity >= 0) {
                    return quantity;
                }
                System.err.println("Số lượng tồn kho phải lớn hơn hoặc bằng 0, vui lòng nhập lại");
            }
        } while (true);
    }

    @Override
    public String toString() {
        return String.format("Mã SP: %d - Tên SP: %s - Giá: %.1f - Danh mục: %s - Số lượng tồn kho: %d",
                this.productId, this.productName, this.price, this.category, this.quantity);
    }
}
