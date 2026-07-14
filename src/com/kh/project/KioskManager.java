package com.kh.project;

import java.util.ArrayList;
import java.util.List;

public class KioskManager {
	//주문창에서 고른 상품들을 담아둘 장바구니 공간 필요하여 선언
    private List<Coffee> cart = new ArrayList<>();
    
    // 장바구니에 추가 (중복 상품 수량 누적)
    //이름과 옵션이 똑같은 걸 발견하면 새로 등록하지 않고 수량만 +1 해준 뒤 리턴으로 탈출.
    public void addCart(Coffee coffee) {
        for (Coffee c : cart) {
            if (c.equals(coffee)) {
                c.setQuantity(c.getQuantity() + 1);
                System.out.println(c.getName() + "의 수량이 추가되었습니다. (현재 " + c.getQuantity() + "개)");
                return;
            }
        }
    //수량 누적 알고리즘
        cart.add(coffee);
        System.out.println("장바구니에 추가되었습니다: " + coffee.getName());
    }
    //보관 중인 바구니 리스트 그대로 꺼내서 전달해 주기 위해 사용.
    public List<Coffee> printAll() {
        return cart;
    }
    
    
    // 총 금액 계산 (오타 수정 및 수량 반영)
    //손님이 총 얼마나 내야 하는지 계산하기 위해 사용
    public int calculateTotal() {
        int total = 0;
        for (Coffee c : cart) {
            total += (c.getPrice() * c.getQuantity()); // 가격 * 수량
        }
        return total;
    }
    //결제까지 하고 나서 결제내역 남기지 않기 위해 사용
    public void clearCart() {
        cart.clear();
    }
}