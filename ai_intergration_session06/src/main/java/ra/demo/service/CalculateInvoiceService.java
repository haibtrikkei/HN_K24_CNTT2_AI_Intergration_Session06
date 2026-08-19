package ra.demo.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import ra.demo.dto.Item;

import java.util.List;

@Service
public class CalculateInvoiceService {
    @Tool(description = """
            Hàm tính tổng giá trị đơn hàng ban đầu
            Danh sách đơn hàng lưu trong collection items
            """)
    public double calculateSubtotal(
            @ToolParam(description = "Danh sách đơn hàng cần tính tổng giá trị")
            List<Item> items) {
        double subtotal = 0;
        for (Item item : items) {
            subtotal += item.getPrice() * item.getQuantity();
        }
        return subtotal;
    }

    @Tool(description = """
            Hàm tính giảm giá dựa vào tổng đơn hàng và loại khách hàng
            Loại khách hàng có giá trị là VIP (khách vip) hoặc NORMAL (khách thường)
            """)
    public double calculateDiscount(
            @ToolParam(description = "Tổng giá trị đơn hàng cần tính giảm giá")
            double subtotal,
            @ToolParam(description = "Loại khách hàng")
            String customerType) {
        switch (customerType) {
            case "VIP":
                return subtotal * 0.1; // VIP: 10%
            case "NORMAL":
                return subtotal * 0.05; // NORMAL: 5%
        }
        return 0;
    }

    @Tool(description = """
            Hàm tính thuế dựa trên tổng đơn hàng
            Thuế được tính là 8% trên giá trị của tổng đơn hàng
            """)
    public double calculateTax(
            @ToolParam(description = "Tổng giá trị đơn hàng")
            double amount) {
        return amount * 0.08;  //Thuế 8%
    }

    @Tool(description = """
            Hàm tính tổng số tiền phải trả cho đơn hàng
            subtotal là tổng giá trị ban đầu của đơn hàng
            discount là giá trị giảm giá
            tax là tiền thuế
            """)
    public double calculateTotal(
            @ToolParam(description = "Tổng giá trị đơn hàng ban đầu")
            double subtotal,
            @ToolParam(description = "Giá trị giảm giá")
            double discount,
            @ToolParam(description = "Tiền thuế")
            double tax) {
        return subtotal - discount + tax;
    }
}
