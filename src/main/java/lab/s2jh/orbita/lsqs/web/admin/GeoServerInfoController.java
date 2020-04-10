package lab.s2jh.orbita.lsqs.web.admin;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.service.BaseService;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.GeoServerInfo;
import lab.s2jh.orbita.lsqs.service.GeoServerInfoService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@MetaData("GeoServer服务器信息管理")
@Controller
@RequestMapping(value = "/admin/lsqs/geo-server-info")
public class GeoServerInfoController extends BaseController<GeoServerInfo, Long> {

    @Autowired
    private GeoServerInfoService geoServerInfoService;

    @Override
    protected BaseService<GeoServerInfo, Long> getEntityService() {
        return geoServerInfoService;
    }
    
    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }
    
    @MenuData("GeoServer服务器信息")
    @RequiresPermissions("GeoServer服务器信息")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/lsqs/geoServerInfo-index";
    }   
    
    @RequiresPermissions("GeoServer服务器信息")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<GeoServerInfo> findByPage(HttpServletRequest request) {
        return super.findByPage(GeoServerInfo.class, request);
    }
    
    @RequestMapping(value = "/edit-tabs", method = RequestMethod.GET)
    public String editTabs(HttpServletRequest request) {
        return "admin/lsqs/geoServerInfo-inputTabs";
    }

    @RequiresPermissions("GeoServer服务器信息")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(Model model) {
        return "admin/lsqs/geoServerInfo-inputBasic";
    }

    @RequiresPermissions("GeoServer服务器信息")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(@ModelAttribute("entity") GeoServerInfo entity, Model model) {
        return super.editSave(entity);
    }

    @RequiresPermissions("GeoServer服务器信息")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }
}