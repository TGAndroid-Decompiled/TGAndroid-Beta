package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class ygd {
    public static final bhd b;
    public final bhd a;

    static {
        rgd ngdVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ngdVar = new qgd();
        } else if (i >= 30) {
            ngdVar = new pgd();
        } else if (i >= 29) {
            ngdVar = new ogd();
        } else {
            ngdVar = new ngd();
        }
        b = ngdVar.b().a.a().a.b().a.c();
    }

    public ygd(bhd bhdVar) {
        this.a = bhdVar;
    }

    public bhd a() {
        return this.a;
    }

    public bhd b() {
        return this.a;
    }

    public bhd c() {
        return this.a;
    }

    public fs3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ygd)) {
            return false;
        }
        ygd ygdVar = (ygd) obj;
        if (o() == ygdVar.o() && n() == ygdVar.n() && Objects.equals(k(), ygdVar.k()) && Objects.equals(i(), ygdVar.i()) && Objects.equals(e(), ygdVar.e())) {
            return true;
        }
        return false;
    }

    public hx5 f(int i) {
        return hx5.e;
    }

    public hx5 g(int i) {
        if ((i & 8) == 0) {
            return hx5.e;
        }
        vi6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public hx5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public hx5 i() {
        return hx5.e;
    }

    public hx5 j() {
        return k();
    }

    public hx5 k() {
        return hx5.e;
    }

    public hx5 l() {
        return k();
    }

    public bhd m(int i, int i2, int i3, int i4) {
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

    public void q(hx5[] hx5VarArr) {
    }

    public void r(bhd bhdVar) {
    }

    public void s(hx5 hx5Var) {
    }

    public void t(int i) {
    }
}
