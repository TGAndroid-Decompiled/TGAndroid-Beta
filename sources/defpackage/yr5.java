package defpackage;
public final class yr5 extends bs5 {
    public final byte d;
    public final zr5 e;

    public yr5(zr5 zr5Var, byte b) {
        this.d = b;
        this.e = zr5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        zr5 zr5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof cv7) {
                    cv7 cv7Var = (cv7) obj;
                    if (cv7Var.a() > 0) {
                        if (((ie9) zr5Var).e.b(cv7Var.a) == cv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ie9) zr5Var).contains(obj);
        }
    }

    @Override
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
    }

    @Override
    public final boolean m() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override
    public final yec iterator() {
        return h().listIterator(0);
    }

    @Override
    public final pr5 r() {
        return new ns5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        zr5 zr5Var = this.e;
        switch (b) {
            case 0:
                ie9 ie9Var = (ie9) zr5Var;
                yr5 yr5Var = ie9Var.h;
                if (yr5Var == null) {
                    yr5Var = new yr5(ie9Var, (byte) 1);
                    ie9Var.h = yr5Var;
                }
                return yr5Var.size();
            default:
                return ((ie9) zr5Var).e.c;
        }
    }
}
