package defpackage;

import java.util.WeakHashMap;
public final class zb6 implements Runnable {
    public final byte a;
    public final bc6 b;

    public zb6(bc6 bc6Var, byte b) {
        this.a = b;
        this.b = bc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bc6 bc6Var = this.b;
        switch (b) {
            case 0:
                yt3 yt3Var = bc6Var.c;
                if (yt3Var != null) {
                    yt3Var.setListSelectionHidden(true);
                    yt3Var.requestLayout();
                    return;
                }
                return;
            default:
                yt3 yt3Var2 = bc6Var.c;
                if (yt3Var2 != null) {
                    WeakHashMap weakHashMap = zoc.a;
                    if (yt3Var2.isAttachedToWindow() && bc6Var.c.getCount() > bc6Var.c.getChildCount() && bc6Var.c.getChildCount() <= bc6Var.y) {
                        bc6Var.P.setInputMethodMode(2);
                        bc6Var.g();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
