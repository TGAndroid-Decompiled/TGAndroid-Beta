package defpackage;

import java.util.Arrays;
public final class zzb {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final jl1 a;
    public final d38 b;
    public ey5 d;
    public uzb i;
    public final tzb j;
    public final szb k;
    public final ozb l;
    public final qzb m;
    public final pzb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public p2c c = p2c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public zzb(jl1 jl1Var, d38 d38Var) {
        ?? uzbVar = new uzb(2);
        uzbVar.m = new ez();
        this.j = uzbVar;
        this.k = new uzb(3);
        this.l = new ey5(5, (byte) 2);
        this.m = new qzb();
        this.n = new pzb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = jl1Var;
        this.b = d38Var;
    }

    public final void a(p2c p2cVar) {
        this.a.a();
        this.c = p2cVar;
    }

    public final void b(String str) {
        d38 d38Var = this.b;
        if (d38Var.size() < 0) {
            jl1 jl1Var = this.a;
            d38Var.add(new jm5(jl1Var.f + jl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zzb.c(java.lang.Character, boolean):int[]");
    }

    public final uzb d(boolean z) {
        uzb uzbVar;
        if (z) {
            uzbVar = this.j;
            uzbVar.B();
        } else {
            uzbVar = this.k;
            uzbVar.s();
        }
        this.i = uzbVar;
        return uzbVar;
    }

    public final void e() {
        ey5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(ey5 ey5Var) {
        if (!this.e) {
            this.d = ey5Var;
            this.e = true;
            int i = ey5Var.b;
            if (i == 2) {
                this.o = ((tzb) ey5Var).e;
                return;
            } else if (i == 3 && ((szb) ey5Var).m != null) {
                d38 d38Var = this.b;
                if (d38Var.size() < 0) {
                    jl1 jl1Var = this.a;
                    jm5 jm5Var = new jm5();
                    jm5Var.b = jl1Var.f + jl1Var.e;
                    jm5Var.c = "Attributes incorrectly present on end tag";
                    d38Var.add(jm5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        nf6.i("There is an unread token pending!");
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
        uzb uzbVar = this.i;
        if (uzbVar.g != null) {
            uzbVar.A();
        }
        g(this.i);
    }

    public final void l(p2c p2cVar) {
        d38 d38Var = this.b;
        if (d38Var.size() < 0) {
            jl1 jl1Var = this.a;
            d38Var.add(new jm5(jl1Var.f + jl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{p2cVar}));
        }
    }

    public final void m(p2c p2cVar) {
        d38 d38Var = this.b;
        if (d38Var.size() < 0) {
            jl1 jl1Var = this.a;
            d38Var.add(new jm5(jl1Var.f + jl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(jl1Var.i()), p2cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
