package defpackage;

import android.net.Uri;
public final class ys3 implements qmc {
    public final byte a;
    public final ct3 b;

    public ys3(ct3 ct3Var, byte b) {
        this.a = b;
        this.b = ct3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ct3 ct3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                bt3 bt3Var = ct3Var.n;
                if (bt3Var != null) {
                    bt3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (ct3Var.c && ct3Var.r != null) {
                    ct3Var.n.b(2131624057, 3500, fi6.N0("VideoSavedHint"));
                    ct3Var.c = false;
                    ct3Var.d();
                    ct3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                ct3Var.c = false;
                ct3Var.d();
                bt3 bt3Var2 = ct3Var.n;
                if (bt3Var2 != null) {
                    bt3Var2.a();
                    ct3Var.n = null;
                }
                bt3 bt3Var3 = new bt3(ct3Var.getContext());
                ct3Var.n = bt3Var3;
                bt3Var3.b(2131624057, 2500, fi6.N0("PhotoSavedHint"));
                ct3Var.b.addView(ct3Var.n);
                ct3Var.w = uri2;
                return;
        }
    }
}
