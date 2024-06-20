package cz.mendelu.ea.projectTimetables.utils.response;

import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Getter
@AllArgsConstructor
public class ArrayResponse<T> {

    List<T> items;

    // factory method
//    static public <I, T> ArrayResponse<T> of(List<I> items, Function<I, T> mapper, @Nullable Map<String, Object> stats) {
    static public <I, T> ArrayResponse<T> of(List<I> items, Function<I, T> mapper) {
        List<T> responses = items.stream()
                .map(mapper)
                .toList();
        int version = 1; // example of meta information
//        return new ArrayResponse<>(responses, responses.size(), stats, version);
        return new ArrayResponse<>(responses, responses.size(), version);
    }

    // Here is place for meta information about items:

    int count;

//    Map<String, Object> stats;

    int version;

}
