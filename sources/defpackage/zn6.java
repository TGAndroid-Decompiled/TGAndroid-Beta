package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
public final class zn6 extends AbstractMap {
    public final Map a;
    public final yn6 b;

    public zn6(Map map, yn6 yn6Var) {
        map.getClass();
        this.a = map;
        this.b = yn6Var;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final boolean containsKey(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override
    public final Set entrySet() {
        return new c3(this, (byte) 1);
    }

    @Override
    public final Object get(Object obj) {
        Map map = this.a;
        Object obj2 = map.get(obj);
        if (obj2 == null && !map.containsKey(obj)) {
            return null;
        }
        return this.b.d(obj, obj2);
    }

    @Override
    public final Set keySet() {
        return this.a.keySet();
    }

    @Override
    public final Object remove(Object obj) {
        Map map = this.a;
        if (map.containsKey(obj)) {
            return this.b.d(obj, map.remove(obj));
        }
        return null;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final Collection values() {
        return new q3((AbstractMap) this, (byte) 3);
    }
}
