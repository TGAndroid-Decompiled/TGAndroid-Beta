package defpackage;
public final class wva implements il7 {
    public final float a;
    public final short b;

    public wva(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final sr4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wva.class == obj.getClass()) {
                wva wvaVar = (wva) obj;
                if (this.a == wvaVar.a && this.b == wvaVar.b) {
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
    public final void b(sy6 sy6Var) {
    }
}
