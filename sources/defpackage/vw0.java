package defpackage;
public final class vw0 implements Runnable {
    public final byte a;
    public final ww0 b;

    public vw0(ww0 ww0Var, byte b) {
        this.a = b;
        this.b = ww0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                ix0 ix0Var = ww0Var.e;
                nx0 nx0Var = ix0Var.U;
                if (nx0Var != null) {
                    ix0Var.h = false;
                    nx0Var.B(false, null);
                    return;
                }
                return;
            case 1:
                ix0 ix0Var2 = ww0Var.e;
                nx0 nx0Var2 = ix0Var2.U;
                if (nx0Var2 != null) {
                    nx0Var2.G(!ix0Var2.canGoBack(), !ix0Var2.canGoForward());
                    return;
                }
                return;
            default:
                l21.u(ww0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
        }
    }
}
