package lab.s2jh.orbita.lsqs.dao;

import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.lsqs.entity.LayerCategory;
import lab.s2jh.orbita.lsqs.entity.UserLayerCategory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserLayerCategoryDao extends BaseDao<UserLayerCategory, Long> {


    List<UserLayerCategory> findAllByUser(User user);

}