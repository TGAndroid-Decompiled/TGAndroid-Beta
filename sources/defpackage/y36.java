package defpackage;
public final class y36 implements o48 {
    public final byte a;
    public final bub b;
    public final float c;

    public y36(bub bubVar, float f, byte b) {
        this.a = b;
        this.b = bubVar;
        this.c = f;
    }

    @Override
    public final void O(float f) {
        byte b = this.a;
        float f2 = this.c;
        bub bubVar = this.b;
        switch (b) {
            case 0:
                bubVar.B0 = true;
                bubVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                bubVar.B0 = true;
                bubVar.setBaseFontSize((int) (f2 * f));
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
