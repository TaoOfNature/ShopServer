package com.our.god.service.impl;

import com.our.god.dao.PartnerMapper;
import com.our.god.model.Partner;
import com.our.god.service.PartnerService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PartnerServiceImpl implements PartnerService {

    @Resource
    private PartnerMapper mapper;

    @Override
    public Map<String, String> deleteByPrimaryKey(String partnerId, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.deleteByPrimaryKey(partnerId);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "删除成功" : "删除失败");
        return map;
    }

    @Override
    public Map<String, String> insert(String pname, String pphone, String sid, String onduty, String token) {
        Map<String, String> map = new HashMap<>();
        Partner partner = new Partner();
        partner.setPartnerId(Utils.getUUID());
        partner.setPname(pname);
        partner.setPphone(pphone);
        partner.setSid(sid);
        partner.setOnduty(onduty);
        int n = mapper.insert(partner);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "添加成功" : "添加失败");
        return map;
    }

    @Override
    public Map<String, Object> selectByShopId(String sid, String token) {
        Map<String, Object> map = new HashMap<>();
        List<Partner> list = mapper.selectByShopId(sid);
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, String> updateByPrimaryKey(String partnerId, String pname, String pphone, String onduty, String token) {
        Map<String, String> map = new HashMap<>();
        Partner partner = new Partner();
        partner.setPartnerId(partnerId);
        partner.setPname(pname);
        partner.setPphone(pphone);
        partner.setOnduty(onduty);
        int n = mapper.updateByPrimaryKey(partner);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "修改成功" : "修改失败");
        return map;
    }

}
