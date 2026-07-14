package com.kh.project;

import java.util.List;
import java.util.Scanner;

public class KioskMenu {
    private Scanner sc = new Scanner(System.in);
    private KioskManager m = new KioskManager();
    private String orderType = "";
    private int orderCount = 1;

    //손님 한명이 결제하면 다음 손님이 또 결제하기 위해 while 루프문 사용
    //try - catch을 쓰면서 손님이 메뉴판을 보다가 숫자 말고 글자를 입력해도 튕기지 않게 하기 위해 사용
    //switch -case문은 1~7번 상품을 고르고 8번은 장바구니 9번은 결제창으로 가게 하기 위해 사용
    public void mainMenu() {
        while(true) {
        System.out.println("\n☕어서오세요 원하시는 메뉴를 골라주세요☕\n");
        System.out.println("1. 포장 🥤 | 2. 매장에서 식사☕");
        System.out.print("선택 : ");
       
        String typeInput = sc.nextLine();
        int select = 1;
        
        
        try {
            select = Integer.parseInt(typeInput);
        } catch (NumberFormatException e) {
        	System.out.println("[오류] 1 또는 2만 입력해주세요.");
        	continue;
        }
        
        if (select == 1) {
            orderType = "포장";
            break;
        } else if (select == 2) {
            orderType = "매장 식사";
            break;
        } else {
        	System.out.println("[오류] 1번 또는 2번만 선택할 수 있습니다.");
        }
        }

        while (true) {
            System.out.println("\n=====주문창=====");
            System.out.println("1. 아메리카노 (2000원)");
            System.out.println("2. 카페라떼 (3500원)");
            System.out.println("3. 카푸치노 (4000원)");
            System.out.println("4. 바닐라라떼 (3300원)");
            System.out.println("5. 녹차라떼 (3700원)");
            System.out.println("6. 딸기케이크 (5000원)");
            System.out.println("7. 샌드위치 (5500원)");
            System.out.println("8. 장바구니 보기");
            System.out.println("9. 주문 완료(결제 및 영수증)");
            System.out.print("메뉴 선택 : ");

            String input = sc.nextLine();
            int sel;
            
            try {
            	sel = Integer.parseInt(input);
            } catch (NumberFormatException e) {
            	System.out.println("[오류] 숫자만 입력해주세요.");
            	continue;
            }

            if (sel == 9) {
              if(orderComplete()) {
                break;
            }
              continue;
            }
            
            switch (sel) {
                case 1: 
                	selectCoffee("아메리카노", 2000, true); 
                	break;
                case 2: 
                	selectCoffee("카페라떼", 3500, true); 
                	break;
                case 3: 
                	selectCoffee("카푸치노", 4000, true); 
                	break;
                case 4: 
                	selectCoffee("바닐라라떼", 3300, true); 
                	break;
                case 5: 
                	selectCoffee("녹차라떼", 3700, false); 
                	break;
                case 6: 
                	m.addCart(new Coffee("딸기케이크", 5000)); 
                	break;
                case 7: 
                	m.addCart(new Coffee("샌드위치", 5500)); 
                	break;
                case 8: 
                	cartControlMenu(); 
                	break; 
                default:
                    System.out.println("[오류] 잘못된 번호입니다. 다시 선택해주세요.");
             }
           }
        }
    //상품을 고르고 옵션을 보여주어 추가하기 위해 사용
    //isCoffee라는 변수를 사용해서 케이크나 샌드위치에는 "샷 추가"나 "연하게" 등 불 필요한 옵션이 뜨지 않게 사용
    private void selectCoffee(String name, int price, boolean isCoffee) {
        Coffee coffee = new Coffee(name, price);

        while (true) {
            System.out.println("\n[" + name + "]옵션을 선택하세요. (현재 메뉴 : " + coffee + ")");
            if (isCoffee) {
                System.out.println("1. 사이즈업(+1000원) 2. 샷 추가(+500원) 3.차갑게  4.뜨겁게 5.선택완료");
            } else {
                System.out.println("1. 사이즈업(+1000원) 2. 차갑게  3.뜨겁게 4.선택완료");
            }

            System.out.print("옵션 선택 : ");
            
            String input = sc.nextLine(); 
            int opt;
            
            try {
                opt = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[오류] 숫자만 입력해주세요.");
                continue;
            }
            
            if (isCoffee) {
                if (opt == 1) coffee.addOption("사이즈업", 1000);
                else if (opt == 2) coffee.addOption("샷 추가", 500);
                else if (opt == 3) coffee.addOption("차갑게", 0);
                else if (opt == 4) coffee.addOption("뜨겁게", 0);
                else if (opt == 5) {
                    m.addCart(coffee);
                    break;
               } else {
                    System.out.println("잘못된 번호입니다.");
               }
            } else {
                if (opt == 1) coffee.addOption("사이즈업", 1000);
                else if (opt == 2) coffee.addOption("차갑게", 0);
                else if (opt == 3) coffee.addOption("뜨겁게", 0);
                else if (opt == 4) {
                    m.addCart(coffee);
                    break;
                } else {
                    System.out.println("잘못된 번호입니다.");
                }
            }
        }
    }
    
