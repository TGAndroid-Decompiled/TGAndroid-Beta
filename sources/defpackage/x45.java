package defpackage;
public final class x45 {
    public static final x45 c = new x45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public x45(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        hi6.j("distance must be >= 0");
        throw null;
    }
}
