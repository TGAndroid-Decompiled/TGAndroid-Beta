package defpackage;

import java.util.List;
public final class y46 implements Runnable {
    public final byte a;
    public final u56 b;

    public y46(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                hle hleVar = u56Var.E0;
                if (hleVar != null) {
                    u56Var.E0 = null;
                    u56Var.removeView(hleVar);
                    return;
                }
                return;
            case 1:
                if (u56Var.i0 != null) {
                    u56Var.k0.postRunnable(new y46(u56Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                t78 t78Var = u56Var.P0;
                if (t78Var != null) {
                    t78Var.invalidate();
                    return;
                }
                return;
            case 3:
                t78 t78Var2 = u56Var.P0;
                if (t78Var2 != null) {
                    t78Var2.invalidate();
                    return;
                }
                return;
            case 4:
                u56Var.e0();
                return;
            default:
                boolean z = fh8.e(u56Var.u1).k;
                int i = 0;
                while (true) {
                    List list = n21.c;
                    if (i < list.size()) {
                        n21 n21Var = (n21) list.get(i);
                        if (z) {
                            d = n21Var.l();
                        } else {
                            d = n21Var.d();
                        }
                        String m = n21Var.m();
                        nb5 nb5Var = new nb5(u56Var, n21Var, d, (byte) 4);
                        s56 s56Var = new s56(u56Var, u56Var.getContext());
                        s56Var.setIcon(d);
                        s56Var.setText(m);
                        s56Var.setSelected(false);
                        s56Var.setOnClickListener(new t35(nb5Var, (byte) 21));
                        s56Var.setOnLongClickListener(new ku(u56Var, (byte) 6));
                        u56Var.x1.a(s56Var, euh.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
