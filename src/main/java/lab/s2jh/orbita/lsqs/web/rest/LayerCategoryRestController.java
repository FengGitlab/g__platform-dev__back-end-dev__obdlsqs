package lab.s2jh.orbita.lsqs.web.rest;

import com.fasterxml.jackson.annotation.JsonView;
import com.google.common.collect.Lists;
import lab.s2jh.core.security.AuthContextHolder;
import lab.s2jh.core.util.OptionTree;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.LayerCategory;
import lab.s2jh.orbita.lsqs.entity.UserLayerCategory;
import lab.s2jh.orbita.lsqs.service.LayerCategoryService;
import lab.s2jh.orbita.lsqs.service.UserLayerCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("layer-category")
public class LayerCategoryRestController {

    @Autowired
    private LayerCategoryService layerCategoryService;

    @Autowired
    private UserLayerCategoryService userLayerCategoryService;

    @JsonView({JsonViews.Public.class})
    @GetMapping("menu")
    public OperationResult option() {
        List<UserLayerCategory> userLayerCategoryList = userLayerCategoryService.findAllByUser(AuthContextHolder.findAuthUser());
        List<Long> ids = Lists.newArrayList();
        for (UserLayerCategory u : userLayerCategoryList) {
            ids.add(u.getLayerCategory().getId());
        }
        if (ids.size() < 1) {
            return OperationResult.buildFailureResult("该用户查无数据");
        }
        List<LayerCategory> layerCategories = layerCategoryService.findAllByIdIn(ids);

        return OperationResult.buildSuccessResult(
                OptionTree.getChildrenJson(layerCategoryService.getEnabledOptionTree(layerCategories))
//                 OptionTree.getChildrenJson(layerCategoryService.getEnabledOptionTree())
        );
    }

}
