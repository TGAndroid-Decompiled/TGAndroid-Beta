package defpackage;

import j$.util.Objects;
import java.util.List;
public final class z26 implements za4 {
    public bb4 b;
    public byte c;
    public int d;
    public int e;
    public xn7 g;
    public yd3 h;
    public jj2 i;
    public io7 j;
    public final p68 a = new p68(2);
    public long f = -1;

    @Override
    public final int b(defpackage.ab4 r26, defpackage.e31 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z26.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        String v;
        p68 p68Var = this.a;
        p68Var.K(2);
        ((yd3) ab4Var).f(p68Var.a, 0, 2, false);
        if (p68Var.H() == 65496) {
            while (true) {
                yd3 yd3Var = (yd3) ab4Var;
                p68Var.K(2);
                yd3Var.f(p68Var.a, 0, 2, false);
                int H = p68Var.H();
                this.d = H;
                if (H == 65498) {
                    break;
                }
                p68Var.K(2);
                yd3Var.f(p68Var.a, 0, 2, false);
                int H2 = p68Var.H() - 2;
                if (H2 < 0) {
                    break;
                } else if (this.d != 65505) {
                    yd3Var.a(H2, false);
                } else {
                    p68Var.K(H2);
                    yd3Var.f(p68Var.a, 0, H2, false);
                    if (Objects.equals(p68Var.v(), "http://ns.adobe.com/xap/1.0/") && (v = p68Var.v()) != null) {
                        for (int i = 0; i < 4; i++) {
                            if (v.contains(dtd.a[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                        continue;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            io7 io7Var = this.j;
            io7Var.getClass();
            io7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.b = bb4Var;
    }

    public final void g() {
        bb4 bb4Var = this.b;
        bb4Var.getClass();
        bb4Var.C();
        this.b.w0(new zd0(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override
    public final void release() {
        io7 io7Var = this.j;
        if (io7Var != null) {
            io7Var.getClass();
        }
    }

    @Override
    public final za4 a() {
        return this;
    }
}
