package defpackage;
public final class y8a extends d6 {
    public final s7 a;
    public final long b;
    public final z8a c;

    public y8a(z8a z8aVar, s7 s7Var, long j) {
        this.c = z8aVar;
        this.a = s7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        b8 b8Var;
        b8 b8Var2;
        z8a z8aVar = this.c;
        f4b f4bVar = z8aVar.P1;
        if (i == 1) {
            ny5 ny5Var = z8aVar.U1;
            if (ny5Var != null) {
                ny5Var.v();
            }
            ny5 I = ny5.I(z8aVar.c, z8aVar.H0, this.a);
            z8aVar.U1 = I;
            long e = nic.h(z8aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = ne2.w(5, kh7.s1(z8aVar.a).M0(Long.valueOf(-j)));
            }
            b8 b8Var3 = new b8(0, I.d, I.e, false, false);
            I.c(b8Var3);
            I.k();
            b8 g = I.g();
            g.setText(ag6.M0(2131750146, null));
            b8 g2 = I.g();
            g2.setText(ag6.M0(2131750150, null));
            b8 g3 = I.g();
            g3.setText(ag6.M0(2131750145, null));
            b8 g4 = I.g();
            g4.setText(ag6.M0(2131750147, null));
            if (w) {
                I.k();
                b8 g5 = I.g();
                g5.setText(ag6.M0(2131750152, null));
                b8 g6 = I.g();
                g6.setText(ag6.M0(2131750151, null));
                b8Var2 = g6;
                b8Var = g5;
            } else {
                b8Var = null;
                b8Var2 = null;
            }
            x8a x8aVar = new x8a(this, b8Var3, g, g2, g3, g4, w, b8Var, b8Var2);
            x8aVar.run();
            b8Var3.setOnClickListener(new o39(this, x8aVar, (byte) 10));
            w09.k(g, f4bVar, x8aVar, 1);
            w09.k(g2, f4bVar, x8aVar, 2);
            w09.k(g3, f4bVar, x8aVar, 4);
            w09.k(g4, f4bVar, x8aVar, 8);
            if (w) {
                w09.k(b8Var, f4bVar, x8aVar, 256);
                w09.k(b8Var2, f4bVar, x8aVar, 512);
            }
            I.p0 = true;
            I.P = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            z8aVar.dismiss();
        }
    }
}
