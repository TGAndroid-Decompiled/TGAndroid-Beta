package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class wx3 implements qr5 {
    public final xx3 a;
    public final boolean b;
    public final e97 c;
    public final yx3 d;

    public wx3(yx3 yx3Var, xx3 xx3Var, boolean z, e97 e97Var) {
        this.d = yx3Var;
        this.a = xx3Var;
        this.b = z;
        this.c = e97Var;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        e97 e97Var;
        if (this.b && (e97Var = this.c) != null && e97Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
