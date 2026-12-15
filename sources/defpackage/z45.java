package defpackage;
public final class z45 {
    public static final z45 c = new z45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public z45(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        ji6.j("distance must be >= 0");
        throw null;
    }
}
