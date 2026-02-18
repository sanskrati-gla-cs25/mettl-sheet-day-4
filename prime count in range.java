import java.io.*;
import  java.util.*;
class UserMainCode{
public int countPrimesInRange(int input1,int input2){
int primecnt=0;
        int cnt=0;
        for(int i=input1;i<=input2;i++){
            cnt=0;
            for(int j=1;j<=i;j++){
                if(i%j==0)
                cnt++;
            }
            if(cnt==2)
            primecnt++;
        }
        return primecnt;
}}