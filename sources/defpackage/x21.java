package defpackage;
public final class x21 extends yn4 {
    public final byte a;

    public x21(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((d31) obj).inOutOffset;
            case 1:
                return ((yn6) obj).O;
            default:
                return ((yn6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                d31.b((d31) obj, f);
                return;
            case 1:
                yn6 yn6Var = (yn6) obj;
                yn6Var.O = f;
                yn6Var.invalidate();
                return;
            default:
                yn6 yn6Var2 = (yn6) obj;
                yn6Var2.N = f;
                yn6Var2.invalidate();
                return;
        }
    }
}
