package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class z66 implements ed, gb9 {
    public final byte a;
    public final o76 b;

    public z66(o76 o76Var, byte b) {
        this.a = b;
        this.b = o76Var;
    }

    @Override
    public final boolean c(int i, View view) {
        o76 o76Var = this.b;
        o76Var.j1.getOnItemClickListener().c(i, view);
        if (o76Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                o76Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                o76Var.dismiss();
                hdVar.dismiss();
                return;
            default:
                hdVar.dismiss();
                o76Var.U0();
                return;
        }
    }
}
