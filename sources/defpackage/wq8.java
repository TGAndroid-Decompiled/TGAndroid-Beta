package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
public final class wq8 extends kc9 {
    public final Context c;
    public final xq8 d;

    public wq8(xq8 xq8Var, Context context) {
        this.d = xq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return !((zq8) this.d.n.d.get(od9Var.b())).a.current;
    }

    @Override
    public final int b() {
        return this.d.n.d.size();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        kr8 kr8Var = (kr8) od9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        zq8 zq8Var = (zq8) premiumPreviewFragment.d.get(i);
        boolean z2 = true;
        if (i != b() - 1) {
            z = true;
        } else {
            z = false;
        }
        kr8Var.a(zq8Var, z);
        if (premiumPreviewFragment.e != i) {
            z2 = false;
        }
        kr8Var.c(z2, false);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        vq8 vq8Var = new vq8(this, this.c);
        vq8Var.setCirclePaintProvider(new ld8(this, vq8Var, (byte) 8));
        return new od9(vq8Var);
    }
}
