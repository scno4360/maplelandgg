package cherry.mapleland.gg.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class Triple<A, B, C> {
    private A first;
    private B second;
    private C third;
}
