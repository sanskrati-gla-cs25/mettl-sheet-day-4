import java.io.*;
import  java.util.*;
class UserMainCode{
public int nonRepeatedDigitsCount(int input1){
int s=0;
        int r=0;
        while(input1>0){
            int d=input1%10;
            int b=1<<d;
            if((s&b)==0){
            s=s|b;
            }
            else {
            r=r|b;}
            input1=input1/10;
        }
        int snr=s&(~r);
        int cnt=0;
        while(snr>0){
            cnt+=snr&1;
            snr=snr>>1;
        }
        while(snr>0){
            cnt=cnt+(snr&1);
            snr=snr>>1;
        }
        return cnt;
}}