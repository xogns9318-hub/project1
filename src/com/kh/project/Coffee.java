package com.kh.project;

import java.util.Objects;

public class Coffee {
    private String name;
    private int price;
    private String option = "";
    private int quantity = 1; 

    public Coffee() {
        super();
    }

    public Coffee(String name, int price) {
        super();
        this.name = name;
        this.price = price;
    }
    //getter, setter는   private와 한 세트 외부로부터 숨긴것을 안전하게 허락받아 가져오기 위해 쓰는 것
    //데이터를 읽고 쓸 수 있게 보호하는 코드
    //price와 option, quantity은 변경이 되지만 커피 이름은 옵션 수량을 아무리 변경해도 아메리카노라는 이름에서 
    // 변경되지 않아 setName선언 x

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    //커피 옵션 필수 추가 기능 "샷 추가" "사이즈업" 등을 위해 옵션 추가 코드 첨가
    public void addOption(String newOption, int addedPrice) {
        if (this.option.isEmpty()) {
            this.option = newOption;
        } else {
            this.option += "," + newOption; 
        } 
        this.price += addedPrice;
    }
     //욤료 하나일땐 1개라고 표시 안되고 2개이상 담길때부터 2개,3개라는 글자가 나타나도록 삼항연산자 사용
    @Override
    public String toString() {
        String qtyStr = (quantity > 1) ? " " + quantity + "개" : "";
        if (option.isEmpty()) {
            return name + "(" + price + "원)" + qtyStr;
        }
        return name + "[" + option + "] (" + price + "원)" + qtyStr;
    }
     //hashCode는 빠른 비교 equals는 장바구니에 담긴 음료와 새로 담을 음료의 이름과 옵션이 일치하는지 비교해주기 위해 사용
    @Override
    public int hashCode() {
        return Objects.hash(name, option);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof Coffee) {
            Coffee c = (Coffee) obj;
            return Objects.equals(this.name, c.getName()) && Objects.equals(this.option, c.getOption());
        }
        return false;
    }
}