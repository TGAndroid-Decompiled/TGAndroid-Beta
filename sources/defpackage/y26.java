package defpackage;
public final class y26 implements Runnable {
    public final byte a;
    public final a36 b;
    public final boolean c;

    public y26(a36 a36Var, boolean z, byte b) {
        this.a = b;
        this.b = a36Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a36 a36Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new y26(a36Var, z, (byte) 1));
                return;
            default:
                a36Var.setJoinRequest(z);
                return;
        }
    }
}
