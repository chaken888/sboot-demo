package com.chaken.cache;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;


/**
 * @author he.chen@hand-china.com  2023/7/27 19:08
 */
public class CaffeineTest {

    public static void main(String[] args) throws InterruptedException {
        Map<String,String> a = new HashMap<>();
        a.put("a","a");
        Map<String,String> b = new HashMap<>();
        b.put("b","b");
        Map<String,String> c = new HashMap<>();
        c.put("b","c");
        /*CustomCacheManager.getInstance().put(a,"a11", 5, TimeUnit.SECONDS);
        CustomCacheManager.getInstance().put(b,"b11", 10, TimeUnit.SECONDS);
        CustomCacheManager.getInstance().put(c,"c11", 8, TimeUnit.SECONDS);*/

        for(int i=1;i<15;i++){
            System.out.println(CustomCacheManager.getInstance().get(a, 5, TimeUnit.SECONDS, k->"a"));
            //System.out.println(CustomCacheManager.getInstance().get(b,10, TimeUnit.SECONDS,k->"b"));
            //System.out.println(CustomCacheManager.getInstance().get(c, 8, TimeUnit.SECONDS, k->"c"));
            //System.err.println("=================================="+i);
            Thread.sleep(1000);
        }
    }
}
