package defpackage;
public final class y25 {
    public static final y25 c = new y25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public y25(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        zf6.i("distance must be >= 0");
        throw null;
    }
}
