package defpackage;

import java.util.List;
public final class y16 implements Runnable {
    public final byte a;
    public final u26 b;

    public y16(u26 u26Var, byte b) {
        this.a = b;
        this.b = u26Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        u26 u26Var = this.b;
        switch (b) {
            case 0:
                ftb ftbVar = u26Var.U0;
                if (ftbVar != null) {
                    u26Var.U0 = null;
                    u26Var.removeView(ftbVar);
                    return;
                }
                return;
            case 1:
                if (u26Var.y0 != null) {
                    u26Var.A0.postRunnable(new y16(u26Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                f28 f28Var = u26Var.f1;
                if (f28Var != null) {
                    f28Var.invalidate();
                    return;
                }
                return;
            case 3:
                f28 f28Var2 = u26Var.f1;
                if (f28Var2 != null) {
                    f28Var2.invalidate();
                    return;
                }
                return;
            case 4:
                u26Var.m0();
                return;
            default:
                boolean z = ac8.e(u26Var.J1).k;
                int i = 0;
                while (true) {
                    List list = t11.c;
                    if (i < list.size()) {
                        t11 t11Var = (t11) list.get(i);
                        if (z) {
                            d = t11Var.l();
                        } else {
                            d = t11Var.d();
                        }
                        String m = t11Var.m();
                        fa5 fa5Var = new fa5(u26Var, t11Var, d, (byte) 3);
                        s26 s26Var = new s26(u26Var, u26Var.getContext());
                        s26Var.setIcon(d);
                        s26Var.setText(m);
                        s26Var.setSelected(false);
                        s26Var.setOnClickListener(new oe5(fa5Var, (byte) 15));
                        s26Var.setOnLongClickListener(new mt(u26Var, (byte) 5));
                        u26Var.M1.a(s26Var, sye.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
