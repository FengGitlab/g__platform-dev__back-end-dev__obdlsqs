package lab.s2jh.orbita.lsqs.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.lsqs.entity.AreaPolygon;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AreaPolygonDao extends BaseDao<AreaPolygon, Long> {

    List<AreaPolygon> findAllByUser(User user);

    void deleteAllByUserAndIdIn(User user, List<Long> ids);

}