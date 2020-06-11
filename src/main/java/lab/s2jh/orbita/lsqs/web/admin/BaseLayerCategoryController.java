package lab.s2jh.orbita.lsqs.web.admin;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.pagination.GroupPropertyFilter;
import lab.s2jh.core.pagination.PropertyFilter;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.BaseLayerCategory;
import lab.s2jh.orbita.lsqs.service.BaseLayerCategoryService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@MetaData("绿水青山:底图菜单管理")
@Controller
@RequestMapping(value = "/admin/lsqs/base-layer-category")
public class BaseLayerCategoryController extends BaseController<BaseLayerCategory, Long> {

    @Autowired
    private BaseLayerCategoryService baseLayerCategoryService;

    @Override
    protected BaseLayerCategoryService getEntityService() {
        return baseLayerCategoryService;
    }
    
    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @Override
    protected void appendFilterProperty(GroupPropertyFilter groupPropertyFilter) {
        if (groupPropertyFilter.isEmptySearch()) {
            groupPropertyFilter.forceAnd(new PropertyFilter(PropertyFilter.MatchType.NU, "parent", true));
        }
        super.appendFilterProperty(groupPropertyFilter);
    }
    
    @MenuData("绿水青山:底图菜单")
    @RequiresPermissions("绿水青山:底图菜单")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/lsqs/baseLayerCategory-index";
    }   
    
    @RequiresPermissions("绿水青山:底图菜单")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<BaseLayerCategory> findByPage(HttpServletRequest request) {
        return super.findByPage(BaseLayerCategory.class, request);
    }
    
    @RequestMapping(value = "/edit-tabs", method = RequestMethod.GET)
    public String editTabs(HttpServletRequest request) {
        return "admin/lsqs/baseLayerCategory-inputTabs";
    }

    @RequiresPermissions("绿水青山:底图菜单")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(Model model) {
        return "admin/lsqs/baseLayerCategory-inputBasic";
    }

    @RequiresPermissions("绿水青山:底图菜单")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") BaseLayerCategory entity, Model model) {
        return super.editSave(entity);
    }

    @RequiresPermissions("绿水青山:底图菜单")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }
}