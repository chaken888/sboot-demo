package com.chaken.test;

import java.util.Arrays;

/**
 * @author he.chen@hand-china.com  2023/7/25 13:40
 */
public class Test {

    //不记录
    //记录基础信息及请求响应报文
    //仅记录基础信息
    //仅记录平台报文
    //仅记录第三方报文
    //仅记录其他日志信息

    public static int A = 0;        // 00000
    public static int B = 1;        // 00001
    public static int C = 2;        // 00010
    public static int D = 4;        // 00100
    public static int E = 8;        // 01000
    public static int F = 16;       // 10000

    public static void main(String[] args){


        int all = B|E|A|C|D|E|F;
        System.out.println(all);
        System.out.println(all & 16);
    }
}
