package defpackage;
public final class x33 implements Runnable {
    public final byte a;
    public final a43 b;
    public final Throwable c;

    public x33(a43 a43Var, Throwable th, byte b) {
        this.a = b;
        this.b = a43Var;
        this.c = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        a43 a43Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = a43Var.f;
                if (l33Var != null) {
                    l33Var.a(new w23(new i1((byte) 26), th.getMessage()));
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = a43Var.f;
                if (l33Var2 != null) {
                    l33Var2.a(new y13(th.getMessage(), (byte) 2));
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
        }
    }
}
