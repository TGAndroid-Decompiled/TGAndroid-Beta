package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class w82 extends hb {
    public final st x;

    public w82(st stVar, st stVar2) {
        super(stVar2);
        this.x = stVar;
    }

    @Override
    public final boolean b() {
        boolean z;
        boolean z2;
        a92 a92Var = (a92) this.x.c;
        zm5 parentLayout = a92Var.getParentLayout();
        z = ((e) a92Var).inPreviewMode;
        if (!z && !hl.P1()) {
            z2 = ((e) a92Var).inBubbleMode;
            if (!z2 && !hl.E && parentLayout != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(float f, float f2, boolean z) {
        a92 a92Var = (a92) this.x.c;
        if (a92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) a92Var.getParentLayout()).n;
        }
    }

    @Override
    public final void g(int i, boolean z) {
        float f;
        a92 a92Var = (a92) this.x.c;
        a92Var.w.setVisibility(0);
        ViewPropertyAnimator animate = a92Var.w.animate();
        if (!z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).withEndAction(new vec((byte) 10, this, z)).start();
    }
}
