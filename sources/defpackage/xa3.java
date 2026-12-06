package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class xa3 implements nd9, td {
    public final bb3 a;

    public xa3(bb3 bb3Var) {
        this.a = bb3Var;
    }

    @Override
    public final void r(wd wdVar, int i) {
        int i2;
        int i3;
        int i4;
        bb3 bb3Var = this.a;
        eb3 eb3Var = bb3Var.x3;
        ArrayList arrayList = bb3Var.o3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            ab3[] ab3VarArr = bb3Var.p3;
            if (i5 >= ab3VarArr.length) {
                i2 = ((e) eb3Var).currentAccount;
                p9b.c(i2).l(0);
                i3 = ((e) eb3Var).currentAccount;
                p9b.c(i3).l(1);
                i4 = ((e) eb3Var).currentAccount;
                p9b.c(i4).l(2);
                bb3Var.g3 = true;
                bb3Var.J1();
                bb3Var.K1(true);
                return;
            }
            ab3 ab3Var = ab3VarArr[i5];
            if (ab3Var.c > 0) {
                arrayList.add(Integer.valueOf(ab3Var.d));
            }
            i5++;
        }
    }

    @Override
    public final int run() {
        bb3 bb3Var = this.a;
        ArrayList arrayList = bb3Var.l3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((wa3) arrayList.get(i)).a == 5) {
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
        bb3Var.i3.g1(i, ul.M(60.0f));
        return i;
    }
}
