package defpackage;

import java.util.List;
public final class z86 implements hca {
    public final hca a;
    public final hca b;

    public z86(hca hcaVar, hca hcaVar2) {
        hcaVar.getClass();
        hcaVar2.getClass();
        this.a = hcaVar;
        this.b = hcaVar2;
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
        Integer b = ihb.b(str);
        if (b != null) {
            return b.intValue();
        }
        wd6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final g3f e() {
        return rhb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof z86) {
                z86 z86Var = (z86) obj;
                if (!xt5.a(this.a, z86Var.a) || !xt5.a(this.b, z86Var.b)) {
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
        return j34.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return j34.a;
        }
        qja.h(se4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final hca i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                llb.g("Unreached");
                return null;
            }
            return this.a;
        }
        qja.h(se4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
