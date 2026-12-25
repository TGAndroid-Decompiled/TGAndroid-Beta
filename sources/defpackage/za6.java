package defpackage;

import java.util.List;
public final class za6 implements Runnable {
    public final byte a;
    public final wb6 b;

    public za6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                m6c m6cVar = wb6Var.E0;
                if (m6cVar != null) {
                    wb6Var.E0 = null;
                    wb6Var.removeView(m6cVar);
                    return;
                }
                return;
            case 1:
                if (wb6Var.i0 != null) {
                    wb6Var.k0.postRunnable(new za6(wb6Var, (byte) 4), 200L);
                    return;
                }
                return;
            case 2:
                ad8 ad8Var = wb6Var.P0;
                if (ad8Var != null) {
                    ad8Var.invalidate();
                    return;
                }
                return;
            case 3:
                ad8 ad8Var2 = wb6Var.P0;
                if (ad8Var2 != null) {
                    ad8Var2.invalidate();
                    return;
                }
                return;
            case 4:
                wb6Var.f0();
                return;
            default:
                boolean z = vm8.e(wb6Var.u1).k;
                int i = 0;
                while (true) {
                    List list = s31.c;
                    if (i < list.size()) {
                        s31 s31Var = (s31) list.get(i);
                        if (z) {
                            d = s31Var.l();
                        } else {
                            d = s31Var.d();
                        }
                        String m = s31Var.m();
                        tf5 tf5Var = new tf5(wb6Var, s31Var, d, (byte) 4);
                        ub6 ub6Var = new ub6(wb6Var, wb6Var.getContext());
                        ub6Var.setIcon(d);
                        ub6Var.setText(m);
                        ub6Var.setSelected(false);
                        ub6Var.setOnClickListener(new w75(tf5Var, (byte) 21));
                        ub6Var.setOnLongClickListener(new av(wb6Var, (byte) 6));
                        wb6Var.x1.a(ub6Var, eff.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
