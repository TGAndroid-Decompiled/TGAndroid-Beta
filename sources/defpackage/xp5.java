package defpackage;
public final class xp5 extends aq5 {
    public final byte d;
    public final yp5 e;

    public xp5(yp5 yp5Var, byte b) {
        this.d = b;
        this.e = yp5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        yp5 yp5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof qs7) {
                    qs7 qs7Var = (qs7) obj;
                    if (qs7Var.a() > 0) {
                        if (((xb9) yp5Var).e.b(qs7Var.a) == qs7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((xb9) yp5Var).contains(obj);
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
    public final mcc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final op5 r() {
        return new mq5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        yp5 yp5Var = this.e;
        switch (b) {
            case 0:
                xb9 xb9Var = (xb9) yp5Var;
                xp5 xp5Var = xb9Var.h;
                if (xp5Var == null) {
                    xp5Var = new xp5(xb9Var, (byte) 1);
                    xb9Var.h = xp5Var;
                }
                return xp5Var.size();
            default:
                return ((xb9) yp5Var).e.c;
        }
    }
}
