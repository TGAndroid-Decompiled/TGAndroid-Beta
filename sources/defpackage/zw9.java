package defpackage;
public final class zw9 implements Runnable {
    public final byte a;
    public final ox9 b;
    public final lx9 c;

    public zw9(ox9 ox9Var, lx9 lx9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = ox9Var;
        this.c = lx9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.e.c(this.c.a);
                return;
            case 1:
                this.b.e.c(this.c.a);
                return;
            default:
                ox9 ox9Var = this.b;
                lx9 lx9Var = this.c;
                gfe gfeVar = ox9Var.e;
                long j = lx9Var.a;
                synchronized (gfeVar) {
                    gfeVar.c(j);
                }
                return;
        }
    }

    public zw9(ox9 ox9Var, lx9 lx9Var, int i, byte b) {
        this.a = b;
        this.b = ox9Var;
        this.c = lx9Var;
    }
}
