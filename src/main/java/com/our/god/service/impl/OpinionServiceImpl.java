package com.our.god.service.impl;

import com.our.god.dao.OpinionMapper;
import com.our.god.model.Opinion;
import com.our.god.service.OpinionService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OpinionServiceImpl implements OpinionService {

    @Resource
    private OpinionMapper mapper;

    @Override
    public Map<String, String> insert(String opinion, String ophone, String oname, String token) {
        Map<String, String> map = new HashMap<>();
        Opinion opinion1 = new Opinion(Utils.getUUID(), opinion, ophone, oname, Utils.getTime());
        int n = mapper.insertSelective(opinion1);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "我们已收到您的建议");
        } else {
            map.put("flag", "0");
            map.put("msg", "提交失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> select(String token) {
        Map<String, Object> map = new HashMap<>();
        List<Opinion> list = mapper.select();
        map.put("flag", "1");
        map.put("msg", "我们已收到您的建议");
        map.put("list", list);
        return map;
    }
}
