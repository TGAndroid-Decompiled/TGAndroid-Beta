package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class wd3 implements fn9, we {
    public final ae3 a;

    public wd3(ae3 ae3Var) {
        this.a = ae3Var;
    }

    @Override
    public final int run() {
        ae3 ae3Var = this.a;
        ArrayList arrayList = ae3Var.n3;
        int i = 0;
        while (true) {
            if (i < arrayList.size()) {
                if (((vd3) arrayList.get(i)).a == 5) {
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
        ae3Var.k3.g1(i, cn.M(60.0f));
        return i;
    }

    @Override
    public final void y(ef efVar, int i) {
        int i2;
        int i3;
        int i4;
        ae3 ae3Var = this.a;
        de3 de3Var = ae3Var.z3;
        ArrayList arrayList = ae3Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            zd3[] zd3VarArr = ae3Var.r3;
            if (i5 >= zd3VarArr.length) {
                i2 = ((e) de3Var).currentAccount;
                qkb.c(i2).l(0);
                i3 = ((e) de3Var).currentAccount;
                qkb.c(i3).l(1);
                i4 = ((e) de3Var).currentAccount;
                qkb.c(i4).l(2);
                ae3Var.i3 = true;
                ae3Var.L1();
                ae3Var.M1(true);
                return;
            }
            zd3 zd3Var = zd3VarArr[i5];
            if (zd3Var.c > 0) {
                arrayList.add(Integer.valueOf(zd3Var.d));
            }
            i5++;
        }
    }
}