    //장바구니 확인을 위해 삽입 : 무엇을 얼마나 담았는지 중간에 확인하기 위한 용도로 넣었다
    private void cartControlMenu() {
    	System.out.println("\n=== [ 현재 장바구니 목록 ] ===");
        List<Coffee> currentCart = m.printAll();
        
        if (currentCart.isEmpty()) {
            System.out.println("장바구니가 비어 있습니다.");
        } else {
            for (Coffee c : currentCart) {
                System.out.println("-" + c);
            }
            System.out.println("----------------------------");
            System.out.println("현재 총 금액: " + m.calculateTotal() + "원");
        }
        
        System.out.println("\n(엔터를 누르면 메인 주문창으로 돌아갑니다.)");
        sc.nextLine();
    }
    //키오스크에서 결제 후 마지막에 대기 번호표 출력과 최종 영수증 발행하기 위해 선언해보았다
    //결제 승인일때 영수증 출력하고 orderCount++로 주문 번호 1을 올려주고 m.clearCart()로 장바구니 비워준 다음 return true;선언 
    //결제 취소일때는 return false 선언 함으로서 주문창으로 돌아가 메뉴를 더 담거나 변경하기 가능
    //결론적으로 여기는 위와 같은 이유로 boolean orderComplete()로 선언했다
    
    private boolean orderComplete() {
        System.out.println("\n===== 결제 단계 =====");
        System.out.println("이용 방식 : " + orderType);
        System.out.println("총 결제 금액 : " + m.calculateTotal() + "원");
        
        System.out.print("\n결제하시겠습니까? (Y / N) : ");
        String pay = sc.nextLine(); 
        
        if (pay.equalsIgnoreCase("y")) {
            System.out.println("\n카드를 넣어주세요.");
            System.out.println("[승인 완료] 결제가 정상적으로 처리되었습니다.");
            
            System.out.print("\n영수증을 출력하시겠습니까? (Y/N) : ");
            sc.nextLine(); 
            
            System.out.println("\n===========================");
            System.out.println("         [영 수 증]       ");
            System.out.println("=============================");
            System.out.println("주문 번호 : [" + orderCount + "번]");
            System.out.println("이용 방식 : " + orderType);
            System.lineSeparator();
            System.out.println("         [주문 내역]       ");
        
            List<Coffee> finalCart = m.printAll();
            for (Coffee c : finalCart) {
                System.out.println(" - " + c);
            }
            System.out.println("-----------------------------");
            System.out.println("총 결제 금액 : " + m.calculateTotal() + "원");
            System.out.println("==========================");
            System.out.println("영수증과 카드를 챙겨주세요\n");
            
            orderCount++; 
            m.clearCart();
            return true; 
            
        } else {
            System.out.println("\n 결제가 취소되었습니다. 주문창으로 돌아갑니다.");
            return false; 
        }
    }
}