package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
public final class z8 extends ow4 {
    public final byte s = 0;
    public final View w;

    public z8(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.w = actionMenuItemView;
    }

    @Override
    public final u1b b() {
        b9 b9Var;
        byte b = this.s;
        View view = this.w;
        switch (b) {
            case 0:
                a9 a9Var = ((ActionMenuItemView) view).y;
                if (a9Var == null || (b9Var = ((c9) a9Var).a.N) == null) {
                    return null;
                }
                return b9Var.a();
            default:
                b9 b9Var2 = ((d9) view).d.M;
                if (b9Var2 == null) {
                    return null;
                }
                return b9Var2.a();
        }
    }

    @Override
    public final boolean c() {
        u1b b;
        byte b2 = this.s;
        View view = this.w;
        switch (b2) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                ce7 ce7Var = actionMenuItemView.w;
                if (ce7Var != null && ce7Var.a(actionMenuItemView.n) && (b = b()) != null && b.a()) {
                    return true;
                }
                return false;
            default:
                ((d9) view).d.l();
                return true;
        }
    }

    @Override
    public final boolean d() {
        switch (this.s) {
            case 1:
                e9 e9Var = ((d9) this.w).d;
                if (e9Var.O != null) {
                    return false;
                }
                e9Var.d();
                return true;
            default:
                return super.d();
        }
    }

    public z8(d9 d9Var, d9 d9Var2) {
        super(d9Var2);
        this.w = d9Var;
    }
}
