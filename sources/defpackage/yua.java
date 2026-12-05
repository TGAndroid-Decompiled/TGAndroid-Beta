package defpackage;
public final class yua implements jk7 {
    public final float a;
    public final short b;

    public yua(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final mr4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && yua.class == obj.getClass()) {
                yua yuaVar = (yua) obj;
                if (this.a == yuaVar.a && this.b == yuaVar.b) {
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
    public final void b(tx6 tx6Var) {
    }
}
