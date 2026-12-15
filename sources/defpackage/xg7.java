package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xg7 implements Runnable {
    public final byte a;
    public final lj7 b;

    public xg7(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.getNotificationCenter().k(2, 64);
                return;
            case 1:
                TLRPC.Dialog dialog = lj7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = lj7Var.M0(Long.valueOf(-j));
                        if (bf2.r0(M0) || M0.restricted) {
                            lj7Var.r4(lj7Var.s2);
                        }
                    } else {
                        lj7Var.r4(dialog);
                    }
                    lj7Var.s2 = null;
                    lj7Var.i5(null);
                    lj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 2:
                lj7Var.p3();
                return;
            case 3:
                lj7Var.getMessagesStorage().x1(false);
                bm.f3(new xg7(lj7Var, (byte) 11));
                return;
            case 4:
                lj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 5:
                lj7Var.G(true);
                return;
            case 6:
                lj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                lj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 8:
                lj7Var.Z1 = false;
                return;
            case 9:
                lj7Var.L(true);
                return;
            case 10:
                lj7Var.Z1 = false;
                return;
            case 11:
                lj7Var.getMessagesController().i5(null);
                lj7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 12:
                lj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 13:
                lj7Var.getNotificationCenter().k(2, 4);
                return;
            case 14:
                lj7Var.K1.clear();
                lj7Var.L1.b();
                lj7Var.M1.clear();
                lj7Var.N1.clear();
                lj7Var.X0.clear();
                lj7Var.Y0.clear();
                lj7Var.Z0.clear();
                lj7Var.U0.b();
                lj7Var.V0.b();
                lj7Var.a1 = 0L;
                lj7Var.b1 = 0L;
                lj7Var.c1 = 0L;
                lj7Var.n0.clear();
                lj7Var.o0.clear();
                lj7Var.a2 = false;
                lj7Var.h2 = null;
                lj7Var.i2 = null;
                return;
            case 15:
                bg4.b("cleanup: isUpdating = false");
                lj7Var.getConnectionsManager().setIsUpdating(false);
                lj7Var.P0.b();
                lj7Var.Q0.clear();
                lj7Var.S0.b();
                lj7Var.R0.clear();
                lj7Var.s0.clear();
                lj7Var.t0.b();
                lj7Var.u0.clear();
                lj7Var.v0.b();
                return;
            case 16:
                lj7Var.getNotificationCenter().k(190, new Object[0]);
                lj7Var.getNotificationCenter().k(186, new Object[0]);
                lj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 17:
                lj7Var.v4();
                return;
            case 18:
                lj7Var.getNotificationCenter().k(2, 4);
                return;
            case 19:
                lj7Var.e2 = false;
                return;
            default:
                lj7Var.z4 = Math.max(0, lj7Var.z4 - 1);
                lj7Var.A4++;
                return;
        }
    }
}
