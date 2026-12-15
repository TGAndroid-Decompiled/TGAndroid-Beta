package defpackage;
public final class w45 {
    public static final w45 c = new w45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public w45(boolean z, float f) {
        if (!Float.isNaN(f) && f >= 0.0f) {
            this.a = f;
            this.b = z;
            return;
        }
        gi6.j("distance must be >= 0");
        throw null;
    }
}
