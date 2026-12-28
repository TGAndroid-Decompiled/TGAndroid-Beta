package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class y7h extends u6h {
    public final transient o9g s;
    public final transient Object[] w;
    public final transient int x;

    public y7h(o9g o9gVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = o9gVar;
        this.w = objArr;
        this.x = i;
    }

    public final y5h A() {
        return new s7h(this);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        y5h y5hVar = this.n;
        if (y5hVar == null) {
            y5hVar = A();
            this.n = y5hVar;
        }
        return y5hVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        y5h y5hVar = this.n;
        if (y5hVar == null) {
            y5hVar = A();
            this.n = y5hVar;
        }
        return y5hVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
