package defpackage;

import java.util.List;
public final class x46 implements Runnable {
    public final byte a;
    public final t56 b;

    public x46(t56 t56Var, byte b) {
        this.a = b;
        this.b = t56Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        t56 t56Var = this.b;
        switch (b) {
            case 0:
                jie jieVar = t56Var.E0;
                if (jieVar != null) {
                    t56Var.E0 = null;
                    t56Var.removeView(jieVar);
                    return;
                }
                return;
            case 1:
                if (t56Var.i0 != null) {
                    t56Var.k0.postRunnable(new x46(t56Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                b68 b68Var = t56Var.P0;
                if (b68Var != null) {
                    b68Var.invalidate();
                    return;
                }
                return;
            case 3:
                b68 b68Var2 = t56Var.P0;
                if (b68Var2 != null) {
                    b68Var2.invalidate();
                    return;
                }
                return;
            case 4:
                t56Var.e0();
                return;
            default:
                boolean z = nf8.e(t56Var.u1).k;
                int i = 0;
                while (true) {
                    List list = m21.c;
                    if (i < list.size()) {
                        m21 m21Var = (m21) list.get(i);
                        if (z) {
                            d = m21Var.l();
                        } else {
                            d = m21Var.d();
                        }
                        String m = m21Var.m();
                        lb5 lb5Var = new lb5(t56Var, m21Var, d, (byte) 4);
                        r56 r56Var = new r56(t56Var, t56Var.getContext());
                        r56Var.setIcon(d);
                        r56Var.setText(m);
                        r56Var.setSelected(false);
                        r56Var.setOnClickListener(new s35(lb5Var, (byte) 21));
                        r56Var.setOnLongClickListener(new ku(t56Var, (byte) 6));
                        t56Var.x1.a(r56Var, nqh.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
