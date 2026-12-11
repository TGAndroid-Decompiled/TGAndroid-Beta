package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class wh8 implements rmc {
    public final byte a;
    public final xt6 b;

    public wh8(xt6 xt6Var, byte b) {
        this.a = b;
        this.b = xt6Var;
    }

    @Override
    public final void a(cj4 cj4Var) {
        byte b = this.a;
        xt6 xt6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                cj4Var.c(new dd3(xt6Var, (byte) 5));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                cj4Var.c(new dd3(xt6Var, (byte) 5));
                return;
        }
    }
}
