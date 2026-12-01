package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class z93 implements eb9, ed {
    public final da3 a;

    public z93(da3 da3Var) {
        this.a = da3Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2;
        int i3;
        int i4;
        da3 da3Var = this.a;
        ga3 ga3Var = da3Var.w3;
        ArrayList arrayList = da3Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            ca3[] ca3VarArr = da3Var.o3;
            if (i5 >= ca3VarArr.length) {
                i2 = ((e) ga3Var).currentAccount;
                z6b.c(i2).l(0);
                i3 = ((e) ga3Var).currentAccount;
                z6b.c(i3).l(1);
                i4 = ((e) ga3Var).currentAccount;
                z6b.c(i4).l(2);
                da3Var.f3 = true;
                da3Var.I1();
                da3Var.J1(true);
                return;
            }
            ca3 ca3Var = ca3VarArr[i5];
            if (ca3Var.c > 0) {
                arrayList.add(Integer.valueOf(ca3Var.d));
            }
            i5++;
        }
    }

    @Override
    public final int run() {
        da3 da3Var = this.a;
        ArrayList arrayList = da3Var.k3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((y93) arrayList.get(i)).a == 5) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            return -1;
        }
        da3Var.h3.g1(i, gl.M(60.0f));
        return i;
    }
}
