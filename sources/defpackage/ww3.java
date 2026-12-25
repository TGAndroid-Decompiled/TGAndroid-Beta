package defpackage;

import android.net.Uri;
public final class ww3 implements cxc {
    public final byte a;
    public final ax3 b;

    public ww3(ax3 ax3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                zw3 zw3Var = ax3Var.n;
                if (zw3Var != null) {
                    zw3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (ax3Var.c && ax3Var.r != null) {
                    ax3Var.n.b(2131624072, 3500, uo6.N0("VideoSavedHint"));
                    ax3Var.c = false;
                    ax3Var.d();
                    ax3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                ax3Var.c = false;
                ax3Var.d();
                zw3 zw3Var2 = ax3Var.n;
                if (zw3Var2 != null) {
                    zw3Var2.a();
                    ax3Var.n = null;
                }
                zw3 zw3Var3 = new zw3(ax3Var.getContext());
                ax3Var.n = zw3Var3;
                zw3Var3.b(2131624072, 2500, uo6.N0("PhotoSavedHint"));
                ax3Var.b.addView(ax3Var.n);
                ax3Var.w = uri2;
                return;
        }
    }
}
