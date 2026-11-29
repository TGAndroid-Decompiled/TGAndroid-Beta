package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class ww3 implements jp5 {
    public final xw3 a;
    public final boolean b;
    public final s67 c;
    public final yw3 d;

    public ww3(yw3 yw3Var, xw3 xw3Var, boolean z, s67 s67Var) {
        this.d = yw3Var;
        this.a = xw3Var;
        this.b = z;
        this.c = s67Var;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        s67 s67Var;
        if (this.b && (s67Var = this.c) != null && s67Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
