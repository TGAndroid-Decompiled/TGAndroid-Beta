package defpackage;
public final class x46 implements u58 {
    public final byte a;
    public final yvb b;
    public final float c;

    public x46(yvb yvbVar, float f, byte b) {
        this.a = b;
        this.b = yvbVar;
        this.c = f;
    }

    @Override
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        yvb yvbVar = this.b;
        switch (b) {
            case 0:
                yvbVar.B0 = true;
                yvbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                yvbVar.B0 = true;
                yvbVar.setBaseFontSize((int) (f2 * f));
                return;
        }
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
}
