package defpackage;

import android.os.RemoteException;
public final class w07 implements Runnable {
    public final byte a;
    public final c17 b;

    public w07(c17 c17Var, byte b) {
        this.a = b;
        this.b = c17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c17 c17Var = this.b;
        switch (b) {
            case 0:
                c17Var.getClass();
                return;
            case 1:
                synchronized (c17Var.a) {
                    if (!c17Var.v) {
                        final afa R0 = c17Var.t.R0();
                        if (!c17Var.c.hasMessages(1)) {
                            afa afaVar = c17Var.s.c;
                            qk8 qk8Var = R0.a;
                            int i = qk8Var.b;
                            qk8 qk8Var2 = afaVar.a;
                            if (i == qk8Var2.b && qk8Var.e == qk8Var2.e && qk8Var.h == qk8Var2.h && qk8Var.i == qk8Var2.i) {
                                v07 v07Var = c17Var.g.b;
                                pr5 N = v07Var.N();
                                for (int i2 = 0; i2 < N.size(); i2++) {
                                    final b07 b07Var = (b07) N.get(i2);
                                    v07Var.F0();
                                    xt2 xt2Var = (xt2) ((os) v07Var.c).get(b07Var);
                                    final boolean a0 = v07Var.a0(b07Var, 16);
                                    final boolean a02 = v07Var.a0(b07Var, 17);
                                    c17Var.c(b07Var, new b17() {
                                        @Override
                                        public final void e(a07 a07Var, int i3) {
                                            a07Var.i(i3, afa.this, a0, a02, b07Var.c);
                                        }
                                    });
                                }
                                try {
                                    c17Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    ald.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        c17Var.r();
                        return;
                    }
                    return;
                }
            default:
                c17Var.r();
                return;
        }
    }
}
