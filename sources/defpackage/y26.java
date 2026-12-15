package defpackage;
public final class y26 implements Runnable {
    public final byte a;
    public final z26 b;
    public final boolean c;
    public final boolean d;

    public y26(z26 z26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = z26Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        z26 z26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new y26(z26Var, z2, z, (byte) 1));
                return;
            default:
                z26Var.setJoinRequest(z2);
                z26Var.setJoinToSend(z);
                return;
        }
    }
}
