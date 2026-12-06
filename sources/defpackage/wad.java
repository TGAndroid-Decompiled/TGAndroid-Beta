package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;
public class wad {
    public static final zad b;
    public final zad a;

    static {
        pad ladVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ladVar = new oad();
        } else if (i >= 30) {
            ladVar = new nad();
        } else if (i >= 29) {
            ladVar = new mad();
        } else {
            ladVar = new lad();
        }
        b = ladVar.b().a.a().a.b().a.c();
    }

    public wad(zad zadVar) {
        this.a = zadVar;
    }

    public zad a() {
        return this.a;
    }

    public zad b() {
        return this.a;
    }

    public zad c() {
        return this.a;
    }

    public jr3 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wad)) {
            return false;
        }
        wad wadVar = (wad) obj;
        if (o() == wadVar.o() && n() == wadVar.n() && Objects.equals(k(), wadVar.k()) && Objects.equals(i(), wadVar.i()) && Objects.equals(e(), wadVar.e())) {
            return true;
        }
        return false;
    }

    public uu5 f(int i) {
        return uu5.e;
    }

    public uu5 g(int i) {
        if ((i & 8) == 0) {
            return uu5.e;
        }
        eg6.i("Unable to query the maximum insets for IME");
        return null;
    }

    public uu5 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public uu5 i() {
        return uu5.e;
    }

    public uu5 j() {
        return k();
    }

    public uu5 k() {
        return uu5.e;
    }

    public uu5 l() {
        return k();
    }

    public zad m(int i, int i2, int i3, int i4) {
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

    public void q(uu5[] uu5VarArr) {
    }

    public void r(zad zadVar) {
    }

    public void s(uu5 uu5Var) {
    }

    public void t(int i) {
    }
}
