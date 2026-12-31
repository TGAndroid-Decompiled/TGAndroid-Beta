package defpackage;
public final class x16 implements i38 {
    public final byte a;
    public final rse b;
    public final float c;

    public x16(rse rseVar, float f, byte b) {
        this.a = b;
        this.b = rseVar;
        this.c = f;
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }

    @Override
    public final void x1(float f) {
        byte b = this.a;
        float f2 = this.c;
        rse rseVar = this.b;
        switch (b) {
            case 0:
                rseVar.E0 = true;
                rseVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                rseVar.E0 = true;
                rseVar.setBaseFontSize((int) (f2 * f));
                return;
        }
    }
}
