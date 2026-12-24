package defpackage;
public final class wae extends qae {
    public static final wae e = new wae(0, new Object[0]);
    public final transient Object[] c;
    public final transient int d;

    public wae(int i, Object[] objArr) {
        this.c = objArr;
        this.d = i;
    }

    @Override
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.c;
        int i = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override
    public final Object get(int i) {
        rkf.a(i, this.d);
        Object obj = this.c[i];
        obj.getClass();
        return obj;
    }

    @Override
    public final int i() {
        return this.d;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final Object[] l() {
        return this.c;
    }

    @Override
    public final int size() {
        return this.d;
    }
}
