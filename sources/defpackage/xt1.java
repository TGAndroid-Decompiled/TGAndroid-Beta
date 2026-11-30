package defpackage;

import android.graphics.RectF;
public final class xt1 implements Runnable {
    public final byte a;
    public final fc2 b;
    public final RectF c;

    public xt1(fc2 fc2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = fc2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        fc2 fc2Var = this.b;
        switch (b) {
            case 0:
                hl.e3(new xt1(fc2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (fc2Var.getScrimBlockBounds() == rectF) {
                    fc2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
