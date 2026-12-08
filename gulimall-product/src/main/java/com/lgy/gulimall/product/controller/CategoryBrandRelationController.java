package com.lgy.gulimall.product.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lgy.gulimall.product.Vo.BrandVo;
import com.lgy.gulimall.product.entity.BrandEntity;
import org.bouncycastle.est.LimitedSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.lgy.gulimall.product.entity.CategoryBrandRelationEntity;
import com.lgy.gulimall.product.service.CategoryBrandRelationService;
import com.lgy.common.utils.PageUtils;
import com.lgy.common.utils.R;



/**
 * 品牌分类关联
 *
 * @author LGY
 * @email dlutlgy@163com
 * @date 2022-04-25 15:02:59
 */
@RestController
@RequestMapping("product/categorybrandrelation")
public class CategoryBrandRelationController {
    @Autowired
    private CategoryBrandRelationService categoryBrandRelationService;

    /**
     * 获取品牌关联的分类
     */
    //@RequestMapping(value = "/catelog/list",method = RequestMethod.GET) // 这个注解和 @GetMapping 一样
    @GetMapping("/catelog/list")
    //@RequiresPermissions("product:categorybrandrelation:list")
    public R categorylist(@RequestParam("brandId") Long brandId){
        List<CategoryBrandRelationEntity> data = categoryBrandRelationService.list(
                new QueryWrapper<CategoryBrandRelationEntity>().eq("brand_id",brandId));
        //PageUtils page = categoryBrandRelationService.queryPage(params);

        return R.ok().put("data", data);
    }

    /**
     * Controller 下应该做的事情（与工作有出路）
     * 1. 数据校验
     * 2. 业务处理
     * 3. 数据返回
     *
     *
     * 查询指定分类下的品牌信息
     *
     * @param catId
     * @return
     */
     // /api/product/categorybrandrelation/brands/list?t=1796718136236&catId=225
    @GetMapping("/brands/list")
    public R relationBrandList(@RequestParam("catId") Long catId){

        List<BrandEntity> list = categoryBrandRelationService.getBrandByCatId(catId);

        List<BrandVo> collect = Optional.ofNullable(list).orElse(new ArrayList<>()).stream().map(item -> {
            BrandVo vo = new BrandVo();
            vo.setBrandId(item.getBrandId());
            vo.setBrandName(item.getName());
            return vo;
        }).collect(Collectors.toList());
        return R.ok().put("data", collect);
    }

    /**
     * 列表
     */
    @RequestMapping("/list")
    //@RequiresPermissions("product:categorybrandrelation:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = categoryBrandRelationService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    //@RequiresPermissions("product:categorybrandrelation:info")
    public R info(@PathVariable("id") Long id){
		CategoryBrandRelationEntity categoryBrandRelation = categoryBrandRelationService.getById(id);

        return R.ok().put("categoryBrandRelation", categoryBrandRelation);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    //@RequiresPermissions("product:categorybrandrelation:save")
    public R save(@RequestBody CategoryBrandRelationEntity categoryBrandRelation){

        categoryBrandRelationService.saveDetail(categoryBrandRelation);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    //@RequiresPermissions("product:categorybrandrelation:update")
    public R update(@RequestBody CategoryBrandRelationEntity categoryBrandRelation){
		categoryBrandRelationService.updateById(categoryBrandRelation);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    //@RequiresPermissions("product:categorybrandrelation:delete")
    public R delete(@RequestBody Long[] ids){
		categoryBrandRelationService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

}
