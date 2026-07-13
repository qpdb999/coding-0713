//전에 배웠던 배열 , Scanner복습 
//새롭게 배우는 HashMap 예습

import java.util.HashMap;
import java.util.Scanner;

public class code7{
    public static void main(String[] args){
        /* 
        String[] students = {"철수", "영희", "민수", "수진"};

        //배열의 마지막 학생 출력
        //힌트: 배열의 길이
        System.out.println("배열의 길이: " + students.length);
        System.out.println("마지막 학생: " + students[students.length-1]);

        //배열 거꾸로 출력
        for(int i = students.length-1; i >= 0; i--){
            System.out.println(students[i]);
        }

        //학생 이름 입력받기
        Scanner sc = new Scanner(System.in);
        String[] stu = new String[3];

        for(int i=0; i<stu.length; i++){
            System.out.print((i+1)+ "번째 학생: ");
            stu[i] = sc.nextLine();
        }
        

        //학생 명단
        System.out.println("====학생명단====");

        for(int i=0; i<stu.length; i++){
            System.out.println((i+1)+ "." + stu[i]);
        }
            */
        HsahMap<String , integer> score = new HsahMap<>();

        score.put("철수",90);
        score.put("영희",85);
        score.put("민수",78);

        System.out.println("철수의 점수: " + score.get("철수"));

        score.put("철수", 95);                                           //ArrayList은 set을 사용 하지만 HashMap은 다르게 put사용
        System.out.println("수정된 철수의 점수: " + score.get("철수"));

        if(score.containsKey("수진")){                  //{containsKey}try와 catch와 비슷하다 get를 쓰면 바로 에러가 나기에 일단 시도해 보는 코드
            System.out.println("수진이 있습니다");  
        }else{
            System.out.println("수진이 명단에 없습니다");
        }

        for(String name : score.KeySet()){
            System.out.println(name + ":" + score.get(name));
        }
        

        System.out.println("총 학생 수: " + score.size());




    }
}