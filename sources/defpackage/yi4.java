package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class yi4 implements Comparator, Serializable {
    @Override
    public final int compare(Object obj, Object obj2) {
        return Float.compare(((xi4) obj).c, ((xi4) obj2).c);
    }
}
