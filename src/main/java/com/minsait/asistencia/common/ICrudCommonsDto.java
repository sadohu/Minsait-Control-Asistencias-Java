package com.minsait.asistencia.common;

public interface ICrudCommonsDto<DTOReq, DTORes, ID> {

    public DTORes save(DTOReq dto);

    public DTORes update(ID id, DTOReq dto);

    public DTORes findById(ID id);

    public DTORes delete(ID id);

}
