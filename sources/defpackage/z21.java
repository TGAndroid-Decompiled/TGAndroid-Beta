package defpackage;
public final class z21 extends ro4 {
    public final byte a;

    public z21(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((f31) obj).inOutOffset;
            case 1:
                return ((tq6) obj).O;
            default:
                return ((tq6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                f31.b((f31) obj, f);
                return;
            case 1:
                tq6 tq6Var = (tq6) obj;
                tq6Var.O = f;
                tq6Var.invalidate();
                return;
            default:
                tq6 tq6Var2 = (tq6) obj;
                tq6Var2.N = f;
                tq6Var2.invalidate();
                return;
        }
    }
}
