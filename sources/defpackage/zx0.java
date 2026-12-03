package defpackage;
public final class zx0 implements Runnable {
    public final byte a;
    public final jra b;

    public zx0(jra jraVar, byte b) {
        this.a = b;
        this.b = jraVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jra jraVar = this.b;
        switch (b) {
            case 0:
                jraVar.a(true);
                return;
            case 1:
                jraVar.a(true);
                return;
            case 2:
                if (!jraVar.I && jraVar.W) {
                    jraVar.c();
                    return;
                }
                return;
            default:
                jraVar.a(true);
                return;
        }
    }
}
