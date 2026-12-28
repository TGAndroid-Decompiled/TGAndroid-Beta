package defpackage;
public final class yg7 implements Runnable {
    public final byte a;
    public final gj7 b;

    public yg7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                yxb yxbVar = gj7Var.v2;
                if (yxbVar != null) {
                    long j = yxbVar.id;
                    if (j < 0) {
                        tub O0 = gj7Var.O0(Long.valueOf(-j));
                        if (pe2.r0(O0) || O0.restricted) {
                            gj7Var.x4(gj7Var.v2);
                        }
                    } else {
                        gj7Var.x4(yxbVar);
                    }
                    gj7Var.v2 = null;
                    gj7Var.o5(null);
                    gj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 1:
                gj7Var.u3();
                return;
            case 2:
                gj7Var.getMessagesStorage().y1(false);
                nm.h3(new yg7(gj7Var, (byte) 10));
                return;
            case 3:
                gj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                gj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 5:
                gj7Var.G(true);
                return;
            case 6:
                gj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                gj7Var.c2 = false;
                return;
            case 8:
                gj7Var.c2 = false;
                return;
            case 9:
                gj7Var.L(true);
                return;
            case 10:
                gj7Var.getMessagesController().o5(null);
                gj7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                gj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                gj7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                gj7Var.u3();
                return;
            case 14:
                gj7Var.getNotificationCenter().k(2, 4);
                return;
            case 15:
                gj7Var.N1.clear();
                gj7Var.O1.b();
                gj7Var.P1.clear();
                gj7Var.Q1.clear();
                gj7Var.a1.clear();
                gj7Var.b1.clear();
                gj7Var.c1.clear();
                gj7Var.X0.b();
                gj7Var.Y0.b();
                gj7Var.d1 = 0L;
                gj7Var.e1 = 0L;
                gj7Var.f1 = 0L;
                gj7Var.q0.clear();
                gj7Var.r0.clear();
                gj7Var.d2 = false;
                gj7Var.k2 = null;
                gj7Var.l2 = null;
                return;
            case 16:
                tg4.b("cleanup: isUpdating = false");
                gj7Var.getConnectionsManager().setIsUpdating(false);
                gj7Var.S0.b();
                gj7Var.T0.clear();
                gj7Var.V0.b();
                gj7Var.U0.clear();
                gj7Var.v0.clear();
                gj7Var.w0.b();
                gj7Var.x0.clear();
                gj7Var.y0.b();
                return;
            case 17:
                gj7Var.getNotificationCenter().k(190, new Object[0]);
                gj7Var.getNotificationCenter().k(186, new Object[0]);
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 18:
                gj7 messagesController = gj7Var.getMessagesController();
                gj7Var.getNotificationCenter().a(messagesController, 141);
                gj7Var.getNotificationCenter().a(messagesController, 142);
                gj7Var.getNotificationCenter().a(messagesController, 143);
                gj7Var.getNotificationCenter().a(messagesController, 145);
                gj7Var.getNotificationCenter().a(messagesController, 146);
                gj7Var.getNotificationCenter().a(messagesController, 21);
                gj7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 19:
                gj7Var.B4();
                return;
            default:
                gj7Var.D4 = Math.max(0, gj7Var.D4 - 1);
                gj7Var.E4++;
                return;
        }
    }
}
