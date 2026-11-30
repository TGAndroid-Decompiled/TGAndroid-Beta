package defpackage;

import android.graphics.RectF;
public final class xt1 implements Runnable {
    public final byte a;
    public final ec2 b;
    public final RectF c;

    public xt1(ec2 ec2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = ec2Var;
        this.c = rectF;
    }

    @Override
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                gl.e3(new xt1(ec2Var, rectF, (byte) 1), 400L);
                return;
            default:
                if (ec2Var.getScrimBlockBounds() == rectF) {
                    ec2Var.setScrimBlockBounds(null);
                    return;
                }
                return;
        }
    }
}
