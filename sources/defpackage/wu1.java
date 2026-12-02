package defpackage;

import android.graphics.RectF;
public final class wu1 implements Runnable {
    public final byte a;
    public final ld2 b;
    public final RectF c;

    public wu1(ld2 ld2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = ld2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        ld2 ld2Var = this.b;
        switch (b) {
            case 0:
                ol.e3(new wu1(ld2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (ld2Var.getScrimBlockBounds() == rectF) {
                    ld2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
