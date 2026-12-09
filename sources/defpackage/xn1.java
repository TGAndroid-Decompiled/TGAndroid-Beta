package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class xn1 implements View.OnClickListener {
    public final byte a;
    public final kw1 b;
    public final ArrayList c;

    public xn1(kw1 kw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                kw1 kw1Var = this.b;
                if (kw1Var.getParentActivity() != null && kw1Var.getParentActivity() != null) {
                    new y04(kw1Var, kw1Var.getParentActivity(), kw1Var.Da, this.c).show();
                    kw1Var.M5(true);
                    return;
                }
                return;
            default:
                kw1 kw1Var2 = this.b;
                er1 er1Var = new er1(kw1Var2, kw1Var2, kw1Var2.getParentActivity(), kw1Var2.Da, this.c);
                boolean X7 = kw1Var2.X7();
                er1Var.g0 = X7;
                er1Var.h = X7;
                er1Var.n0 = false;
                kw1Var2.M5(false);
                kw1Var2.showDialog(er1Var);
                return;
        }
    }
}
