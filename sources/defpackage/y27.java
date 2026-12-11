package defpackage;

import android.os.RemoteException;
public final class y27 implements Runnable {
    public final byte a;
    public final e37 b;

    public y27(e37 e37Var, byte b) {
        this.a = b;
        this.b = e37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                e37Var.getClass();
                return;
            case 1:
                synchronized (e37Var.a) {
                    if (!e37Var.v) {
                        final vha R0 = e37Var.t.R0();
                        if (!e37Var.c.hasMessages(1)) {
                            vha vhaVar = e37Var.s.c;
                            tn8 tn8Var = R0.a;
                            int i = tn8Var.b;
                            tn8 tn8Var2 = vhaVar.a;
                            if (i == tn8Var2.b && tn8Var.e == tn8Var2.e && tn8Var.h == tn8Var2.h && tn8Var.i == tn8Var2.i) {
                                x27 x27Var = e37Var.g.b;
                                bu5 M = x27Var.M();
                                for (int i2 = 0; i2 < M.size(); i2++) {
                                    final d27 d27Var = (d27) M.get(i2);
                                    x27Var.F0();
                                    yu2 yu2Var = (yu2) ((ot) x27Var.c).get(d27Var);
                                    final boolean Z = x27Var.Z(d27Var, 16);
                                    final boolean Z2 = x27Var.Z(d27Var, 17);
                                    e37Var.c(d27Var, new d37() {
                                        @Override
                                        public final void e(c27 c27Var, int i3) {
                                            c27Var.i(i3, vha.this, Z, Z2, d27Var.c);
                                        }
                                    });
                                }
                                try {
                                    e37Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    hod.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        e37Var.r();
                        return;
                    }
                    return;
                }
            default:
                e37Var.r();
                return;
        }
    }
}
