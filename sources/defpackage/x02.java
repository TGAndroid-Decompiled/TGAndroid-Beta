package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class x02 implements View.OnKeyListener {
    public final byte a;
    public final t65 b;

    public x02(t65 t65Var, byte b) {
        this.a = b;
        this.b = t65Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !t65Var.d()) {
                    t65Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !t65Var.d()) {
                    t65Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !t65Var.d()) {
                    t65Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    t65Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    t65Var.c(null);
                }
                return true;
        }
    }
}
