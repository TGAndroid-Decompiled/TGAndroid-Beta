package defpackage;

import java.util.List;
public final class xj6 implements fqa {
    public final fqa a;
    public final fqa b;

    public xj6(fqa fqaVar, fqa fqaVar2) {
        fqaVar.getClass();
        fqaVar2.getClass();
        this.a = fqaVar;
        this.b = fqaVar2;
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
        Integer b = mwb.b(str);
        if (b != null) {
            return b.intValue();
        }
        to6.k(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final xlf e() {
        return vwb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xj6) {
                xj6 xj6Var = (xj6) obj;
                if (!n46.a(this.a, xj6Var.a) || !n46.a(this.b, xj6Var.b)) {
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
        return w94.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return w94.a;
        }
        wfa.n(pl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final fqa i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                qac.g("Unreached");
                return null;
            }
            return this.a;
        }
        wfa.n(pl4.p(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
