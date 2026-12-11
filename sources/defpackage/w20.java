package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class w20 extends ue1 {
    public final byte b;
    public final nu7 c;

    public w20(nu7 nu7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = nu7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                p30 p30Var = (p30) nu7Var;
                p30Var.updateColors();
                cj2 cj2Var = p30Var.D1;
                if (cj2Var != null) {
                    cj2Var.a(fp.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) nu7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    c8 c8Var2 = photoViewer.G0;
                    if (z) {
                        i = 259241196;
                    } else {
                        i = 268435455;
                    }
                    c8Var2.setSelectorColor(i);
                }
                tnc tncVar = photoViewer.G2;
                if (tncVar != null) {
                    if (!fp.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tncVar.s0(z2);
                }
                cj2 cj2Var2 = photoViewer.x0;
                if (cj2Var2 != null) {
                    cj2Var2.a(fp.w());
                    return;
                }
                return;
        }
    }
}
