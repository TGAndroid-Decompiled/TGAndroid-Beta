package defpackage;
public final class xzc implements yu3 {
    public final byte a;
    public final c0d b;

    public xzc(c0d c0dVar, byte b) {
        this.a = b;
        this.b = c0dVar;
    }

    @Override
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        c0d c0dVar = this.b;
        switch (b) {
            case 0:
                c0dVar.c.setScaleX(f);
                c0dVar.c.setScaleY(f);
                return;
            default:
                c0dVar.Q = f2;
                return;
        }
    }
}
