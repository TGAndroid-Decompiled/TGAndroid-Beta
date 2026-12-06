package defpackage;

import android.view.ActionProvider;
public final class z67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public xu4 b;

    public z67(c77 c77Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        xu4 xu4Var = this.b;
        if (xu4Var != null) {
            u67 u67Var = ((y67) xu4Var.b).n;
            u67Var.h = true;
            u67Var.p(true);
        }
    }
}
