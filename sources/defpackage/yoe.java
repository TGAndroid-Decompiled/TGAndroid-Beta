package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class yoe extends une {
    public final transient kqd s;
    public final transient Object[] w;
    public final transient int x;

    public yoe(kqd kqdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = kqdVar;
        this.w = objArr;
        this.x = i;
    }

    public final yme A() {
        return new soe(this);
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
        yme ymeVar = this.n;
        if (ymeVar == null) {
            ymeVar = A();
            this.n = ymeVar;
        }
        return ymeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        yme ymeVar = this.n;
        if (ymeVar == null) {
            ymeVar = A();
            this.n = ymeVar;
        }
        return ymeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
