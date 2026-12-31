package defpackage;

import java.util.List;
public final class wr8 implements hca {
    public final String a;
    public final vr8 b;

    public wr8(String str, vr8 vr8Var) {
        vr8Var.getClass();
        this.a = str;
        this.b = vr8Var;
    }

    @Override
    public final String a() {
        return this.a;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final int d(String str) {
        str.getClass();
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override
    public final z8i e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wr8) {
                wr8 wr8Var = (wr8) obj;
                if (this.a.equals(wr8Var.a) && lv5.a(this.b, wr8Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final String g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override
    public final List getAnnotations() {
        return f44.a;
    }

    @Override
    public final List h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override
    public final hca i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
