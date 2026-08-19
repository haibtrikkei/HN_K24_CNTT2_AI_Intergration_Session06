package ra.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ra.demo.service.CalculateInvoiceService;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {
    private final ChatClient chatClient;
    private final CalculateInvoiceService calculateInvoiceService;

    @PostMapping
    public String chat(@RequestParam String userMessage,
                       @RequestParam String conversationId){
        return chatClient.prompt()
                .system("""
                        Bạn là trợ lý AI, hãy tính tiền đơn hàng cho khách hàng theo các điều kiện sau:
                        
                        1. Tạo danh sách đơn hàng dựa trên thông tin khách hàng cung cấp
                        2. Tính tổng số tiền ban đầu của đơn hàng dựa vào tool calculateSubtotal
                        3. Sau khi đã có tổng số tiền ban đầu thì tính giảm giá dựa vào tool calculateDiscount
                        4. Tiếp tục tính tiền thuế dựa vào tool calculateTax
                        5. Cuối cùng tính tổng số tiền phải trả dựa vào tool calculateTotal
                        6. Chỉ tính các bước sau, sau khi đã gọi tool để tính cho các bước trước đó.
                        
                        Dữ liệu trả về theo cú pháp:
                        Tạm tính: 900.000đ
                        Giảm giá: ...
                        Thuế: ...
                        Tổng thanh toán: ...
                        
                        """)
                .user(userMessage)
                .advisors(advisorSpec -> advisorSpec.param("chat_memory_conversation_id",conversationId))
                .tools(calculateInvoiceService)
                .call()
                .content();
    }
}
