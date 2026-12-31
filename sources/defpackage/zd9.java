package defpackage;
public final class zd9 extends hs5 {
    public final transient zr5 d;
    public final transient ae9 e;

    public zd9(zr5 zr5Var, ae9 ae9Var) {
        this.d = zr5Var;
        this.e = ae9Var;
    }

    @Override
    public final vr5 c() {
        return this.e;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final vgf iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
