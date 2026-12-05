package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class wb4 implements nc4, qr5 {
    public final ic4 a;

    public wb4(ic4 ic4Var) {
        this.a = ic4Var;
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (z && !z2) {
            ic4 ic4Var = this.a;
            if (ic4Var.d0 >= 1.0f) {
                ic4Var.post(new vb4(ic4Var, (byte) 1));
            }
        }
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
