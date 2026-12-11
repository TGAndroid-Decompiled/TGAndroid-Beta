package defpackage;
public final class w9a extends d6 {
    public final t7 a;
    public final long b;
    public final x9a c;

    public w9a(x9a x9aVar, t7 t7Var, long j) {
        this.c = x9aVar;
        this.a = t7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        c8 c8Var;
        c8 c8Var2;
        x9a x9aVar = this.c;
        f5b f5bVar = x9aVar.P1;
        if (i == 1) {
            uz5 uz5Var = x9aVar.U1;
            if (uz5Var != null) {
                uz5Var.v();
            }
            uz5 I = uz5.I(x9aVar.c, x9aVar.H0, this.a);
            x9aVar.U1 = I;
            long e = djc.h(x9aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = ve2.w(5, li7.s1(x9aVar.a).M0(Long.valueOf(-j)));
            }
            c8 c8Var3 = new c8(0, I.d, I.e, false, false);
            I.c(c8Var3);
            I.k();
            c8 g = I.g();
            g.setText(jh6.M0(2131750148, null));
            c8 g2 = I.g();
            g2.setText(jh6.M0(2131750152, null));
            c8 g3 = I.g();
            g3.setText(jh6.M0(2131750147, null));
            c8 g4 = I.g();
            g4.setText(jh6.M0(2131750149, null));
            if (w) {
                I.k();
                c8 g5 = I.g();
                g5.setText(jh6.M0(2131750154, null));
                c8 g6 = I.g();
                g6.setText(jh6.M0(2131750153, null));
                c8Var2 = g6;
                c8Var = g5;
            } else {
                c8Var = null;
                c8Var2 = null;
            }
            v9a v9aVar = new v9a(this, c8Var3, g, g2, g3, g4, w, c8Var, c8Var2);
            v9aVar.run();
            c8Var3.setOnClickListener(new gx8(this, v9aVar, (byte) 11));
            d29.l(g, f5bVar, v9aVar, 1);
            d29.l(g2, f5bVar, v9aVar, 2);
            d29.l(g3, f5bVar, v9aVar, 4);
            d29.l(g4, f5bVar, v9aVar, 8);
            if (w) {
                d29.l(c8Var, f5bVar, v9aVar, 256);
                d29.l(c8Var2, f5bVar, v9aVar, 512);
            }
            I.q0 = true;
            I.Q = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            x9aVar.dismiss();
        }
    }
}
