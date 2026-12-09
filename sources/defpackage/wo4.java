package defpackage;

import android.widget.ImageView;
public final class wo4 implements Runnable {
    public final byte a;
    public final gp4 b;

    public wo4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                ImageView imageView = gp4Var.n;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    gp4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 1:
                ImageView imageView2 = gp4Var.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    gp4Var.n.setImageDrawable(null);
                    return;
                }
                return;
            case 2:
                if (gp4Var.b() && gp4Var.c()) {
                    float f = gp4Var.S[0];
                    if (f >= gp4Var.A * 0.5f) {
                        z = true;
                    }
                    if (gp4Var.b.J(z, f, gp4Var.J) && !gp4Var.x) {
                        gp4Var.x = true;
                        gp4Var.q(true);
                        if (!gp4Var.z) {
                            gp4Var.z = true;
                            bm.g3(gp4Var.V, 1500L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                bm.f3(new wo4(gp4Var, (byte) 0));
                return;
            default:
                gp4Var.getClass();
                bm.f3(new wo4(gp4Var, (byte) 1));
                return;
        }
    }
}
