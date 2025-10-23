
public class ClubMember {
	
	String name;
	int money;
	
	static String clubName = "情報システム研究会";
	static int clubFund = 0;
	static int memberCount = 0;
	
	ClubMember(String n, int m){
		name = n;
		money = m;
		memberCount++;
	}
	
	void showInfo(){
		System.out.println(name + "さんの残高:"  +  money + "円");
	}
	
	void payClubFee(int amount) {
		if(money >= amount) {
			money -= amount;
			clubFund += amount;
			System.out.println(name + "さんが部費" + amount + "円を支払いました。");
		}else {
			System.out.println(name + "さんはお金が足りません！");
		}	
	}
	
	static void showClubInfo() {
		
		System.out.println("【" + clubName + "】");
		System.out.println("部員数:" + memberCount +"人");
		System.out.println("部費残高:" + clubFund +"円");
		
	}
	
	static void setClubName(String newName) {
		clubName = newName;
		System.out.println("部活名を「" + newName + "」に変更しました。");
	}
}