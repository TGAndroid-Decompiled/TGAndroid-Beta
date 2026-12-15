package defpackage;
public final class w26 implements Runnable {
    public final byte a;
    public final x26 b;
    public final boolean c;
    public final boolean d;

    public w26(x26 x26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = x26Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        x26 x26Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new w26(x26Var, z2, z, (byte) 1));
                return;
            default:
                x26Var.setJoinRequest(z2);
                x26Var.setJoinToSend(z);
                return;
        }
    }
}
