package defpackage;

import android.net.Uri;
public final class yw3 implements kyc {
    public final byte a;
    public final cx3 b;

    public yw3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                bx3 bx3Var = cx3Var.n;
                if (bx3Var != null) {
                    bx3Var.setProgress(f.floatValue());
                    return;
                }
                return;
            case 1:
                Uri uri = (Uri) obj;
                if (cx3Var.c && cx3Var.r != null) {
                    cx3Var.n.b(2131624072, 3500, xo6.N0("VideoSavedHint"));
                    cx3Var.c = false;
                    cx3Var.d();
                    cx3Var.w = uri;
                    return;
                }
                return;
            default:
                Uri uri2 = (Uri) obj;
                cx3Var.c = false;
                cx3Var.d();
                bx3 bx3Var2 = cx3Var.n;
                if (bx3Var2 != null) {
                    bx3Var2.a();
                    cx3Var.n = null;
                }
                bx3 bx3Var3 = new bx3(cx3Var.getContext());
                cx3Var.n = bx3Var3;
                bx3Var3.b(2131624072, 2500, xo6.N0("PhotoSavedHint"));
                cx3Var.b.addView(cx3Var.n);
                cx3Var.w = uri2;
                return;
        }
    }
}
