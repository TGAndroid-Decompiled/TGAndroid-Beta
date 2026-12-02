package defpackage;
public final class xv0 implements Runnable {
    public final byte a;
    public final yv0 b;

    public xv0(yv0 yv0Var, byte b) {
        this.a = b;
        this.b = yv0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv0 yv0Var = this.b;
        switch (b) {
            case 0:
                kw0 kw0Var = yv0Var.e;
                ow0 ow0Var = kw0Var.R;
                if (ow0Var != null) {
                    kw0Var.h = false;
                    ow0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                kw0 kw0Var2 = yv0Var.e;
                ow0 ow0Var2 = kw0Var2.R;
                if (ow0Var2 != null) {
                    ow0Var2.G(!kw0Var2.canGoBack(), !kw0Var2.canGoForward());
                    return;
                }
                return;
            default:
                k11.u(yv0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
