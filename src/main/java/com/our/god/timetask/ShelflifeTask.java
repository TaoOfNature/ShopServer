package com.our.god.timetask;

import com.our.god.dao.GoodsLifeMapper;
import com.our.god.dao.OrdersMapper;
import com.our.god.dao.ShopsMapper;
import com.our.god.model.GoodsLife;
import com.our.god.model.Orders;
import com.our.god.model.Shops;
import com.our.god.utils.Utils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Component
public class ShelflifeTask {

    @Resource
    private OrdersMapper ordersMapper;

    @Resource
    private ShopsMapper shopsMapper;

    @Resource
    private GoodsLifeMapper goodsLifeMapper;


    /**
     * cron表达式：* * * * * *（共6位，使用空格隔开，具体如下） cron表达式：*(秒0-59) *(分钟0-59) *(小时0-23)
     * *(日期1-31) *(月份1-12或是JAN-DEC) *(星期1-7或是SUN-SAT) 注意： 30 * * * * *
     * 表示每分钟的第30秒执行，而（*斜杠30）表示每30秒执行
     * "0 0 9 ? * *" 每天上午9:00触发
     */
    @Scheduled(cron = "0 0 9 ? * *")
    public void checkGoodsLife() {
        List<Shops> list = shopsMapper.select();
        if (list.size() > 0) {
            List<String> ids = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                List<GoodsLife> goodsLives = goodsLifeMapper.selectByShopId(list.get(i).getShopId());
                for (int j = 0; j < goodsLives.size(); j++) {
                    if (Utils.isExpired(goodsLives.get(j).getEndTime(), 0)) {
                        ids.add(list.get(i).getShopId());
                        break;
                    }
                }
            }
            //TODO 过期处理
        }
    }

    @Scheduled(cron = "0 0/1 * * * *")
    public void checkOrder() {
        List<Orders> list = ordersMapper.selectNoPayOrder();
        if (list != null && list.size() > 0) {
            List<String> oids = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                if (Utils.isExpired(list.get(i).getOrderTime())) {
                    String oid = list.get(i).getOrderId();
                    oids.add(oid);
                }
            }
            if (oids.size() > 0) {
                ordersMapper.cancelOrderList(oids);
            }
        }
    }
}
