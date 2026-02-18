import java.io.*;
import  java.util.*;
class UserMainCode{
public int allDigitsCount(int input1){
int cnt=0;
        while(input1!=0){
            cnt++;
            input1=input1/10;
        }
        return cnt;
}}