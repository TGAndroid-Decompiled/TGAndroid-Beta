package defpackage;
public final class x06 implements Runnable {
    public final byte a;
    public final z06 b;
    public final boolean c;

    public x06(z06 z06Var, boolean z, byte b) {
        this.a = b;
        this.b = z06Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        z06 z06Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new x06(z06Var, z, (byte) 1));
                return;
            default:
                z06Var.setJoinRequest(z);
                return;
        }
    }
}
