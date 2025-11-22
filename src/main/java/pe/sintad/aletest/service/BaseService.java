package pe.sintad.aletest.service;

import java.util.List;

public interface BaseService<REQ, RES> {
    RES get(Integer id);
    List<RES> getAll();
    RES insert(REQ request);
    RES update(Integer id, REQ request);
    void delete(Integer id);
}
