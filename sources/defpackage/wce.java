package defpackage;
public final class wce implements isa, kc4 {
    public final byte a;
    public final ade b;

    public wce(ade adeVar, byte b) {
        this.a = b;
        this.b = adeVar;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        byte b = this.a;
        ade adeVar = this.b;
        switch (b) {
            case 1:
                adeVar.P0();
                return;
            case 2:
                adeVar.P0();
                return;
            default:
                adeVar.a0.setAlpha(f);
                return;
        }
    }

    @Override
    public final void a0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.e0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
