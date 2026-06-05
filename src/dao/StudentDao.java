package dao;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

import dto.StudentDto;

// Data Access Object
public class StudentDao {
	
	Scanner sc = new Scanner(System.in);

	private StudentDto students[] = {  // dummy data
		new StudentDto("홍길동", 24, 172.1, 90, 80, 85),
		new StudentDto("성춘향", 15, 154.3, 100, 90, 95),
		new StudentDto("일지매", 22, 180.2, 85, 75, 90),
	};
	private int count;
	
	public StudentDao() {
		//students = new StudentDto[10];
		count = 3 ;
	}
	
	public void insert() {
		System.out.println("학생정보 추가 >>");
		
		System.out.print("이름 = ");
		String name = sc.next();
		
		System.out.print("나이 = ");
		int age = sc.nextInt();
		
		System.out.print("키 = ");
		double height = sc.nextDouble();
		
		System.out.print("국어 = ");
		int kor = sc.nextInt();
		
		System.out.print("영어 = ");
		int eng = sc.nextInt();
		
		System.out.print("수학 = ");
		int math = sc.nextInt();
		
		students[count] = new StudentDto(name, age, height, kor, eng, math);
		count++;
	}
	public void delete() {	// 이름 -> "", 나이 -> 0
		System.out.print("삭제할 학생 이름 입력 = ");
		String name = sc.next();
		for (int i = 0; i < count; i++) {
			if(students[i].getName().equals(name)) {
				students[i].setName("");
				students[i].setAge(0);
				System.out.println("삭제되었습니다.");
			}
		}
	}
	public void select() {	// 이름 -> 출력
		System.out.print("학생 이름 입력 = ");
		String name = sc.next();
		int  index = -1;
		for (int i = 0; i < count; i++) {
			if(students[i].getName().equals(name)) {
				index = i;
				break;
			}
		}
		if(index == -1) {
			System.out.println("잘못입력하셨습니다.");
		}else {
			System.out.println(students[index].toString());
		}
	}
	public void update() {	// 이름 -> 수정: 국어, 수학, 영어
		System.out.print("수정할 학생 이름 입력 = ");
		String name = sc.next();
		for (int i = 0; i < count; i++) {
			if(students[i].getName().equals(name)) {
				System.out.print("수정할 국어 점수 = ");
				int kor = sc.nextInt();
				System.out.print("수정할 영어 점수 = ");
				int eng = sc.nextInt();
				System.out.print("수정할 수학 점수 = ");
				int math = sc.nextInt();
				
				students[i].setKor(kor);
				students[i].setEng(eng);
				students[i].setMath(math);
				
				System.out.println("수정 되었습니다.");
				System.out.println(students[i].toString());
			}
		}
	}
	
	public void allprint() {
		for (StudentDto dto : students) {
			if(dto != null && !dto.getName().equals("")) {
				System.out.println(dto.toString());
			}
		}
	}
	
	public void Rank() {
		Scanner sc = new Scanner(System.in);
		System.out.print("과목 입력 = ");
		String cla = sc.next();
		
		int maxScore = -1;	// 최고점수
		int maxIndex = -1;	// 학생
		int Score = -1;
		for (int j = 0; j < count; j++) {
		if(cla.equals("국어")) {
			Score = students[j].getKor();
		}
		else if(cla.equals("영어")) {
			Score = students[j].getEng();
		}
		else if(cla.equals("수학")) {
			Score = students[j].getMath();
		}
			
		if(Score > maxScore) {
			maxScore = Score;
			maxIndex = j;
		}
	}
		System.out.println("최고 득점자 : " + students[maxIndex].getName()+ "/ 최고 점수 : " + maxScore);
	}
	
	public void Average() {
		System.out.println("학생 점수 총점과 평균을 출력합니다.");
		for (int i = 0; i < students.length; i++) {
			int sum = students[i].getKor() + students[i].getEng() + students[i].getMath();
			double avg = Math.round((double)sum / 3) *10 /100;
			System.out.println(students[i].getName() + " > 총점 : " + sum + " 평균 : " + avg);
			
		}
		
	}
}