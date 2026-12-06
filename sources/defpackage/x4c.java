package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class x4c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public x4c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        y67 y67Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                z4c z4cVar = toolbar.f0;
                if (z4cVar == null) {
                    y67Var = null;
                } else {
                    y67Var = z4cVar.b;
                }
                if (y67Var != null) {
                    y67Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
