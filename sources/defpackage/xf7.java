package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xf7 implements Runnable {
    public final byte a;
    public final li7 b;

    public xf7(li7 li7Var, byte b) {
        this.a = b;
        this.b = li7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.getNotificationCenter().k(2, 64);
                return;
            case 1:
                TLRPC.Dialog dialog = li7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = li7Var.M0(Long.valueOf(-j));
                        if (ve2.r0(M0) || M0.restricted) {
                            li7Var.r4(li7Var.s2);
                        }
                    } else {
                        li7Var.r4(dialog);
                    }
                    li7Var.s2 = null;
                    li7Var.i5(null);
                    li7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 2:
                li7Var.p3();
                return;
            case 3:
                li7Var.getMessagesStorage().v1(false);
                am.f3(new xf7(li7Var, (byte) 11));
                return;
            case 4:
                li7Var.getNotificationCenter().k(2, 8192);
                return;
            case 5:
                li7Var.G(true);
                return;
            case 6:
                li7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                li7Var.getNotificationCenter().k(2, 8192);
                return;
            case 8:
                li7Var.Z1 = false;
                return;
            case 9:
                li7Var.L(true);
                return;
            case 10:
                li7Var.Z1 = false;
                return;
            case 11:
                li7Var.getMessagesController().i5(null);
                li7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 12:
                li7Var.getNotificationCenter().k(2, 8192);
                return;
            case 13:
                li7Var.getNotificationCenter().k(2, 4);
                return;
            case 14:
                li7Var.K1.clear();
                li7Var.L1.b();
                li7Var.M1.clear();
                li7Var.N1.clear();
                li7Var.X0.clear();
                li7Var.Y0.clear();
                li7Var.Z0.clear();
                li7Var.U0.b();
                li7Var.V0.b();
                li7Var.a1 = 0L;
                li7Var.b1 = 0L;
                li7Var.c1 = 0L;
                li7Var.n0.clear();
                li7Var.o0.clear();
                li7Var.a2 = false;
                li7Var.h2 = null;
                li7Var.i2 = null;
                return;
            case 15:
                lf4.b("cleanup: isUpdating = false");
                li7Var.getConnectionsManager().setIsUpdating(false);
                li7Var.P0.b();
                li7Var.Q0.clear();
                li7Var.S0.b();
                li7Var.R0.clear();
                li7Var.s0.clear();
                li7Var.t0.b();
                li7Var.u0.clear();
                li7Var.v0.b();
                return;
            case 16:
                li7Var.getNotificationCenter().k(190, new Object[0]);
                li7Var.getNotificationCenter().k(186, new Object[0]);
                li7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 17:
                li7Var.v4();
                return;
            case 18:
                li7Var.getNotificationCenter().k(2, 4);
                return;
            case 19:
                li7Var.e2 = false;
                return;
            default:
                li7Var.z4 = Math.max(0, li7Var.z4 - 1);
                li7Var.A4++;
                return;
        }
    }
}
