package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class y3g {
    public static final b4g b;
    public final b4g a;

    static {
        r3g n3gVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            n3gVar = new q3g();
        } else if (i >= 30) {
            n3gVar = new p3g();
        } else if (i >= 29) {
            n3gVar = new o3g();
        } else {
            n3gVar = new n3g();
        }
        b = n3gVar.b().a.a().a.b().a.c();
    }

    public y3g(b4g b4gVar) {
        this.a = b4gVar;
    }

    public b4g a() {
        return this.a;
    }

    public b4g b() {
        return this.a;
    }

    public b4g c() {
        return this.a;
    }

    public ss3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3g)) {
            return false;
        }
        y3g y3gVar = (y3g) obj;
        if (o() == y3gVar.o() && n() == y3gVar.n() && Objects.equals(k(), y3gVar.k()) && Objects.equals(i(), y3gVar.i()) && Objects.equals(e(), y3gVar.e())) {
            return true;
        }
        return false;
    }

    public ex5 f(int i) {
        return ex5.e;
    }

    public ex5 g(int i) {
        if ((i & 8) == 0) {
            return ex5.e;
        }
        ej6.j("Unable to query the maximum insets for IME");
        return null;
    }

    public ex5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public ex5 i() {
        return ex5.e;
    }

    public ex5 j() {
        return k();
    }

    public ex5 k() {
        return ex5.e;
    }

    public ex5 l() {
        return k();
    }

    public b4g m(int i, int i2, int i3, int i4) {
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

    public void q(ex5[] ex5VarArr) {
    }

    public void r(b4g b4gVar) {
    }

    public void s(ex5 ex5Var) {
    }

    public void t(int i) {
    }
}
