package defpackage;

import android.os.RemoteException;
public final class xz6 implements Runnable {
    public final byte a;
    public final d07 b;

    public xz6(d07 d07Var, byte b) {
        this.a = b;
        this.b = d07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d07 d07Var = this.b;
        switch (b) {
            case 0:
                d07Var.getClass();
                return;
            case 1:
                synchronized (d07Var.a) {
                    if (!d07Var.v) {
                        final wda R0 = d07Var.t.R0();
                        if (!d07Var.c.hasMessages(1)) {
                            wda wdaVar = d07Var.s.c;
                            mj8 mj8Var = R0.a;
                            int i = mj8Var.b;
                            mj8 mj8Var2 = wdaVar.a;
                            if (i == mj8Var2.b && mj8Var.e == mj8Var2.e && mj8Var.h == mj8Var2.h && mj8Var.i == mj8Var2.i) {
                                wz6 wz6Var = d07Var.g.b;
                                sq5 L = wz6Var.L();
                                for (int i2 = 0; i2 < L.size(); i2++) {
                                    final cz6 cz6Var = (cz6) L.get(i2);
                                    wz6Var.B0();
                                    et2 et2Var = (et2) ((ps) wz6Var.c).get(cz6Var);
                                    final boolean Y = wz6Var.Y(cz6Var, 16);
                                    final boolean Y2 = wz6Var.Y(cz6Var, 17);
                                    d07Var.c(cz6Var, new c07() {
                                        @Override
                                        public final void b(bz6 bz6Var, int i3) {
                                            bz6Var.i(i3, wda.this, Y, Y2, cz6Var.c);
                                        }
                                    });
                                }
                                try {
                                    d07Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    xjd.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        d07Var.r();
                        return;
                    }
                    return;
                }
            default:
                d07Var.r();
                return;
        }
    }
}
