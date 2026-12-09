package defpackage;
public final class w5b implements ab4, ysa {
    public final byte a;
    public final y7b b;

    public w5b(y7b y7bVar, byte b) {
        this.a = b;
        this.b = y7bVar;
    }

    @Override
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.b0;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        byte b = this.a;
        y7b y7bVar = this.b;
        switch (b) {
            case 0:
                y7bVar.s1();
                return;
            case 1:
                y7bVar.s1();
                return;
            default:
                y7bVar.X.setAlpha(f);
                return;
        }
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
