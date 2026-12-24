package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yd3 implements fo9, we {
    public final ce3 a;

    public yd3(ce3 ce3Var) {
        this.a = ce3Var;
    }

    @Override
    public final int run() {
        ce3 ce3Var = this.a;
        ArrayList arrayList = ce3Var.n3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((xd3) arrayList.get(i)).a == 5) {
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
        ce3Var.k3.g1(i, cn.M(60.0f));
        return i;
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        int i3;
        int i4;
        ce3 ce3Var = this.a;
        fe3 fe3Var = ce3Var.z3;
        ArrayList arrayList = ce3Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            be3[] be3VarArr = ce3Var.r3;
            if (i5 >= be3VarArr.length) {
                i2 = ((e) fe3Var).currentAccount;
                plb.c(i2).l(0);
                i3 = ((e) fe3Var).currentAccount;
                plb.c(i3).l(1);
                i4 = ((e) fe3Var).currentAccount;
                plb.c(i4).l(2);
                ce3Var.i3 = true;
                ce3Var.K1();
                ce3Var.L1(true);
                return;
            }
            be3 be3Var = be3VarArr[i5];
            if (be3Var.c > 0) {
                arrayList.add(Integer.valueOf(be3Var.d));
            }
            i5++;
        }
    }
}
