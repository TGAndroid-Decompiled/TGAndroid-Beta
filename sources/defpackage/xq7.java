package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
public final class xq7 extends z2 {
    public transient wq7 h;

    @Override
    public final Map d() {
        Map map = this.e;
        if (map instanceof NavigableMap) {
            return new g3(this, (NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new j3(this, (SortedMap) map);
        }
        return new e3(this, map, (byte) 0);
    }

    @Override
    public final Set f() {
        Map map = this.e;
        if (map instanceof NavigableMap) {
            return new h3(this, (NavigableMap) map);
        }
        if (map instanceof SortedMap) {
            return new k3(this, (SortedMap) map);
        }
        return new f3(this, map);
    }

    @Override
    public final Collection m() {
        return (List) this.h.get();
    }
}
