package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class xzg extends ggg {
    public static final xzg c;
    public final ArrayList b;

    static {
        xzg xzgVar = new xzg(new ArrayList(10));
        c = xzgVar;
        xzgVar.a = false;
    }

    public xzg(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final void add(int i, Object obj) {
        c();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object get(int i) {
        return this.b.get(i);
    }

    @Override
    public final mqg i(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new xzg(arrayList2);
        }
        s98.d();
        return null;
    }

    @Override
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return remove;
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, obj);
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override
    public final int size() {
        return this.b.size();
    }
}
