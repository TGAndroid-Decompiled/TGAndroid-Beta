package defpackage;
public final class y5a extends d6 {
    public final r7 a;
    public final long b;
    public final z5a c;

    public y5a(z5a z5aVar, r7 r7Var, long j) {
        this.c = z5aVar;
        this.a = r7Var;
        this.b = j;
    }

    @Override
    public final void b(int i) {
        boolean w;
        a8 a8Var;
        a8 a8Var2;
        z5a z5aVar = this.c;
        v0b v0bVar = z5aVar.T1;
        if (i == 1) {
            jw5 jw5Var = z5aVar.Y1;
            if (jw5Var != null) {
                jw5Var.v();
            }
            jw5 I = jw5.I(z5aVar.c, z5aVar.J0, this.a);
            z5aVar.Y1 = I;
            long e = wec.h(z5aVar.a).e();
            long j = this.b;
            if (j == e) {
                w = true;
            } else if (j >= 0) {
                w = false;
            } else {
                w = gd2.w(5, ef7.s1(z5aVar.a).M0(Long.valueOf(-j)));
            }
            a8 a8Var3 = new a8(0, I.d, I.e, false, false);
            I.c(a8Var3);
            I.k();
            a8 g = I.g();
            g.setText(xd6.M0(2131750146, null));
            a8 g2 = I.g();
            g2.setText(xd6.M0(2131750150, null));
            a8 g3 = I.g();
            g3.setText(xd6.M0(2131750145, null));
            a8 g4 = I.g();
            g4.setText(xd6.M0(2131750147, null));
            if (w) {
                I.k();
                a8 g5 = I.g();
                g5.setText(xd6.M0(2131750152, null));
                a8 g6 = I.g();
                g6.setText(xd6.M0(2131750151, null));
                a8Var2 = g6;
                a8Var = g5;
            } else {
                a8Var = null;
                a8Var2 = null;
            }
            x5a x5aVar = new x5a(this, a8Var3, g, g2, g3, g4, w, a8Var, a8Var2);
            x5aVar.run();
            a8Var3.setOnClickListener(new b19(this, x5aVar, (byte) 9));
            tx8.j(g, v0bVar, x5aVar, 1);
            tx8.j(g2, v0bVar, x5aVar, 2);
            tx8.j(g3, v0bVar, x5aVar, 4);
            tx8.j(g4, v0bVar, x5aVar, 8);
            if (w) {
                tx8.j(a8Var, v0bVar, x5aVar, 256);
                tx8.j(a8Var2, v0bVar, x5aVar, 512);
            }
            I.j0 = true;
            I.O = false;
            I.s = (short) 0;
            I.c0();
        } else if (i == -1) {
            z5aVar.dismiss();
        }
    }
}
