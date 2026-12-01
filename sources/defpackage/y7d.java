package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class y7d {
    public static final b8d b;
    public final b8d a;

    static {
        r7d n7dVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            n7dVar = new q7d();
        } else if (i >= 30) {
            n7dVar = new p7d();
        } else if (i >= 29) {
            n7dVar = new o7d();
        } else {
            n7dVar = new n7d();
        }
        b = n7dVar.b().a.a().a.b().a.c();
    }

    public y7d(b8d b8dVar) {
        this.a = b8dVar;
    }

    public b8d a() {
        return this.a;
    }

    public b8d b() {
        return this.a;
    }

    public b8d c() {
        return this.a;
    }

    public iq3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7d)) {
            return false;
        }
        y7d y7dVar = (y7d) obj;
        if (o() == y7dVar.o() && n() == y7dVar.n() && Objects.equals(k(), y7dVar.k()) && Objects.equals(i(), y7dVar.i()) && Objects.equals(e(), y7dVar.e())) {
            return true;
        }
        return false;
    }

    public kt5 f(int i) {
        return kt5.e;
    }

    public kt5 g(int i) {
        if ((i & 8) == 0) {
            return kt5.e;
        }
        te6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public kt5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public kt5 i() {
        return kt5.e;
    }

    public kt5 j() {
        return k();
    }

    public kt5 k() {
        return kt5.e;
    }

    public kt5 l() {
        return k();
    }

    public b8d m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void d(View view) {
    }

    public void q(kt5[] kt5VarArr) {
    }

    public void r(b8d b8dVar) {
    }

    public void s(kt5 kt5Var) {
    }

    public void t(int i) {
    }
}
