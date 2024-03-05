package cz.mendelu.ea.utils.response;

// pro vraceni jednoho objeku, k=budeme chtit pridavat metadata, tak je to zaobaleni objektu

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ObjectResponse<T> {

    T content;

    // metadata o contentu

}
