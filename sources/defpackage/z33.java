package defpackage;
public final class z33 implements Runnable {
    public final byte a;
    public final a43 b;
    public final z13 c;

    public z33(a43 a43Var, z13 z13Var, byte b) {
        this.a = b;
        this.b = a43Var;
        this.c = z13Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z13 z13Var = this.c;
        a43 a43Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = a43Var.f;
                if (l33Var != null) {
                    l33Var.a(z13Var);
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
            case 1:
                l33 l33Var2 = a43Var.f;
                if (l33Var2 != null) {
                    l33Var2.a(z13Var);
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var3 = a43Var.f;
                if (l33Var3 != null) {
                    l33Var3.a(z13Var);
                    return;
                } else {
                    vu5.e("callback");
                    throw null;
                }
        }
    }
}
