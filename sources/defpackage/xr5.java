package defpackage;
public final class xr5 extends as5 {
    public final byte d;
    public final yr5 e;

    public xr5(yr5 yr5Var, byte b) {
        this.d = b;
        this.e = yr5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        yr5 yr5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof zu7) {
                    zu7 zu7Var = (zu7) obj;
                    if (zu7Var.a() > 0) {
                        if (((fe9) yr5Var).e.b(zu7Var.a) == zu7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((fe9) yr5Var).contains(obj);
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
    public final vec iterator() {
        return h().listIterator(0);
    }

    @Override
    public final or5 r() {
        return new ms5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        yr5 yr5Var = this.e;
        switch (b) {
            case 0:
                fe9 fe9Var = (fe9) yr5Var;
                xr5 xr5Var = fe9Var.h;
                if (xr5Var == null) {
                    xr5Var = new xr5(fe9Var, (byte) 1);
                    fe9Var.h = xr5Var;
                }
                return xr5Var.size();
            default:
                return ((fe9) yr5Var).e.c;
        }
    }
}
