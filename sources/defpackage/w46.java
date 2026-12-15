package defpackage;
public final class w46 implements t58 {
    public final byte a;
    public final wvb b;
    public final float c;

    public w46(wvb wvbVar, float f, byte b) {
        this.a = b;
        this.b = wvbVar;
        this.c = f;
    }

    @Override
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        wvb wvbVar = this.b;
        switch (b) {
            case 0:
                wvbVar.B0 = true;
                wvbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                wvbVar.B0 = true;
                wvbVar.setBaseFontSize((int) (f2 * f));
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
