package defpackage;
public final class x63 implements Runnable {
    public final byte a;
    public final e63 b;
    public final s35 c;

    public x63(e63 e63Var, s35 s35Var, byte b) {
        this.a = b;
        this.b = e63Var;
        this.c = s35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                e63Var.b(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new r35("No provider data returned", (byte) 2);
                }
                e63Var.b(obj);
                return;
            default:
                e63Var.b(obj);
                return;
        }
    }
}
