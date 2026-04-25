package com.chaken.controller;

import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author he.chen@hand-china.com  2023/7/12 17:04
 */
@RestController
public class HelloController {

    @GetMapping("/hello")
    public Object hello(){
        String msg = "{\"code\":\"200\",\"day\":\"07/ 12\",\"result\":[{\"date\":\"-102年07月12日\",\"title\":\"罗马共和国军事统帅盖盖乌斯·尤利乌斯·恺撒大帝诞生\"},{\"date\":\"208年07月12日\",\"title\":\"赤壁之战爆发\"},{\"date\":\"1536年07月12日\",\"title\":\"西欧人文主义者伊拉斯谟逝世\"},{\"date\":\"1804年07月12日\",\"title\":\"美国开国元勋亚历山大·汉密尔顿逝世\"},{\"date\":\"1817年07月12日\",\"title\":\"美国作家亨利·戴维·梭罗诞生\"},{\"date\":\"1854年07月12日\",\"title\":\"科达照相机发明者乔治·伊士曼出生\"},{\"date\":\"1884年07月12日\",\"title\":\"意大利画家莫迪利阿尼诞辰\"},{\"date\":\"1904年07月12日\",\"title\":\"智利诗人聂鲁达诞辰\"},{\"date\":\"1913年07月12日\",\"title\":\"孙中山讨伐袁世凯发动“二次革命”\"},{\"date\":\"1917年07月12日\",\"title\":\"溥仪复辟帝制结束\"},{\"date\":\"1940年07月12日\",\"title\":\"英国在阿尔及利亚歼灭法国舰队\"},{\"date\":\"1979年07月12日\",\"title\":\"吉尔伯特群岛脱离英国统治而独立\"},{\"date\":\"1991年07月12日\",\"title\":\"《撒旦诗篇》日文版译者五十岚一逝世\"},{\"date\":\"2004年07月12日\",\"title\":\"中国著名的相声表演艺术家郭全宝逝世\"}]}";
        return JSONObject.parseObject(msg, Map.class);
    }
}
