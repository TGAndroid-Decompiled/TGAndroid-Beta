package defpackage;
public final class w6b implements kt7 {
    public final float a;
    public final short b;

    public w6b(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final cx4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w6b.class == obj.getClass()) {
                w6b w6bVar = (w6b) obj;
                if (this.a == w6bVar.a && this.b == w6bVar.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override
    public final void b(r67 r67Var) {
    }
}
