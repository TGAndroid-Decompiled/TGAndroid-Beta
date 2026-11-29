package defpackage;
public final class z05 {
    public static final z05 b = new z05(Float.POSITIVE_INFINITY);
    public final float a;

    public z05(float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
        } else {
            no5.i("epsY must be >= 0");
            throw null;
        }
    }
}
