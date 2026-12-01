package defpackage;
public final class y6a extends d6 {
    public final r7 a;
    public final long b;
    public final z6a c;

    public y6a(z6a z6aVar, r7 r7Var, long j) {
        this.c = z6aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        z6a z6aVar = this.c;
        w1b w1bVar = z6aVar.P1;
        if (i == 1) {
            hx5 hx5Var = z6aVar.U1;
            if (hx5Var != null) {
                hx5Var.v();
            }
            hx5 I = hx5.I(z6aVar.c, z6aVar.H0, this.a);
            z6aVar.U1 = I;
            long e = yfc.h(z6aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = ae2.w(5, fg7.s1(z6aVar.a).M0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(ue6.M0(2131750146, null));
            a8 g2 = I.g();
            g2.setText(ue6.M0(2131750150, null));
            a8 g3 = I.g();
            g3.setText(ue6.M0(2131750145, null));
            a8 g4 = I.g();
            g4.setText(ue6.M0(2131750147, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(ue6.M0(2131750152, null));
                a8 g6 = I.g();
                g6.setText(ue6.M0(2131750151, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            x6a x6aVar = new x6a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            x6aVar.run();
            a8Var3.setOnClickListener(new b29(this, x6aVar, (byte) 9));
            ty8.j(g, w1bVar, x6aVar, 1);
            ty8.j(g2, w1bVar, x6aVar, 2);
            ty8.j(g3, w1bVar, x6aVar, 4);
            ty8.j(g4, w1bVar, x6aVar, 8);
            if (w) {
                ty8.j(a8Var, w1bVar, x6aVar, 256);
                ty8.j(a8Var2, w1bVar, x6aVar, 512);
            }
            I.j0 = true;
            I.O = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            z6aVar.dismiss();
        }
    }
}
