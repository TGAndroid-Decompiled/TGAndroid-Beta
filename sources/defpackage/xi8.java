package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class xi8 implements loc {
    public final byte a;
    public final su6 b;

    public xi8(su6 su6Var, byte b) {
        this.a = b;
        this.b = su6Var;
    }

    @Override
    public final void a(pj4 pj4Var) {
        byte b = this.a;
        su6 su6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                pj4Var.c(new pv2(su6Var));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                pj4Var.c(new pv2(su6Var));
                return;
        }
    }
}
