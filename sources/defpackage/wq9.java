package defpackage;
public final class wq9 extends f16 {
    public final transient x06 d;
    public final transient xq9 e;

    public wq9(x06 x06Var, xq9 xq9Var) {
        this.d = x06Var;
        this.e = xq9Var;
    }

    @Override
    public final t06 c() {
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
    public final jee iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
