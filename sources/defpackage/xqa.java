package defpackage;
public final class xqa implements gj7 {
    public final float a;
    public final short b;

    public xqa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final qq4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && xqa.class == obj.getClass()) {
                xqa xqaVar = (xqa) obj;
                if (this.a == xqaVar.a && this.b == xqaVar.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.a) + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override
    public final void b(cx6 cx6Var) {
    }
}
