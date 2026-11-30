package defpackage;
public final class y05 {
    public static final y05 b = new y05(Float.POSITIVE_INFINITY);
    public final float a;

    public y05(float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
        } else {
            wd6.i("epsY must be >= 0");
            throw null;
        }
    }
}
