package lab.s2jh.orbita.lsqs.web.admin;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.pagination.GroupPropertyFilter;
import lab.s2jh.core.pagination.PropertyFilter;
import lab.s2jh.core.service.BaseService;
import lab.s2jh.core.util.EmptyUtil;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.lsqs.entity.LayerCategory;
import lab.s2jh.orbita.lsqs.entity.UserLayerCategory;
import lab.s2jh.orbita.lsqs.service.LayerCategoryService;
import lab.s2jh.orbita.lsqs.service.UserLayerCategoryService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@MetaData("图层分类管理")
@Controller
@RequestMapping(value = "/admin/lsqs/user-layer-category")
public class UserLayerCategoryController extends BaseController<UserLayerCategory, Long> {

    @Autowired
    private UserLayerCategoryService userlayerCategoryService;

    @Autowired
    private LayerCategoryService layerCategoryService;

    @Autowired
    private UserService userService;

    @Override
    protected BaseService<UserLayerCategory, Long> getEntityService() {
        return userlayerCategoryService;
    }

    @ModelAttribute
    public void prepareModel(
            HttpServletRequest request,
            Model model,
            @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @Override
    protected void appendFilterProperty(GroupPropertyFilter groupPropertyFilter) {
        super.appendFilterProperty(groupPropertyFilter);
    }

    @MenuData("绿水青山:用户图层权限")
    @RequiresPermissions("绿水青山:用户图层权限")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/lsqs/user-layerCategory-index";
    }

    @RequiresPermissions("绿水青山:用户图层权限")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<UserLayerCategory> findByPage(HttpServletRequest request) {
        return super.findByPage(UserLayerCategory.class, request);
    }

    @RequiresPermissions("绿水青山:图层分类")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(Model model) {
        model.addAttribute("menus",layerCategoryService.findAllByParentIsNullOrderBySortAsc());
        return "admin/lsqs/user-layerCategory-inputBasic";
    }

    @RequiresPermissions("绿水青山:图层分类")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") UserLayerCategory entity, Model model) {
        User user =userService.findByAuthUid(entity.getAuthUid());
        if(user==null){
            return  OperationResult.buildSuccessResult("查无用户");
        }
        LayerCategory layerCategory=layerCategoryService.findFirstByLabel(entity.getLabel());
        entity.setUser(user);
        entity.setLayerCategory(layerCategory);
        return super.editSave(entity);
    }

    @RequiresPermissions("绿水青山:图层分类")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }

}