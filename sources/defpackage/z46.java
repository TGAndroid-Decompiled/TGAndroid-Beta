package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class z46 implements ed, b99 {
    public final byte a;
    public final o56 b;

    public z46(o56 o56Var, byte b) {
        this.a = b;
        this.b = o56Var;
    }

    @Override
    public final boolean e(int i, View view) {
        o56 o56Var = this.b;
        o56Var.n1.getOnItemClickListener().e(i, view);
        if (o56Var.c2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                o56Var.F2.presentFragment(new PremiumPreviewFragment(0, null));
                o56Var.dismiss();
                hdVar.dismiss();
                return;
            default:
                hdVar.dismiss();
                o56Var.a1();
                return;
        }
    }
}
