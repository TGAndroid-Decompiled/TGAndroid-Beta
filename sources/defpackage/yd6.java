package defpackage;

import java.util.List;
public final class yd6 implements nja {
    public final nja a;
    public final nja b;

    public yd6(nja njaVar, nja njaVar2) {
        njaVar.getClass();
        njaVar2.getClass();
        this.a = njaVar;
        this.b = njaVar2;
    }

    @Override
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final int d(String str) {
        str.getClass();
        Integer b = qpb.b(str);
        if (b != null) {
            return b.intValue();
        }
        vi6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final hdf e() {
        return zpb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yd6) {
                yd6 yd6Var = (yd6) obj;
                if (!ry5.a(this.a, yd6Var.a) || !ry5.a(this.b, yd6Var.b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int f() {
        return 2;
    }

    @Override
    public final String g(int i) {
        return String.valueOf(i);
    }

    @Override
    public final List getAnnotations() {
        return w54.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return w54.a;
        }
        ila.j(ho4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final nja i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                cub.b("Unreached");
                return null;
            }
            return this.a;
        }
        ila.j(ho4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    @Override
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
