package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class xg3 extends la {
    public final boolean d;
    public final ui3 e;

    public xg3(ui3 ui3Var, boolean z) {
        this.e = ui3Var;
        this.d = z;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        ui3 ui3Var = this.e;
        if (z) {
            arrayList = ui3Var.E;
        } else {
            arrayList = ui3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        ah3 ah3Var = (ah3) ub9Var.a;
        ah3Var.b = i;
        boolean z = this.d;
        ui3 ui3Var = this.e;
        if (z) {
            ah3Var.setDialogId(((yg3) ui3Var.E.get(i)).c);
        } else {
            ah3Var.setDialogId(((yg3) ui3Var.y.get(i)).c);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ah3 ah3Var = new ah3(this.e, viewGroup.getContext());
        boolean z = this.d;
        ah3Var.O = z;
        if (z) {
            ah3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ub9(ah3Var);
    }
}
