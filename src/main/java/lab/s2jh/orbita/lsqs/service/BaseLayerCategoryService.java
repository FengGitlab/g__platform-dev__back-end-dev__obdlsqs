package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.core.util.OptionTree;
import lab.s2jh.orbita.lsqs.dao.BaseLayerCategoryDao;
import lab.s2jh.orbita.lsqs.entity.BaseLayerCategory;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BaseLayerCategoryService extends BaseService<BaseLayerCategory, Long>{
    
    @Autowired
    private BaseLayerCategoryDao baseLayerCategoryDao;

    @Override
    protected BaseLayerCategoryDao getEntityDao() {
        return baseLayerCategoryDao;
    }

    public List<BaseLayerCategory> findAllByParentIsNullOrderBySortAsc(){
        return getEntityDao().findAllByParentIsNullOrderBySortAsc();
    }

    public OptionTree getOptionTree() {
        List<BaseLayerCategory> layerCategories = getEntityDao().findAllByParentIsNullOrderBySortAsc();
        OptionTree root = new OptionTree("root", null);
        buildOptionTree(layerCategories, root);
        return root;
    }

    public OptionTree getEnabledOptionTree() {
        List<BaseLayerCategory> layerCategories = getEntityDao().findAllByParentIsNullAndDisabledOrderBySortAsc(false);
        OptionTree root = new OptionTree("root", null);
        buildOptionTree(layerCategories, root);
        return root;
    }
    public OptionTree getEnabledOptionTree(List<BaseLayerCategory> layerCategories) {
        OptionTree root = new OptionTree("root", null);
        buildOptionTree(layerCategories, root);
        return root;
    }

    private void buildOptionTree(List<BaseLayerCategory> layerCategories, OptionTree root) {
        for (BaseLayerCategory layerCategory : layerCategories) {
            OptionTree newRoot = root.child(layerCategory.getLabel(), layerCategory.getId());
            if (CollectionUtils.isNotEmpty(layerCategory.getChildren())) {
                buildOptionTree(layerCategory.getChildren(), newRoot);
            }
        }
    }

    public BaseLayerCategory findFirstByLabel(String label) {
        return getEntityDao().findFirstByLabel(label);
    }

    public List<BaseLayerCategory> findAllByIdIn(List<Long> ids){
        return getEntityDao().findAllByIdIn(ids);
    }

}
