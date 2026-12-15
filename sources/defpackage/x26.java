package defpackage;
public final class x26 implements Runnable {
    public final byte a;
    public final z26 b;
    public final boolean c;

    public x26(z26 z26Var, boolean z, byte b) {
        this.a = b;
        this.b = z26Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        z26 z26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new x26(z26Var, z, (byte) 1));
                return;
            default:
                z26Var.setJoinRequest(z);
                return;
        }
    }
}
