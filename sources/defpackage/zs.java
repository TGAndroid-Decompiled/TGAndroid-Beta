package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public final class zs implements Set {
    public final bt a;

    public zs(bt btVar) {
        this.a = btVar;
    }

    @Override
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override
    public final boolean containsAll(Collection collection) {
        return this.a.j(collection);
    }

    @Override
    public final boolean equals(Object obj) {
        bt btVar = this.a;
        if (this != obj) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                try {
                    if (btVar.c == set.size()) {
                        if (btVar.j(set)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int hashCode;
        bt btVar = this.a;
        int i = 0;
        for (int i2 = btVar.c - 1; i2 >= 0; i2--) {
            Object f = btVar.f(i2);
            if (f == null) {
                hashCode = 0;
            } else {
                hashCode = f.hashCode();
            }
            i += hashCode;
        }
        return i;
    }

    @Override
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        return new ys(this.a, (byte) 0);
    }

    @Override
    public final boolean remove(Object obj) {
        bt btVar = this.a;
        int d = btVar.d(obj);
        if (d >= 0) {
            btVar.g(d);
            return true;
        }
        return false;
    }

    @Override
    public final boolean removeAll(Collection collection) {
        return this.a.k(collection);
    }

    @Override
    public final boolean retainAll(Collection collection) {
        bt btVar = this.a;
        int i = btVar.c;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(btVar.f(i2))) {
                btVar.g(i2);
            }
        }
        if (i != btVar.c) {
            return true;
        }
        return false;
    }

    @Override
    public final int size() {
        return this.a.c;
    }

    @Override
    public final Object[] toArray(Object[] objArr) {
        bt btVar = this.a;
        int i = btVar.c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = btVar.f(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override
    public final Object[] toArray() {
        bt btVar = this.a;
        int i = btVar.c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = btVar.f(i2);
        }
        return objArr;
    }
}
