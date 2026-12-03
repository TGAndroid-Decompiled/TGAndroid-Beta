package defpackage;

import android.graphics.RectF;
public final class xu1 implements Runnable {
    public final byte a;
    public final md2 b;
    public final RectF c;

    public xu1(md2 md2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = md2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        md2 md2Var = this.b;
        switch (b) {
            case 0:
                pl.f3(new xu1(md2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (md2Var.getScrimBlockBounds() == rectF) {
                    md2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
