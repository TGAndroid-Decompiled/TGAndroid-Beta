package defpackage;

import java.util.Arrays;
public final class zxb {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final kk1 a;
    public final j18 b;
    public mw5 d;
    public uxb i;
    public final txb j;
    public final sxb k;
    public final oxb l;
    public final qxb m;
    public final pxb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public p0c c = p0c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public zxb(kk1 kk1Var, j18 j18Var) {
        ?? uxbVar = new uxb(2);
        uxbVar.m = new fy();
        this.j = uxbVar;
        this.k = new uxb(3);
        this.l = new mw5(5, (byte) 2);
        this.m = new qxb();
        this.n = new pxb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = kk1Var;
        this.b = j18Var;
    }

    public final void a(p0c p0cVar) {
        this.a.a();
        this.c = p0cVar;
    }

    public final void b(String str) {
        j18 j18Var = this.b;
        if (j18Var.size() < 0) {
            kk1 kk1Var = this.a;
            j18Var.add(new sk5(kk1Var.f + kk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxb.c(java.lang.Character, boolean):int[]");
    }

    public final uxb d(boolean z) {
        uxb uxbVar;
        if (z) {
            uxbVar = this.j;
            uxbVar.B();
        } else {
            uxbVar = this.k;
            uxbVar.s();
        }
        this.i = uxbVar;
        return uxbVar;
    }

    public final void e() {
        mw5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(mw5 mw5Var) {
        if (!this.e) {
            this.d = mw5Var;
            this.e = true;
            int i = mw5Var.b;
            if (i == 2) {
                this.o = ((txb) mw5Var).e;
                return;
            } else if (i == 3 && ((sxb) mw5Var).m != null) {
                j18 j18Var = this.b;
                if (j18Var.size() < 0) {
                    kk1 kk1Var = this.a;
                    sk5 sk5Var = new sk5();
                    sk5Var.b = kk1Var.f + kk1Var.e;
                    sk5Var.c = "Attributes incorrectly present on end tag";
                    j18Var.add(sk5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        wd6.i("There is an unread token pending!");
    }

    public final void h(String str) {
        if (this.f == null) {
            this.f = str;
            return;
        }
        StringBuilder sb = this.g;
        if (sb.length() == 0) {
            sb.append(this.f);
        }
        sb.append(str);
    }

    public final void i() {
        g(this.n);
    }

    public final void j() {
        g(this.m);
    }

    public final void k() {
        uxb uxbVar = this.i;
        if (uxbVar.g != null) {
            uxbVar.A();
        }
        g(this.i);
    }

    public final void l(p0c p0cVar) {
        j18 j18Var = this.b;
        if (j18Var.size() < 0) {
            kk1 kk1Var = this.a;
            j18Var.add(new sk5(kk1Var.f + kk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{p0cVar}));
        }
    }

    public final void m(p0c p0cVar) {
        j18 j18Var = this.b;
        if (j18Var.size() < 0) {
            kk1 kk1Var = this.a;
            j18Var.add(new sk5(kk1Var.f + kk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(kk1Var.i()), p0cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
