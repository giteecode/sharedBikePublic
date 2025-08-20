package com.southwind.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.southwind.common.Cache;
import com.southwind.common.DataView;
import com.southwind.common.FaultPageModel;
import com.southwind.common.RecordPageModel;
import com.southwind.common.ResultObj;
import com.southwind.entity.Area;
import com.southwind.entity.Bike;
import com.southwind.entity.Fault;
import com.southwind.entity.Operate;
import com.southwind.entity.Record;
import com.southwind.entity.User;
import com.southwind.mapper.AreaMapper;
import com.southwind.mapper.BikeMapper;
import com.southwind.mapper.OperateMapper;
import com.southwind.mapper.UserMapper;
import com.southwind.service.RecordService;
import com.southwind.vo.RecordVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author admin
 * @since 2024-05-16
 */
@RestController
@RequestMapping("/record")
public class RecordController {

    @Autowired
    private RecordService recordService;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private BikeMapper bikeMapper;
    @Autowired
    private OperateMapper operateMapper;
    @Autowired
    private AreaMapper areaMapper;

    @GetMapping("/list")
    public List<Record> list(){
        User user = (User) Cache.map.get("user");
        QueryWrapper<Record> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid",user.getId());
        return this.recordService.list(queryWrapper);
    }

    @GetMapping("/listPage")
    public DataView listPage(RecordPageModel recordPageModel){
        QueryWrapper<Record> queryWrapper = new QueryWrapper<>();
        Object o = Cache.map.get("user");
        JSONObject jsonObject = JSONUtil.parseObj(o);
        if(!jsonObject.containsKey("type")){
            queryWrapper.eq("uid", jsonObject.get("id"));
        }
        Page<Record> page = new Page<>(recordPageModel.getPage(), recordPageModel.getLimit());
        Page<Record> resultPage = this.recordService.page(page,queryWrapper);
        List<RecordVO> list = new ArrayList<>();
        for (Record record : resultPage.getRecords()) {
            RecordVO recordVO = new RecordVO();
            BeanUtils.copyProperties(record, recordVO);
            recordVO.setNumber(this.bikeMapper.getNumberById(record.getBid()));
            recordVO.setUsername(this.userMapper.getUserNameById(record.getUid()));
            list.add(recordVO);
        }
        return new DataView(resultPage.getTotal(), list);
    }

    @PostMapping("/add")
    public ResultObj add(@RequestBody Record record){
        User user = (User) Cache.map.get("user");
        record.setUid(user.getId());
        boolean save = this.recordService.save(record);
        if(!save) {
            return ResultObj.FAULT_ADD_ERROR;
        }
        return ResultObj.FAULT_ADD_SUCCESS;
    }

    @PostMapping("/update")
    public ResultObj update(@RequestBody Record record){
        Record byId = recordService.getById(record.getId());
        boolean updateById = this.recordService.updateById(record);
        Operate operate = new Operate();
        operate.setBid(record.getBid());
        operate.setUid(byId.getUid());
        long time = record.getUpdateTime().getTime() - byId.getCreateTime().getTime();
        int time2 = (int) (time / (3600 * 1000)) + 1;
        long l = time % ((3600 * 1000));
        if(l == 0L){
            time2 = (int) (time / (3600 * 1000));
        }
        operate.setTime(time2);
        if(!updateById) {
            return ResultObj.BIKE_UPDATE_ERROR;
        }
        String date = DateUtil.format(byId.getCreateTime(), "yyyy-MM-dd");
        operate.setDate(date);
        Bike bike = bikeMapper.selectById(record.getBid());
        Area area = areaMapper.selectById(bike.getAid());
        Integer amount = time2 * area.getPrice();
        operate.setAmount(amount);
        operateMapper.insert(operate);
        return ResultObj.BIKE_UPDATE_SUCCESS;
    }

}

