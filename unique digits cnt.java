import java.io.*;
import  java.util.*;
class UserMainCode{
public int uniqueDigitsCount(int input1){
int m=0;
        int cnt=0;
        while(input1>0){
            int d=input1%10;
            int b=1<<d;
            if((m&b)==0){
            m=m|b;
            cnt++;}
            input1=input1/10;
        }
        return cnt;
}}