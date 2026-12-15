package defpackage;
public final class z26 implements Runnable {
    public final byte a;
    public final a36 b;
    public final boolean c;
    public final boolean d;

    public z26(a36 a36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = a36Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        a36 a36Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new z26(a36Var, z2, z, (byte) 1));
                return;
            default:
                a36Var.setJoinRequest(z2);
                a36Var.setJoinToSend(z);
                return;
        }
    }
}
