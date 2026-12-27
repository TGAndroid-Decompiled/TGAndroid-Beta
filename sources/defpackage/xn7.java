package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xn7 implements Runnable {
    public final byte a;
    public final kq7 b;

    public xn7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.u3();
                return;
            case 1:
                kq7Var.getNotificationCenter().k(2, 64);
                return;
            case 2:
                kq7Var.u3();
                return;
            case 3:
                TLRPC.Dialog dialog = kq7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(-j));
                        if (yg2.r0(O0) || O0.restricted) {
                            kq7Var.x4(kq7Var.v2);
                        }
                    } else {
                        kq7Var.x4(dialog);
                    }
                    kq7Var.v2 = null;
                    kq7Var.o5(null);
                    kq7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 4:
                kq7Var.getMessagesStorage().y1(false);
                an.h3(new xn7(kq7Var, (byte) 12));
                return;
            case 5:
                kq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                kq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                kq7Var.G(true);
                return;
            case 8:
                kq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 9:
                kq7Var.c2 = false;
                return;
            case 10:
                kq7Var.L(true);
                return;
            case 11:
                kq7Var.c2 = false;
                return;
            case 12:
                kq7Var.getMessagesController().o5(null);
                kq7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 13:
                kq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 14:
                kq7Var.getNotificationCenter().k(2, 4);
                return;
            case 15:
                kq7Var.N1.clear();
                kq7Var.O1.b();
                kq7Var.P1.clear();
                kq7Var.Q1.clear();
                kq7Var.a1.clear();
                kq7Var.b1.clear();
                kq7Var.c1.clear();
                kq7Var.X0.b();
                kq7Var.Y0.b();
                kq7Var.d1 = 0L;
                kq7Var.e1 = 0L;
                kq7Var.f1 = 0L;
                kq7Var.q0.clear();
                kq7Var.r0.clear();
                kq7Var.d2 = false;
                kq7Var.k2 = null;
                kq7Var.l2 = null;
                return;
            case 16:
                mk4.b("cleanup: isUpdating = false");
                kq7Var.getConnectionsManager().setIsUpdating(false);
                kq7Var.S0.b();
                kq7Var.T0.clear();
                kq7Var.V0.b();
                kq7Var.U0.clear();
                kq7Var.v0.clear();
                kq7Var.w0.b();
                kq7Var.x0.clear();
                kq7Var.y0.b();
                return;
            case 17:
                kq7Var.getNotificationCenter().k(190, new Object[0]);
                kq7Var.getNotificationCenter().k(186, new Object[0]);
                kq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 18:
                kq7Var.B4();
                return;
            case 19:
                kq7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                kq7Var.D4 = Math.max(0, kq7Var.D4 - 1);
                kq7Var.E4++;
                return;
        }
    }
}
