package lab.s2jh.orbita.lsqs.web.admin;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.util.OptionTree;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.BaseImage;
import lab.s2jh.orbita.lsqs.entity.BaseLayerCategory;
import lab.s2jh.orbita.lsqs.entity.GeoServerInfo;
import lab.s2jh.orbita.lsqs.entity.Position;
import lab.s2jh.orbita.lsqs.service.BaseImageService;
import lab.s2jh.orbita.lsqs.service.BaseLayerCategoryService;
import lab.s2jh.orbita.lsqs.service.GeoServerInfoService;
import lab.s2jh.orbita.lsqs.service.PositionService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@MetaData("绿水青山:底图管理")
@Controller
@RequestMapping(value = "/admin/lsqs/base-image")
public class BaseImageController extends BaseController<BaseImage, Long> {

    @Autowired
    private BaseImageService baseImageService;

    @Autowired
    private BaseLayerCategoryService baseLayerCategoryService;

    @Autowired
    private GeoServerInfoService geoServerInfoService;

    @Autowired
    private PositionService positionService;

    @Override
    protected BaseImageService getEntityService() {
        return baseImageService;
    }

    @ModelAttribute
    public void prepareModel(HttpServletRequest request, Model model, @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @MenuData("绿水青山:底图")
    @RequiresPermissions("绿水青山:底图")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/lsqs/baseImage-index";
    }

    @RequiresPermissions("绿水青山:底图")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<BaseImage> findByPage(HttpServletRequest request) {
        return super.findByPage(BaseImage.class, request);
    }

    @RequestMapping(value = "/edit-tabs", method = RequestMethod.GET)
    public String editTabs(HttpServletRequest request) {
        return "admin/lsqs/baseImage-inputTabs";
    }

    @RequiresPermissions("绿水青山:底图")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(Model model) {
        model.addAttribute("layerCategories", JSONObject.toJSONString(OptionTree.getChildrenJson(baseLayerCategoryService.getOptionTree())));
        model.addAttribute("positions", positionService.findAll());
        model.addAttribute("geoservers", geoServerInfoService.findAll());
        return "admin/lsqs/baseImage-inputBasic";
    }

    @RequiresPermissions("绿水青山:底图")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(
            @ModelAttribute("entity") BaseImage entity,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(name = "geoLayer.positionId") Long positionId,
            @RequestParam(name = "geoLayer.geoServerId") Long geoServerId
    ) {
        if (categoryId != null) {
            BaseLayerCategory layerCategory = baseLayerCategoryService.findOne(categoryId);
            entity.setBaseLayerCategory(layerCategory);
        } else {
            entity.setBaseLayerCategory(null);
        }
        Position position = positionService.findOne(positionId);
        GeoServerInfo geoServerInfo = geoServerInfoService.findOne(geoServerId);
        if (position == null) {
            return OperationResult.buildFailureResult("该位置不存在");
        } else {
            entity.getGeoLayer().setPosition(position);
            entity.getGeoLayer().setGeoServerInfo(geoServerInfo);
            return super.editSave(entity);
        }
    }

    @RequiresPermissions("绿水青山:底图")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }
}