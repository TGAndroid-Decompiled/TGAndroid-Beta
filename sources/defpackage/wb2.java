package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class wb2 implements ku5 {
    public boolean a;
    public final f51 b;
    public final h51 c;

    public wb2(h51 h51Var, f51 f51Var) {
        this.c = h51Var;
        this.b = f51Var;
    }

    @Override
    public final void G(int i, Drawable drawable) {
        cd9 cd9Var;
        nl0 nl0Var;
        if (!this.a) {
            if ((i == 0 || i == 3) && drawable != null) {
                this.a = true;
                boolean z = drawable instanceof cd9;
                f51 f51Var = this.b;
                if (z && (nl0Var = (cd9Var = (cd9) drawable).A0) != null && nl0Var.h()) {
                    cd9Var.z0 = new dz1(this, f51Var, (byte) 26);
                    return;
                }
                this.c.d();
                f51Var.run();
            }
        }
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
