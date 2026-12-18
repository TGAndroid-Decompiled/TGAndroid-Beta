package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class wfc implements Runnable {
    public final byte a;
    public final Toolbar b;

    public wfc(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        he7 he7Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                yfc yfcVar = toolbar.i0;
                if (yfcVar == null) {
                    he7Var = null;
                } else {
                    he7Var = yfcVar.b;
                }
                if (he7Var != null) {
                    he7Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
