package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class x20 extends ve1 {
    public final byte b;
    public final zu7 c;

    public x20(zu7 zu7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = zu7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                q30 q30Var = (q30) zu7Var;
                q30Var.updateColors();
                cj2 cj2Var = q30Var.D1;
                if (cj2Var != null) {
                    cj2Var.a(fp.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) zu7Var;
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
                doc docVar = photoViewer.G2;
                if (docVar != null) {
                    if (!fp.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    docVar.s0(z2);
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
