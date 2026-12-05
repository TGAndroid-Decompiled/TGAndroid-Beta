package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class x6e extends end {
    public static final x6e c;
    public final ArrayList b;

    static {
        x6e x6eVar = new x6e(new ArrayList(10));
        c = x6eVar;
        x6eVar.a = false;
    }

    public x6e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final void add(int i, Object obj) {
        h();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final lxd f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new x6e(arrayList2);
        }
        ab8.i();
        return null;
    }

    @Override
    public final Object get(int i) {
        return this.b.get(i);
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return remove;
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, obj);
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override
    public final int size() {
        return this.b.size();
    }
}
