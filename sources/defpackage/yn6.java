package defpackage;
public final class yn6 implements Runnable {
    public final byte a;
    public final en3 b;

    public yn6(en3 en3Var, byte b) {
        this.a = b;
        this.b = en3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        en3 en3Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new yn6(en3Var, (byte) 1));
                return;
            default:
                en3Var.a("CANCELLED");
                return;
        }
    }
}
