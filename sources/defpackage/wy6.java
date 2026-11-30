package defpackage;

import android.os.RemoteException;
public final class wy6 implements Runnable {
    public final byte a;
    public final cz6 b;

    public wy6(cz6 cz6Var, byte b) {
        this.a = b;
        this.b = cz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz6 cz6Var = this.b;
        switch (b) {
            case 0:
                cz6Var.getClass();
                return;
            case 1:
                synchronized (cz6Var.a) {
                    if (!cz6Var.v) {
                        final qca R0 = cz6Var.t.R0();
                        if (!cz6Var.c.hasMessages(1)) {
                            qca qcaVar = cz6Var.s.c;
                            ei8 ei8Var = R0.a;
                            int i = ei8Var.b;
                            ei8 ei8Var2 = qcaVar.a;
                            if (i == ei8Var2.b && ei8Var.e == ei8Var2.e && ei8Var.h == ei8Var2.h && ei8Var.i == ei8Var2.i) {
                                vy6 vy6Var = cz6Var.g.b;
                                op5 L = vy6Var.L();
                                for (int i2 = 0; i2 < L.size(); i2++) {
                                    final by6 by6Var = (by6) L.get(i2);
                                    vy6Var.D0();
                                    dt2 dt2Var = (dt2) ((ps) vy6Var.c).get(by6Var);
                                    final boolean a0 = vy6Var.a0(by6Var, 16);
                                    final boolean a02 = vy6Var.a0(by6Var, 17);
                                    cz6Var.c(by6Var, new bz6() {
                                        @Override
                                        public final void a(ay6 ay6Var, int i3) {
                                            ay6Var.i(i3, qca.this, a0, a02, by6Var.c);
                                        }
                                    });
                                }
                                try {
                                    cz6Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    bid.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        cz6Var.r();
                        return;
                    }
                    return;
                }
            default:
                cz6Var.r();
                return;
        }
    }
}
