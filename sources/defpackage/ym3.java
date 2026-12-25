package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ym3 extends oa {
    public final boolean d;
    public final to3 e;

    public ym3(to3 to3Var, boolean z) {
        this.e = to3Var;
        this.d = z;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        to3 to3Var = this.e;
        if (z) {
            arrayList = to3Var.H;
        } else {
            arrayList = to3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        bn3 bn3Var = (bn3) vo9Var.a;
        bn3Var.b = i;
        boolean z = this.d;
        to3 to3Var = this.e;
        if (z) {
            bn3Var.setDialogId(((zm3) to3Var.H.get(i)).c);
        } else {
            bn3Var.setDialogId(((zm3) to3Var.y.get(i)).c);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        bn3 bn3Var = new bn3(this.e, viewGroup.getContext());
        boolean z = this.d;
        bn3Var.R = z;
        if (z) {
            bn3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new vo9(bn3Var);
    }
}
