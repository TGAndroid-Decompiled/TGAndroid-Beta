package defpackage;
public final class zc7 implements Runnable {
    public final byte a;
    public final ef7 b;

    public zc7(ef7 ef7Var, byte b) {
        this.a = b;
        this.b = ef7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.p3();
                return;
            case 1:
                ef7Var.p3();
                return;
            case 2:
                ef7Var.getMessagesStorage().u1(false);
                hl.d3(new zc7(ef7Var, (byte) 10));
                return;
            case 3:
                ef7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                ef7Var.X1 = false;
                return;
            case 5:
                ef7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                ef7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                ef7Var.G(true);
                return;
            case 8:
                ef7Var.X1 = false;
                return;
            case 9:
                ef7Var.L(true);
                return;
            case 10:
                ef7Var.getMessagesController().h5(null);
                ef7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                ef7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                ef7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                ef7Var.I1.clear();
                ef7Var.J1.b();
                ef7Var.K1.clear();
                ef7Var.L1.clear();
                ef7Var.V0.clear();
                ef7Var.W0.clear();
                ef7Var.X0.clear();
                ef7Var.S0.b();
                ef7Var.T0.b();
                ef7Var.Y0 = 0L;
                ef7Var.Z0 = 0L;
                ef7Var.a1 = 0L;
                ef7Var.l0.clear();
                ef7Var.m0.clear();
                ef7Var.Y1 = false;
                ef7Var.f2 = null;
                ef7Var.g2 = null;
                return;
            case 14:
                ed4.b("cleanup: isUpdating = false");
                ef7Var.getConnectionsManager().setIsUpdating(false);
                ef7Var.N0.b();
                ef7Var.O0.clear();
                ef7Var.Q0.b();
                ef7Var.P0.clear();
                ef7Var.q0.clear();
                ef7Var.r0.b();
                ef7Var.s0.clear();
                ef7Var.t0.b();
                return;
            case 15:
                ef7Var.getNotificationCenter().k(188, new Object[0]);
                ef7Var.getNotificationCenter().k(184, new Object[0]);
                ef7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 16:
                ef7Var.u4();
                return;
            case 17:
                ef7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                ef7Var.c2 = false;
                return;
        }
    }
}
