package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class zm1 implements View.OnClickListener {
    public final byte a;
    public final ov1 b;
    public final ArrayList c;

    public zm1(ov1 ov1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ov1 ov1Var = this.b;
                if (ov1Var.getParentActivity() != null && ov1Var.getParentActivity() != null) {
                    new uz3(ov1Var, ov1Var.getParentActivity(), ov1Var.Da, this.c).show();
                    ov1Var.L5(true);
                    return;
                }
                return;
            default:
                ov1 ov1Var2 = this.b;
                gq1 gq1Var = new gq1(ov1Var2, ov1Var2, ov1Var2.getParentActivity(), ov1Var2.Da, this.c);
                boolean W7 = ov1Var2.W7();
                gq1Var.g0 = W7;
                gq1Var.h = W7;
                gq1Var.n0 = false;
                ov1Var2.L5(false);
                ov1Var2.showDialog(gq1Var);
                return;
        }
    }
}
