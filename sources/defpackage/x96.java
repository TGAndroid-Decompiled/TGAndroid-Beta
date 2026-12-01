package defpackage;

import java.util.List;
public final class x96 implements ida {
    public final ida a;
    public final ida b;

    public x96(ida idaVar, ida idaVar2) {
        idaVar.getClass();
        idaVar2.getClass();
        this.a = idaVar;
        this.b = idaVar2;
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
        Integer b = kib.b(str);
        if (b != null) {
            return b.intValue();
        }
        te6.j(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override
    public final g4f e() {
        return tib.d;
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
        ska.i(nf4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override
    public final ida i(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 != 0) {
                if (i2 == 1) {
                    return this.b;
                }
                nmb.g("Unreached");
                return null;
            }
            return this.a;
        }
        ska.i(nf4.o(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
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
