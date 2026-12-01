package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class z10 extends yd1 {
    public final byte b;
    public final jr7 c;

    public z10(jr7 jr7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = jr7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                s20 s20Var = (s20) jr7Var;
                s20Var.updateColors();
                gi2 gi2Var = s20Var.D1;
                if (gi2Var != null) {
                    gi2Var.a(fo.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) jr7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    a8 a8Var2 = photoViewer.G0;
                    if (z) {
                        i = 259241196;
                    } else {
                        i = 268435455;
                    }
                    a8Var2.setSelectorColor(i);
                }
                okc okcVar = photoViewer.G2;
                if (okcVar != null) {
                    if (!fo.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    okcVar.s0(z2);
                }
                gi2 gi2Var2 = photoViewer.x0;
                if (gi2Var2 != null) {
                    gi2Var2.a(fo.w());
                    return;
                }
                return;
        }
    }
}
