package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.orbita.lsqs.dao.BaseImageDao;
import lab.s2jh.orbita.lsqs.entity.BaseImage;
import lab.s2jh.orbita.lsqs.entity.BaseLayerCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class BaseImageService extends BaseService<BaseImage, Long> {

    @Autowired
    private BaseLayerCategoryService baseLayerCategoryService;

    @Autowired
    private BaseImageDao baseImageDao;

    @Override
    protected BaseImageDao getEntityDao() {
        return baseImageDao;
    }

    public List<BaseImage> findAll() {
        return getEntityDao().findAll();
    }

    public List<Object> getMenu() {
        List<BaseLayerCategory> baseLayerCategories = baseLayerCategoryService.findAllByParentIsNullOrderBySortAsc();
        List<BaseImage> baseImages = findAll();

        List<Object> menu = loadCategory(baseLayerCategories);
        loadMenu(menu, baseImages);
        return menu;
    }

    private List<Object> loadCategory(List<BaseLayerCategory> baseLayerCategories) {
        if (baseLayerCategories == null) {
            return null;
        }
        return baseLayerCategories.stream().map(baseLayerCategory -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", baseLayerCategory.getId());
            map.put("label", baseLayerCategory.getLabel());
            map.put("children", loadCategory(baseLayerCategory.getChildren()));
            return map;
        }).collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    private void loadMenu(List<Object> categories, List<BaseImage> allBaseImages) {
        if (categories == null) {
            return;
        }
        categories.forEach(category -> {
            if (!(category instanceof Map)) {
                return;
            }
            Long categoryId = (Long) ((Map<String, Object>) category).get("id");

            if (categoryId == null) {
                return;
            }

            List<BaseImage> moreChildren = allBaseImages.stream()
                    .filter(
                            baseImage -> baseImage.getBaseLayerCategory() != null &&
                                    categoryId.equals(baseImage.getBaseLayerCategory().getId())
                    )
                    .collect(Collectors.toList());
            List<Object> children = (List<Object>) ((Map<String, Object>) category).get("children");
            children.addAll(moreChildren);

            ((Map<String, Object>) category).remove("id");
            loadMenu(children, allBaseImages);
        });
    }

}
