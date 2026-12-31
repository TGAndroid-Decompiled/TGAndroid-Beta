package defpackage;

import android.graphics.RectF;
public final class yt1 implements Runnable {
    public final byte a;
    public final hc2 b;
    public final RectF c;

    public yt1(hc2 hc2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = hc2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                pm.i3(new yt1(hc2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (hc2Var.getScrimBlockBounds() == rectF) {
                    hc2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
