package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class xq8 extends lc9 {
    public final Context c;
    public final yq8 d;

    public xq8(yq8 yq8Var, Context context) {
        this.d = yq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return !((ar8) this.d.n.d.get(pd9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        lr8 lr8Var = (lr8) pd9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        ar8 ar8Var = (ar8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        lr8Var.a(ar8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        lr8Var.c(z2, false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        wq8 wq8Var = new wq8(this, this.c);
        wq8Var.setCirclePaintProvider(new md8(this, wq8Var, (byte) 8));
        return new pd9(wq8Var);
    }
}
