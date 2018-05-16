package com.our.god.service.impl;

import com.our.god.dao.AddressMapper;
import com.our.god.model.Address;
import com.our.god.service.AddressService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AddressServiceImpl implements AddressService {
    @Resource
    private AddressMapper mapper;

    @Override
    public Map<String, String> insertSelective(String roomId, String detials, String isType, String name, String phone, String token) {
        Map<String, String> map = new HashMap<>();
        Address record = new Address();
        record.setAddrId(Utils.getUUID());
        record.setRoom(roomId);
        record.setDetials(detials);
        record.setIsdefault(isType);
        record.setUid(JwtUtil.getId(token));
        record.setPname(name);
        record.setPphone(phone);
        int n = mapper.insertSelective(record);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "添加收货地址成功");
            map.put("id", record.getAddrId());
        } else {
            map.put("flag", "0");
            map.put("msg", "添加收货地址失败");
        }
        return map;
    }

    @Override
    public Map<String, String> updateData(String addrid, String roomId, String detials, String name, String phone, String token) {
        Map<String, String> map = new HashMap<>();
        Address record = new Address();
        record.setAddrId(addrid);
        record.setRoom(roomId);
        record.setDetials(detials);

        record.setPname(name);
        record.setPphone(phone);
        int n = mapper.updateByPrimaryKeySelective(record);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "收货地址修改成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "收货地址修改失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> setDefaultAddress(String addrId, String token) {
        Map<String, Object> map = new HashMap<>();
        List<Address> list = mapper.selectByUidList(JwtUtil.getId(token));
        for (int i = 0; i < list.size(); i++) {
            if (addrId.equals(list.get(i).getAddrId())) {
                list.get(i).setIsdefault("1");
            } else {
                list.get(i).setIsdefault("0");
            }
        }
        int n = mapper.setDefaultAddress(list);
        if (n > 0) {
            List<Map<String, String>> list1 = mapper.selectByUid(JwtUtil.getId(token));
            map.put("flag", "1");
            map.put("msg", "默认地址设置成功");
            map.put("data", list1);
        } else {
            map.put("flag", "0");
            map.put("msg", "默认地址设置失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> selectByUid(String token) {
        Map<String, Object> map = new HashMap<>();
        List<Map<String, String>> list = mapper.selectByUid(JwtUtil.getId(token));
        map.put("flag", "1");
        map.put("msg", "查询成功");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, String> deleteByAddrId(String addrId, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.deleteByPrimaryKey(addrId);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "删除成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "删除失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> selectDefaultByUid(String token) {
        Map<String, Object> map = new HashMap<>();
        Map<String, String> map1 = mapper.selectDefaultAddress(JwtUtil.getId(token));
        map.put("flag", "1");
        map.put("msg", "查询成功");
        map.put("data", map1);
        return map;
    }
}
