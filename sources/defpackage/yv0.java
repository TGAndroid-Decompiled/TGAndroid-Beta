package defpackage;
public final class yv0 implements Runnable {
    public final byte a;
    public final zv0 b;

    public yv0(zv0 zv0Var, byte b) {
        this.a = b;
        this.b = zv0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zv0 zv0Var = this.b;
        switch (b) {
            case 0:
                lw0 lw0Var = zv0Var.e;
                pw0 pw0Var = lw0Var.R;
                if (pw0Var != null) {
                    lw0Var.h = false;
                    pw0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                lw0 lw0Var2 = zv0Var.e;
                pw0 pw0Var2 = lw0Var2.R;
                if (pw0Var2 != null) {
                    pw0Var2.G(!lw0Var2.canGoBack(), !lw0Var2.canGoForward());
                    return;
                }
                return;
            default:
                l11.u(zv0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
