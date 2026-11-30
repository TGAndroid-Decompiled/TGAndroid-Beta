package defpackage;

import java.util.List;
public final class w76 implements bba {
    public final bba a;
    public final bba b;

    public w76(bba bbaVar, bba bbaVar2) {
        bbaVar.getClass();
        bbaVar2.getClass();
        this.a = bbaVar;
        this.b = bbaVar2;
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
        Integer b = bgb.b(str);
        if (b != null) {
            return b.intValue();
        }
        kr5.i(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final m1f e() {
        return kgb.d;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w76) {
                w76 w76Var = (w76) obj;
                if (!us5.a(this.a, w76Var.a) || !us5.a(this.b, w76Var.b)) {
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
        return g34.a;
    }

    @Override
    public final List h(int i) {
        if (i >= 0) {
            return g34.a;
        }
        p0b.a(me4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final bba i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                wtb.i("Unreached");
                return null;
            }
            return this.a;
        }
        p0b.a(me4.n(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
