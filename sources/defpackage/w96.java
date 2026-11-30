package defpackage;

import java.util.WeakHashMap;
public final class w96 implements Runnable {
    public final byte a;
    public final y96 b;

    public w96(y96 y96Var, byte b) {
        this.a = b;
        this.b = y96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y96 y96Var = this.b;
        switch (b) {
            case 0:
                is3 is3Var = y96Var.c;
                if (is3Var != null) {
                    is3Var.setListSelectionHidden(true);
                    is3Var.requestLayout();
                    return;
                }
                return;
            default:
                is3 is3Var2 = y96Var.c;
                if (is3Var2 != null) {
                    WeakHashMap weakHashMap = hlc.a;
                    if (is3Var2.isAttachedToWindow() && y96Var.c.getCount() > y96Var.c.getChildCount() && y96Var.c.getChildCount() <= y96Var.y) {
                        y96Var.P.setInputMethodMode(2);
                        y96Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
