package defpackage;

import java.util.WeakHashMap;
public final class wk6 implements Runnable {
    public final byte a;
    public final yk6 b;

    public wk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                ry3 ry3Var = yk6Var.c;
                if (ry3Var != null) {
                    ry3Var.setListSelectionHidden(true);
                    ry3Var.requestLayout();
                    return;
                }
                return;
            default:
                ry3 ry3Var2 = yk6Var.c;
                if (ry3Var2 != null) {
                    WeakHashMap weakHashMap = m4d.a;
                    if (ry3Var2.isAttachedToWindow() && yk6Var.c.getCount() > yk6Var.c.getChildCount() && yk6Var.c.getChildCount() <= yk6Var.y) {
                        yk6Var.S.setInputMethodMode(2);
                        yk6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
