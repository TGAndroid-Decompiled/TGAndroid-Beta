package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class wc1 implements Runnable {
    public final byte a;
    public final zc1 b;

    public wc1(zc1 zc1Var, byte b) {
        this.a = b;
        this.b = zc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zc1 zc1Var = this.b;
        switch (b) {
            case 0:
                if (zc1Var.o1) {
                    zc1Var.o1 = false;
                    zc1Var.invalidate();
                    return;
                }
                return;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                zc1Var.setVisibility(8);
                return;
        }
    }
}
