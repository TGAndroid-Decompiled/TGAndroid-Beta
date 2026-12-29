package defpackage;

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;
public final class xa6 implements re, sg9 {
    public final byte a;
    public final kb6 b;

    public xa6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override
    public final boolean f(int i, View view) {
        kb6 kb6Var = this.b;
        kb6Var.m1.getOnItemClickListener().f(i, view);
        if (kb6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                kb6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                kb6Var.dismiss();
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                kb6Var.V0();
                return;
        }
    }
}
