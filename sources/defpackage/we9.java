package defpackage;
public final class we9 extends ws5 {
    public final transient os5 d;
    public final transient xe9 e;

    public we9(os5 os5Var, xe9 xe9Var) {
        this.d = os5Var;
        this.e = xe9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final ks5 h() {
        return this.e;
    }

    @Override
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final vfc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
