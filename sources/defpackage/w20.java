package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class w20 extends ye1 {
    public final byte b;
    public final nv7 c;

    public w20(nv7 nv7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = nv7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                p30 p30Var = (p30) nv7Var;
                p30Var.updateColors();
                oj2 oj2Var = p30Var.D1;
                if (oj2Var != null) {
                    oj2Var.a(gp.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) nv7Var;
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
                tpc tpcVar = photoViewer.G2;
                if (tpcVar != null) {
                    if (!gp.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    tpcVar.s0(z2);
                }
                oj2 oj2Var2 = photoViewer.x0;
                if (oj2Var2 != null) {
                    oj2Var2.a(gp.w());
                    return;
                }
                return;
        }
    }
}
