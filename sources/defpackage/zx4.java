package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
public final class zx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final ix4[] b;
    public final pd3 c;

    public zx4(List list, ix4[] ix4VarArr, pd3 pd3Var) {
        this.a = list.toArray();
        this.b = ix4VarArr;
        this.c = pd3Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final Object get(int i) {
        Object[] objArr = this.a;
        if (i < objArr.length) {
            return objArr[i];
        }
        return this.c.B(this.b[i - objArr.length]);
    }

    @Override
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i < objArr.length) {
                if (objArr[i] == obj) {
                    return i;
                }
                i++;
            } else if (obj instanceof qu6) {
                ix4 G = this.c.G((qu6) obj);
                ix4[] ix4VarArr = this.b;
                if (G != null && (binarySearch = Arrays.binarySearch(ix4VarArr, G, ix4.k)) >= 0 && ix4VarArr[binarySearch] == G) {
                    return objArr.length + binarySearch;
                }
                if (G != null) {
                    for (int i2 = 0; i2 < ix4VarArr.length; i2++) {
                        if (ix4VarArr[i2].a == G.a) {
                            return objArr.length + i2;
                        }
                    }
                    return -1;
                }
                return -1;
            } else {
                return -1;
            }
        }
    }

    @Override
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override
    public final int size() {
        return this.a.length + this.b.length;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryPhotoList[");
        sb.append(this.a.length);
        sb.append(" + ");
        return ms9.k(sb, this.b.length, "]");
    }
}
