package defpackage;
public final class xc8 implements Runnable {
    public final byte a;
    public final sd8 b;
    public final k7a c;

    public xc8(sd8 sd8Var, k7a k7aVar, byte b) {
        this.a = b;
        this.b = sd8Var;
        this.c = k7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k7a k7aVar = this.c;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.x0(k7aVar, true);
                return;
            default:
                sd8Var.v0(k7aVar);
                return;
        }
    }
}
