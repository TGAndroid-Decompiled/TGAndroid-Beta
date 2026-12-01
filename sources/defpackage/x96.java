package defpackage;

import java.util.List;
public final class x96 implements mda {
    public final mda a;
    public final mda b;

    public x96(mda mdaVar, mda mdaVar2) {
        mdaVar.getClass();
        mdaVar2.getClass();
        this.a = mdaVar;
        this.b = mdaVar2;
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
        Integer b = oib.b(str);
        if (b != null) {
            return b.intValue();
        }
        te6.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final k4f e() {
        return xib.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof x96) {
                x96 x96Var = (x96) obj;
                if (!uu5.a(this.a, x96Var.a) || !uu5.a(this.b, x96Var.b)) {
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
        return f44.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return f44.a;
        }
        wka.h(nf4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final mda i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                rmb.g("Unreached");
                return null;
            }
            return this.a;
        }
        wka.h(nf4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
