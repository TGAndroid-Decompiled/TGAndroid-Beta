package defpackage;

import android.graphics.RectF;
public final class wu1 implements Runnable {
    public final byte a;
    public final pd2 b;
    public final RectF c;

    public wu1(pd2 pd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = pd2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                nm.i3(new wu1(pd2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (pd2Var.getScrimBlockBounds() == rectF) {
                    pd2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
