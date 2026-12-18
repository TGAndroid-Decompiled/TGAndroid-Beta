package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
public final class xdf extends p4f implements ylf, RandomAccess {
    public static final xdf d;
    public int[] b;
    public int c;

    static {
        xdf xdfVar = new xdf(new int[0], 0);
        d = xdfVar;
        xdfVar.a = false;
    }

    public xdf(int[] iArr, int i) {
        this.b = iArr;
        this.c = i;
    }

    @Override
    public final void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        f();
        if (i >= 0 && i <= (i2 = this.c)) {
            int[] iArr = this.b;
            if (i2 < iArr.length) {
                System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
            } else {
                int[] iArr2 = new int[ny6.z(i2, 3, 2, 1)];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                System.arraycopy(this.b, i, iArr2, i + 1, this.c - i);
                this.b = iArr2;
            }
            this.b[i] = intValue;
            this.c++;
            ((AbstractList) this).modCount++;
            return;
        }
        au3.e(k(i));
    }

    @Override
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = hef.a;
        collection.getClass();
        if (!(collection instanceof xdf)) {
            return super.addAll(collection);
        }
        xdf xdfVar = (xdf) collection;
        int i = xdfVar.c;
        if (i == 0) {
            return false;
        }
        int i2 = this.c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.b;
            if (i3 > iArr.length) {
                iArr = Arrays.copyOf(iArr, i3);
                this.b = iArr;
            }
            System.arraycopy(xdfVar.b, 0, iArr, this.c, xdfVar.c);
            this.c = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xdf)) {
            return super.equals(obj);
        }
        xdf xdfVar = (xdf) obj;
        if (this.c != xdfVar.c) {
            return false;
        }
        int[] iArr = xdfVar.b;
        for (int i = 0; i < this.c; i++) {
            if (this.b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i) {
        f();
        int i2 = this.c;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[ny6.z(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.b = iArr2;
            iArr = iArr2;
        }
        int i3 = this.c;
        this.c = i3 + 1;
        iArr[i3] = i;
    }

    @Override
    public final Object get(int i) {
        j(i);
        return Integer.valueOf(this.b[i]);
    }

    @Override
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.c; i2++) {
            i = (i * 31) + this.b[i2];
        }
        return i;
    }

    @Override
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.b[i2] == intValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void j(int i) {
        if (i >= 0 && i < this.c) {
            return;
        }
        au3.e(k(i));
    }

    public final String k(int i) {
        int i2 = this.c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override
    public final Object remove(int i) {
        int i2;
        f();
        j(i);
        int[] iArr = this.b;
        int i3 = iArr[i];
        if (i < this.c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override
    public final void removeRange(int i, int i2) {
        f();
        if (i2 >= i) {
            int[] iArr = this.b;
            System.arraycopy(iArr, i2, iArr, i, this.c - i2);
            this.c -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        au3.e("toIndex < fromIndex");
    }

    @Override
    public final Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        f();
        j(i);
        int[] iArr = this.b;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override
    public final int size() {
        return this.c;
    }

    @Override
    public final lff zza(int i) {
        if (i >= this.c) {
            return new xdf(Arrays.copyOf(this.b, i), this.c);
        }
        ce8.d();
        return null;
    }

    @Override
    public final boolean add(Object obj) {
        g(((Integer) obj).intValue());
        return true;
    }
}
