package com.southwind.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.southwind.common.AreaPageModel;
import com.southwind.common.Cache;
import com.southwind.common.DataView;
import com.southwind.common.ResultObj;
import com.southwind.entity.Admin;
import com.southwind.entity.Area;
import com.southwind.service.AdminService;
import com.southwind.service.AreaService;
import com.southwind.service.UserService;
import com.southwind.vo.AreaVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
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
 * @since 2024-05-07
 */
@RestController
@RequestMapping("/area")
public class AreaController {

    @Autowired
    private AreaService areaService;
    @Autowired
    private AdminService adminService;

    @GetMapping("/add")
    public ResultObj add(Area area){
        Admin admin = (Admin) Cache.map.get("user");
        area.setAid(admin.getId());
        boolean save = this.areaService.save(area);
        if(!save) return ResultObj.AREA_ADD_ERROR;
        return ResultObj.AREA_ADD_SUCCESS;
    }

    @GetMapping("/show")
    public List<Area> show(){
        return this.areaService.list();
    }

    @GetMapping("/load")
    public DataView load(AreaPageModel areaPageModel){
        QueryWrapper<Area> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank(areaPageModel.getArea()), "area", areaPageModel.getArea());
        Page<Area> page = new Page<>(areaPageModel.getPage(), areaPageModel.getLimit());
        Page<Area> resultPage = this.areaService.page(page, queryWrapper);
        List<AreaVO> list = new ArrayList<>();
        for (Area record : resultPage.getRecords()) {
            AreaVO areaVO = new AreaVO();
            BeanUtils.copyProperties(record, areaVO);
            areaVO.setAname(this.adminService.getById(record.getAid()).getUsername());
            list.add(areaVO);
        }
        return new DataView(resultPage.getTotal(), list);
    }

    @PostMapping("/update")
    public ResultObj update(@RequestBody Area area){
        boolean updateById = this.areaService.updateById(area);
        if(!updateById) return ResultObj.AREA_UPDATE_ERROR;
        return ResultObj.AREA_UPDATE_SUCCESS;
    }

    @DeleteMapping("/delete")
    public ResultObj delete(Integer id){
        boolean removeById = this.areaService.removeById(id);
        if(!removeById) return ResultObj.AREA_DELETE_ERROR;
        return ResultObj.AREA_DELETE_SUCCESS;
    }

}

