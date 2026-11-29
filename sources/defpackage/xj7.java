package defpackage;

import j$.util.Objects;
public final class xj7 implements wh7 {
    public final float a;
    public final wj7 b;
    public final wj7 c;

    public xj7(float f, wj7 wj7Var, wj7 wj7Var2) {
        this.a = f;
        this.b = wj7Var;
        this.c = wj7Var2;
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xj7)) {
            return false;
        }
        xj7 xj7Var = (xj7) obj;
        if (Float.compare(this.a, xj7Var.a) != 0 || !Objects.equals(this.b, xj7Var.b) || !Objects.equals(this.c, xj7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        wj7 wj7Var = this.b;
        if (wj7Var != null) {
            i = wj7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        wj7 wj7Var2 = this.c;
        if (wj7Var2 != null) {
            i2 = wj7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(jv6 jv6Var) {
    }
}
