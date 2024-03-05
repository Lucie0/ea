package cz.mendelu.ea.utils.response;

// pro obaleni ObjectResponse

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class ArrayResponse<T> {

    List<T> items;

    // metainformace o items

    int count;

}
