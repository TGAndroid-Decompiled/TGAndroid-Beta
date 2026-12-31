package defpackage;
public final class yz5 implements Runnable {
    public final byte a;
    public final a06 b;
    public final boolean c;

    public yz5(a06 a06Var, boolean z, byte b) {
        this.a = b;
        this.b = a06Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a06 a06Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new yz5(a06Var, z, (byte) 1));
                return;
            default:
                a06Var.setJoinRequest(z);
                return;
        }
    }
}
