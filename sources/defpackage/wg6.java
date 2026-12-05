package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class wg6 extends hh6 {
    public boolean e0;
    public final gh6 f0;

    public wg6(gh6 gh6Var, Context context, int i, long j, hvb hvbVar, boolean z, boolean z2) {
        super(context, i, j, false, hvbVar, false, z, z2);
        this.f0 = gh6Var;
        this.e0 = true;
    }

    @Override
    public final void J() {
        this.f0.B0(null);
    }

    @Override
    public final void N(ArrayList arrayList) {
        int i;
        gh6 gh6Var = this.f0;
        e97 e97Var = gh6Var.J0;
        if (e97Var != null && e97Var.D3()) {
            int i2 = 0;
            if (arrayList != null) {
                i = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    bh6 bh6Var = (bh6) arrayList.get(i3);
                    if (bh6Var != null && !bjc.D(bh6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                gh6Var.q0 = ((bh6) arrayList.get(0)).a;
            }
            this.e0 = false;
            usa usaVar = gh6Var.W;
            if (i != 1) {
                i2 = 8;
            }
            usaVar.setVisibility(i2);
        }
        super.N(arrayList);
    }
}
