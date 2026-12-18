package defpackage;

import j$.util.Objects;
public final class zt7 implements cs7 {
    public final float a;
    public final yt7 b;
    public final yt7 c;

    public zt7(float f, yt7 yt7Var, yt7 yt7Var2) {
        this.a = f;
        this.b = yt7Var;
        this.c = yt7Var2;
    }

    @Override
    public final ew4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zt7)) {
            return false;
        }
        zt7 zt7Var = (zt7) obj;
        if (Float.compare(this.a, zt7Var.a) != 0 || !Objects.equals(this.b, zt7Var.b) || !Objects.equals(this.c, zt7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        yt7 yt7Var = this.b;
        if (yt7Var != null) {
            i = yt7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        yt7 yt7Var2 = this.c;
        if (yt7Var2 != null) {
            i2 = yt7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(m57 m57Var) {
    }
}
