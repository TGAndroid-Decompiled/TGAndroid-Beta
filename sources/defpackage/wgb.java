package defpackage;
public final class wgb implements ag4, g3b {
    public final byte a;
    public final wib b;

    public wgb(wib wibVar, byte b) {
        this.a = b;
        this.b = wibVar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        byte b = this.a;
        wib wibVar = this.b;
        switch (b) {
            case 0:
                wibVar.A1();
                return;
            case 1:
                wibVar.A1();
                return;
            default:
                wibVar.a0.setAlpha(f);
                return;
        }
    }

    @Override
    public final int b() {
        return this.b.e0;
    }

    @Override
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
