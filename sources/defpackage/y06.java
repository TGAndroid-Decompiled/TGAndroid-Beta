package defpackage;
public final class y06 implements Runnable {
    public final byte a;
    public final z06 b;
    public final boolean c;
    public final boolean d;

    public y06(z06 z06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = z06Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        z06 z06Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new y06(z06Var, z2, z, (byte) 1));
                return;
            default:
                z06Var.setJoinRequest(z2);
                z06Var.setJoinToSend(z);
                return;
        }
    }
}
