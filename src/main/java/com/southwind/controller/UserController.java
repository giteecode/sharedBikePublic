package com.southwind.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.southwind.common.UserPageModel;
import com.southwind.common.Cache;
import com.southwind.common.DataView;
import com.southwind.common.ResultObj;
import com.southwind.entity.MenuAuthority;
import com.southwind.entity.User;
import com.southwind.mapper.UserMapper;
import com.southwind.service.MenuAuthorityService;
import com.southwind.service.UserService;
import com.southwind.vo.EchartsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author admin
 * @since 2024-05-07
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserService userService;
    @Autowired
    private MenuAuthorityService menuAuthorityService;

    @GetMapping("/line")
    public Map line(){
        User user = (User) Cache.map.get("user");
        List<EchartsVO> list = this.userMapper.line(user.getId());
        List<String> dateList = new ArrayList<>();
        List<Integer> timeList = new ArrayList<>();
        for (EchartsVO echartsVO : list) {
            dateList.add(echartsVO.getName());
            timeList.add(echartsVO.getValue());
        }
        Map map = new HashMap();
        map.put("dateList",dateList);
        map.put("timeList",timeList);
        return map;
    }


    @GetMapping("/list")
    public List<User> list(){
        return userService.list();
    }

    @GetMapping("/load")
    public DataView load(UserPageModel userPageModel){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank(userPageModel.getUsername()), "username", userPageModel.getUsername());
        Page<User> page = new Page<>(userPageModel.getPage(), userPageModel.getLimit());
        Page<User> resultPage = userService.page(page, queryWrapper);
        return new DataView(resultPage.getTotal(), resultPage.getRecords());
    }

    @PostMapping("/add")
    public ResultObj add(@RequestBody User user){
        boolean save = userService.save(user);
        List<Integer> list = new ArrayList<>();
        //添加用户菜单
        list.add(2);
        list.add(16);
        list.add(18);
        list.add(19);
        list.add(23);
        list.add(24);
        list.add(25);
        for(int i: list){
            MenuAuthority menuAuthority = new MenuAuthority();
            menuAuthority.setUid(user.getId());
            menuAuthority.setMid(i);
            menuAuthorityService.save(menuAuthority);
        }
        if(!save) return ResultObj.USER_ADD_ERROR;
        return ResultObj.USER_ADD_SUCCESS;
    }

    @PostMapping("/update")
    public ResultObj update(@RequestBody User user){
        boolean updateById = userService.updateById(user);
        if(!updateById) return ResultObj.USER_UPDATE_ERROR;
        return ResultObj.USER_UPDATE_SUCCESS;
    }

    @DeleteMapping("/delete")
    public ResultObj delete(Integer id){
        boolean removeById = userService.removeById(id);
        QueryWrapper<MenuAuthority> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid",id);
        menuAuthorityService.remove(queryWrapper);
        if(!removeById) return ResultObj.USER_DELETE_ERROR;
        return ResultObj.USER_DELETE_SUCCESS;
    }

    @GetMapping("/show")
    public List<User> show(){
        return userService.list();
    }

}

