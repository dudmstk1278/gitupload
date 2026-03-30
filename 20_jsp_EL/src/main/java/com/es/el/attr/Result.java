package com.es.el.attr;

// java bean
// VO, DTO, POJO

/*

DTO (Data Transfer Object): 데이터를 전송(Transfer)하기 위한 객체라는 뜻으로, 
컨트롤러-모델-뷰 사이에서 데이터를 나를 때 씁니다. (가장 많이 쓰이는 용어입니다.)

VO (Value Object): 값 그 자체를 표현하는 객체입니다.

Java Bean: 자바에서 정한 '데이터 객체의 표준 규약'입니다. 
(기본 생성자가 있어야 하고, 필드는 private, 접근은 getter/setter로 해야 한다는 규칙)  
 
*/

public class Result {
	// 필드, 속성, 멘버변수, 인스턴스변수
		// 결과에서 뭘 쓸지 생각하기
		private int price;
		private int money;
		private int ex;
		private String say;
		
// 필드를 private으로 닫아두었으니, 합법적으로 데이터를 넣고 뺄 수 있는 '안전한 출입구'가 필요합니다. 
//		그게 바로 public으로 열려있는 Getter와 Setter입니다.		
		public int getPrice() {
			return price;
		}
		public void setPrice(int price) {
			this.price = price;
		}
		public int getMoney() {
			return money;
		}
		public void setMoney(int money) {
			this.money = money;
		}
		public int getEx() {
			return ex;
		}
		public void setEx(int ex) {
			this.ex = ex;
		}
		public String getSay() {
			return say;
		}
		public void setSay(String say) {
			this.say = say;
		}
		
/*
	Getter (get~): 안에 들어있는 데이터를 꺼내볼 때 씁니다.
	Setter (set~): 안에 새로운 데이터를 집어넣을 때 씁니다.
	
  */
		
		
		
		// 생성자 : 객체 초기화 및 값 세팅
		public Result() {
			// 자동완성 맨 처음
		}
		public Result(int price, int money, int ex, String say) {
			// 오른쪽 - source 
			super();	// 부모 클래스의 기본 세팅부터 먼저 끝내라
			this.price = price;
			this.money = money;
			this.ex = ex;
			this.say = say;
			//Result 안에 마련된 내 전용 보관함(멤버 변수, 필드)	 =	Model 클래스에서 생성자의 괄호를 타고 들어온 데이터
			// 밖에서 전달받은 money를, 내 보관함 this.money에 넣어라 라는 의미
		}
		
		
		
		
		

}
