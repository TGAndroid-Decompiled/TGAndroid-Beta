package defpackage;

import java.util.Arrays;
public final class w1c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final pl1 a;
    public final s48 b;
    public vy5 d;
    public r1c i;
    public final q1c j;
    public final p1c k;
    public final l1c l;
    public final n1c m;
    public final m1c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public m4c c = m4c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public w1c(pl1 pl1Var, s48 s48Var) {
        ?? r1cVar = new r1c(2);
        r1cVar.m = new kz();
        this.j = r1cVar;
        this.k = new r1c(3);
        this.l = new vy5(5, (byte) 2);
        this.m = new n1c();
        this.n = new m1c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = pl1Var;
        this.b = s48Var;
    }

    public final void a(m4c m4cVar) {
        this.a.a();
        this.c = m4cVar;
    }

    public final void b(String str) {
        s48 s48Var = this.b;
        if (s48Var.size() < 0) {
            pl1 pl1Var = this.a;
            s48Var.add(new ym5(pl1Var.f + pl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1c.c(java.lang.Character, boolean):int[]");
    }

    public final r1c d(boolean z) {
        r1c r1cVar;
        if (z) {
            r1cVar = this.j;
            r1cVar.B();
        } else {
            r1cVar = this.k;
            r1cVar.s();
        }
        this.i = r1cVar;
        return r1cVar;
    }

    public final void e() {
        vy5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(vy5 vy5Var) {
        if (!this.e) {
            this.d = vy5Var;
            this.e = true;
            int i = vy5Var.b;
            if (i == 2) {
                this.o = ((q1c) vy5Var).e;
                return;
            } else if (i == 3 && ((p1c) vy5Var).m != null) {
                s48 s48Var = this.b;
                if (s48Var.size() < 0) {
                    pl1 pl1Var = this.a;
                    ym5 ym5Var = new ym5();
                    ym5Var.b = pl1Var.f + pl1Var.e;
                    ym5Var.c = "Attributes incorrectly present on end tag";
                    s48Var.add(ym5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        eg6.i("There is an unread token pending!");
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
        r1c r1cVar = this.i;
        if (r1cVar.g != null) {
            r1cVar.A();
        }
        g(this.i);
    }

    public final void l(m4c m4cVar) {
        s48 s48Var = this.b;
        if (s48Var.size() < 0) {
            pl1 pl1Var = this.a;
            s48Var.add(new ym5(pl1Var.f + pl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{m4cVar}));
        }
    }

    public final void m(m4c m4cVar) {
        s48 s48Var = this.b;
        if (s48Var.size() < 0) {
            pl1 pl1Var = this.a;
            s48Var.add(new ym5(pl1Var.f + pl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(pl1Var.i()), m4cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
