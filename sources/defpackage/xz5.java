package defpackage;

import java.util.List;
public final class xz5 implements Runnable {
    public final byte a;
    public final t06 b;

    public xz5(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                iqb iqbVar = t06Var.Q0;
                if (iqbVar != null) {
                    t06Var.Q0 = null;
                    t06Var.removeView(iqbVar);
                    return;
                }
                return;
            case 1:
                if (t06Var.u0 != null) {
                    t06Var.w0.postRunnable(new xz5(t06Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                pz7 pz7Var = t06Var.b1;
                if (pz7Var != null) {
                    pz7Var.invalidate();
                    return;
                }
                return;
            case 3:
                pz7 pz7Var2 = t06Var.b1;
                if (pz7Var2 != null) {
                    pz7Var2.invalidate();
                    return;
                }
                return;
            case 4:
                t06Var.k0();
                return;
            default:
                boolean z = j98.e(t06Var.F1).k;
                int i = 0;
                while (true) {
                    List list = u11.c;
                    if (i < list.size()) {
                        u11 u11Var = (u11) list.get(i);
                        if (z) {
                            d = u11Var.l();
                        } else {
                            d = u11Var.d();
                        }
                        String m = u11Var.m();
                        d85 d85Var = new d85(t06Var, u11Var, d, (byte) 3);
                        r06 r06Var = new r06(t06Var, t06Var.getContext());
                        r06Var.setIcon(d);
                        r06Var.setText(m);
                        r06Var.setSelected(false);
                        r06Var.setOnClickListener(new fc5(d85Var, (byte) 16));
                        r06Var.setOnLongClickListener(new zt(t06Var, (byte) 5));
                        t06Var.I1.a(r06Var, dve.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
