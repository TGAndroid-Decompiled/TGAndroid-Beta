package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ztf extends vrf {
    public final transient hjf c;
    public final transient Object[] d;
    public final transient int e;

    public ztf(hjf hjfVar, Object[] objArr, int i) {
        this.c = hjfVar;
        this.d = objArr;
        this.e = i;
    }

    @Override
    public final int c(Object[] objArr) {
        return k().c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return k().listIterator(0);
    }

    @Override
    public final crf n() {
        return new stf(this);
    }

    @Override
    public final int size() {
        return this.e;
    }
}
