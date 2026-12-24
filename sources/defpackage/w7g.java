package defpackage;
public final class w7g extends szf {
    public static final w7g r = new w7g(0, new Object[0]);
    public final transient Object[] h;
    public final transient int n;

    public w7g(int i, Object[] objArr) {
        super((byte) 2);
        this.h = objArr;
        this.n = i;
    }

    @Override
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.h;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override
    public final int g() {
        return this.n;
    }

    @Override
    public final Object get(int i) {
        yuf.a(i, this.n);
        Object obj = this.h[i];
        obj.getClass();
        return obj;
    }

    @Override
    public final int h() {
        return 0;
    }

    @Override
    public final Object[] k() {
        return this.h;
    }

    @Override
    public final int size() {
        return this.n;
    }
}
