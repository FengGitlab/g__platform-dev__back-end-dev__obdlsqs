package lab.s2jh.orbita.lsqs.web.admin;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.AreaPolygon;
import lab.s2jh.orbita.lsqs.service.AreaPolygonService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@MetaData("绿水青山:面积边框管理")
@Controller
@RequestMapping(value = "/admin/lsqs/area-polygon")
public class AreaPolygonController extends BaseController<AreaPolygon, Long> {

    @Autowired
    private AreaPolygonService areaPolygonService;

    @Override
    protected AreaPolygonService getEntityService() {
        return areaPolygonService;
    }
    
    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }
    
    @MenuData("绿水青山:面积边框")
    @RequiresPermissions("绿水青山:面积边框")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/lsqs/areaPolygon-index";
    }   
    
    @RequiresPermissions("绿水青山:面积边框")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<AreaPolygon> findByPage(HttpServletRequest request) {
        return super.findByPage(AreaPolygon.class, request);
    }
    
    @RequestMapping(value = "/edit-tabs", method = RequestMethod.GET)
    public String editTabs(HttpServletRequest request) {
        return "admin/lsqs/areaPolygon-inputTabs";
    }

    @RequiresPermissions("绿水青山:面积边框")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(Model model) {
        return "admin/lsqs/areaPolygon-inputBasic";
    }

    @RequiresPermissions("绿水青山:面积边框")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") AreaPolygon entity, Model model) {
        return super.editSave(entity);
    }

    @RequiresPermissions("绿水青山:面积边框")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }
}