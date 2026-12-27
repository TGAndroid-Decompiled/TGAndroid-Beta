package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wze implements Runnable {
    public final byte a;
    public final yze b;

    public wze(yze yzeVar, byte b) {
        this.a = b;
        this.b = yzeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yze yzeVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yzeVar.getResourceProvider(), yzeVar.getParentActivity());
                alertDialog$Builder.a.X = qo6.M0(2131742567, null);
                w50.v(null, 2131747396, alertDialog$Builder, null);
                return;
            default:
                yzeVar.l0();
                return;
        }
    }
}
