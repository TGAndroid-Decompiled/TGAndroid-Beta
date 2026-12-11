package defpackage;
public final class z16 implements Runnable {
    public final byte a;
    public final b26 b;
    public final boolean c;

    public z16(b26 b26Var, boolean z, byte b) {
        this.a = b;
        this.b = b26Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b26 b26Var = this.b;
        switch (b) {
            case 0:
                am.f3(new z16(b26Var, z, (byte) 1));
                return;
            default:
                b26Var.setJoinRequest(z);
                return;
        }
    }
}
