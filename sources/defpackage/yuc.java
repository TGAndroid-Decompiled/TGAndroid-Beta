package defpackage;
public final class yuc implements zt3 {
    public final byte a;
    public final evc b;

    public yuc(evc evcVar, byte b) {
        this.a = b;
        this.b = evcVar;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        evc evcVar = this.b;
        switch (b) {
            case 0:
                evcVar.c.setScaleX(f);
                evcVar.c.setScaleY(f);
                return;
            default:
                evcVar.Q = f2;
                return;
        }
    }
}
