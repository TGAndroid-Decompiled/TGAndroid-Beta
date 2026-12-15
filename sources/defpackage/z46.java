package defpackage;
public final class z46 implements w58 {
    public final byte a;
    public final awb b;
    public final float c;

    public z46(awb awbVar, float f, byte b) {
        this.a = b;
        this.b = awbVar;
        this.c = f;
    }

    @Override
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        awb awbVar = this.b;
        switch (b) {
            case 0:
                awbVar.B0 = true;
                awbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                awbVar.B0 = true;
                awbVar.setBaseFontSize((int) (f2 * f));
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
