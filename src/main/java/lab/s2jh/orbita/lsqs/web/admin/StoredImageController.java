package lab.s2jh.orbita.lsqs.web.admin;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MenuData;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.util.OptionTree;
import lab.s2jh.core.web.BaseController;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.*;
import lab.s2jh.orbita.lsqs.service.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@MetaData("影像存储管理")
@Controller
@RequestMapping(value = "/admin/lsqs/stored-image")
public class StoredImageController extends BaseController<StoredImage, Long> {

    @Autowired
    private StoredImageService storedImageService;

    @Autowired
    private LayerCategoryService layerCategoryService;

    @Autowired
    private BaseImageService baseImageService;

    @Autowired
    private PositionService positionService;

    @Autowired
    private GeoServerInfoService geoServerInfoService;

    @Override
    protected StoredImageService getEntityService() {
        return storedImageService;
    }

    @ModelAttribute
    public void prepareModel(
            HttpServletRequest request,
            Model model,
            @RequestParam(value = "id", required = false) Long id) {
        super.initPrepareModel(request, model, id);
    }

    @MenuData("绿水青山:影像存储")
    @RequiresPermissions("绿水青山:影像存储")
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String index(Model model) {
        return "admin/lsqs/storedImage-index";
    }

    @RequiresPermissions("绿水青山:影像存储")
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    @ResponseBody
    @JsonView(JsonViews.Admin.class)
    public Page<StoredImage> findByPage(HttpServletRequest request) {
        return super.findByPage(StoredImage.class, request);
    }

    @RequiresPermissions("绿水青山:影像存储")
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String editShow(@ModelAttribute("entity") StoredImage entity, Model model) {
        entity.setBaseImageId(entity.getBaseImage() == null ? null : entity.getBaseImage().getId());

        model.addAttribute("layerCategories", JSONObject.toJSONString(OptionTree.getChildrenJson(layerCategoryService.getOptionTree())));
        model.addAttribute("positions", positionService.findAll());
        model.addAttribute("geoservers", geoServerInfoService.findAll());
        model.addAttribute("baseImages", baseImageService.findAll());
        return "admin/lsqs/storedImage-inputBasic";
    }

    @RequiresPermissions("绿水青山:影像存储")
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult editSave(
            @ModelAttribute("entity") StoredImage entity,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(name = "geoLayer.positionId") Long positionId,
            @RequestParam(name = "geoLayer.geoServerId") Long geoServerId
    ) {
        if (categoryId != null) {
            LayerCategory layerCategory = layerCategoryService.findOne(categoryId);
            entity.setLayerCategory(layerCategory);
        } else {
            entity.setLayerCategory(null);
        }
        if (entity.getBaseImageId() != null) {
            BaseImage baseImage = baseImageService.findOne(entity.getBaseImageId());
            entity.setBaseImage(baseImage);
        } else {
            entity.setBaseImage(null);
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

    @RequiresPermissions("绿水青山:影像存储")
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    @ResponseBody
    public OperationResult delete(@RequestParam("ids") Long... ids) {
        return super.delete(ids);
    }

}