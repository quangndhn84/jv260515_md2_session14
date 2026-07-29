package session13.ra.business;

import session13.ra.entity.Product;
import session13.ra.presentation.ProductManagement;

import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class ProductBusiness {
    //Nghiệp vụ thêm sản phẩm
    public static void addProduct(Scanner scanner) {
        //1. Nhập thông tin sản
        Product productNew = new Product();
        productNew.inputData(scanner);
        //2. add vào listProducts
        ProductManagement.listProducts.add(productNew);
    }

    //Nghiệp vụ hiển thị danh sách sản phẩm
    public static void showListProducts() {
        for (Product product : ProductManagement.listProducts) {
            System.out.println(product);
        }
    }

    //Nghiệp vụ cập nhật sản phẩm
    public static void updateProduct(Scanner scanner) {
        System.out.println("Nhập vào mã sản phẩm cần cập nhật:");
        int productId = Integer.parseInt(scanner.nextLine());
        int indexUpdate = getIndexById(productId);
        if (indexUpdate == -1) {
            System.err.println("Mã sản phẩm không tồn tại");
            return;
        }
        //Thực hiện cập nhật sản phẩm
        boolean isNotExist = true;
        Product product = new Product();
        do {
            System.out.println("1. Cập nhật tên sản phẩm");
            System.out.println("2. Cập nhật giá sản phẩm");
            System.out.println("3. Cập nhật danh mục");
            System.out.println("4. Cập nhật số lượng tồn kho");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    //Về nhà cải tiến phương thức inputProductName để có thể sử dụng cho cả add và update
                    ProductManagement.listProducts.get(indexUpdate).setProductName(scanner.nextLine());
                    break;
                case 2:
                    //product.inputPrice(scanner): trả ra giá trị giá mới cập nhật (newPrice)
                    //ProductManagement.listProducts.get(indexUpdate).setPrice(newPrice): đè giá trị vào phần từ cần cập nhật
                    ProductManagement.listProducts.get(indexUpdate).setPrice(product.inputPrice(scanner));
                    break;
                case 3:
                    ProductManagement.listProducts.get(indexUpdate).setCategory(product.inputCategory(scanner));
                    break;
                case 4:
                    ProductManagement.listProducts.get(indexUpdate).setQuantity(product.inputQuantity(scanner));
                    break;
                case 5:
                    isNotExist = false;
                    break;
                default:
                    System.err.println("Vui lòng chọn từ 1-5");
            }
        } while (isNotExist);
    }

    public static int getIndexById(int productId) {
        for (int i = 0; i < ProductManagement.listProducts.size(); i++) {
            if (ProductManagement.listProducts.get(i).getProductId() == productId) {
                return i;
            }
        }
        return -1;
    }

    //Nghiệp vụ xóa sản phẩm theo mã sản phẩm
    public static void deleteProduct(Scanner scanner) {
        System.out.println("Nhập vào mã sản phẩm cần xóa:");
        int productId = Integer.parseInt(scanner.nextLine());
        int indexDelete = getIndexById(productId);
        if (indexDelete == -1) {
            System.err.println("Mã sản phẩm không tồn tại");
            return;
        }
        ProductManagement.listProducts.remove(indexDelete);
    }

    //Nghiệp vụ tìm kiếm sản phẩm theo tên
    public static void searchProductByName(Scanner scanner) {
        System.out.println("Nhập vào tên sản phẩm cần tìm:");
        String productName = scanner.nextLine();
        int cntProduct = 0;
        for (Product product : ProductManagement.listProducts) {
            if (product.getProductName().toLowerCase().contains(productName.toLowerCase())) {
                System.out.println(product);
                cntProduct++;
            }
        }
        System.out.printf("Tìm thấy %d sản phẩm", cntProduct);
    }

    //Nghiệp vụ sắp xếp sản phẩm theo gía tăng dần
    public static void sortProductByPriceASC() {
        Collections.sort(ProductManagement.listProducts, new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Float.compare(o1.getPrice(), o2.getPrice());
            }
        });
    }

    //Nghiệp vụ sắp xếp sản phẩm theo số lượng tồn kho giảm dần
    public static void sortProductByQuantityDESC() {
        Collections.sort(ProductManagement.listProducts, new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
//                Integer.compare(o2.getQuantity(), o1.getQuantity());
                return o2.getQuantity() - o1.getQuantity();
            }
        });
    }
}
