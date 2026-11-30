package defpackage;
public final class xb7 implements Runnable {
    public final byte a;
    public final ce7 b;

    public xb7(ce7 ce7Var, byte b) {
        this.a = b;
        this.b = ce7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.p3();
                return;
            case 1:
                ce7Var.p3();
                return;
            case 2:
                ce7Var.getMessagesStorage().u1(false);
                gl.d3(new xb7(ce7Var, (byte) 10));
                return;
            case 3:
                ce7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                ce7Var.X1 = false;
                return;
            case 5:
                ce7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                ce7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                ce7Var.G(true);
                return;
            case 8:
                ce7Var.X1 = false;
                return;
            case 9:
                ce7Var.L(true);
                return;
            case 10:
                ce7Var.getMessagesController().h5(null);
                ce7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                ce7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                ce7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                ce7Var.I1.clear();
                ce7Var.J1.b();
                ce7Var.K1.clear();
                ce7Var.L1.clear();
                ce7Var.V0.clear();
                ce7Var.W0.clear();
                ce7Var.X0.clear();
                ce7Var.S0.b();
                ce7Var.T0.b();
                ce7Var.Y0 = 0L;
                ce7Var.Z0 = 0L;
                ce7Var.a1 = 0L;
                ce7Var.l0.clear();
                ce7Var.m0.clear();
                ce7Var.Y1 = false;
                ce7Var.f2 = null;
                ce7Var.g2 = null;
                return;
            case 14:
                yc4.b("cleanup: isUpdating = false");
                ce7Var.getConnectionsManager().setIsUpdating(false);
                ce7Var.N0.b();
                ce7Var.O0.clear();
                ce7Var.Q0.b();
                ce7Var.P0.clear();
                ce7Var.q0.clear();
                ce7Var.r0.b();
                ce7Var.s0.clear();
                ce7Var.t0.b();
                return;
            case 15:
                ce7Var.getNotificationCenter().k(189, new Object[0]);
                ce7Var.getNotificationCenter().k(185, new Object[0]);
                ce7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 16:
                ce7Var.u4();
                return;
            case 17:
                ce7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                ce7Var.c2 = false;
                return;
        }
    }
}
