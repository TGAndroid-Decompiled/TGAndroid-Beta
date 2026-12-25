package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class ynf extends t5f implements RandomAccess {
    public static final ynf d;
    public Object[] b;
    public int c;

    static {
        ynf ynfVar = new ynf(0, new Object[0]);
        d = ynfVar;
        ynfVar.a = false;
    }

    public ynf(int i, Object[] objArr) {
        this.b = objArr;
        this.c = i;
    }

    @Override
    public final void add(int i, Object obj) {
        int i2;
        c();
        if (i >= 0 && i <= (i2 = this.c)) {
            Object[] objArr = this.b;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArr2 = new Object[hd9.g(i2, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.b, i, objArr2, i + 1, this.c - i);
                this.b = objArr2;
            }
            this.b[i] = obj;
            this.c++;
            ((AbstractList) this).modCount++;
            return;
        }
        fv3.g(h(i));
    }

    public final void g(int i) {
        if (i >= 0 && i < this.c) {
            return;
        }
        fv3.g(h(i));
    }

    @Override
    public final Object get(int i) {
        g(i);
        return this.b[i];
    }

    public final String h(int i) {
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
        c();
        g(i);
        Object[] objArr = this.b;
        Object obj = objArr[i];
        if (i < this.c - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        g(i);
        Object[] objArr = this.b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override
    public final int size() {
        return this.c;
    }

    @Override
    public final pgf zza(int i) {
        if (i >= this.c) {
            return new ynf(this.c, Arrays.copyOf(this.b, i));
        }
        qe8.d();
        return null;
    }

    @Override
    public final boolean add(Object obj) {
        c();
        int i = this.c;
        Object[] objArr = this.b;
        if (i == objArr.length) {
            objArr = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
            this.b = objArr;
        }
        int i2 = this.c;
        this.c = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
