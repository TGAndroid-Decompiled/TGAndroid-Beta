package defpackage;

import j$.util.Objects;
public final class xu7 implements at7 {
    public final float a;
    public final wu7 b;
    public final wu7 c;

    public xu7(float f, wu7 wu7Var, wu7 wu7Var2) {
        this.a = f;
        this.b = wu7Var;
        this.c = wu7Var2;
    }

    @Override
    public final gx4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xu7)) {
            return false;
        }
        xu7 xu7Var = (xu7) obj;
        if (Float.compare(this.a, xu7Var.a) != 0 || !Objects.equals(this.b, xu7Var.b) || !Objects.equals(this.c, xu7Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        int i2 = 0;
        wu7 wu7Var = this.b;
        if (wu7Var != null) {
            i = wu7Var.hashCode();
        } else {
            i = 0;
        }
        int i3 = (floatToIntBits + i) * 31;
        wu7 wu7Var2 = this.c;
        if (wu7Var2 != null) {
            i2 = wu7Var2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override
    public final void b(j67 j67Var) {
    }
}
