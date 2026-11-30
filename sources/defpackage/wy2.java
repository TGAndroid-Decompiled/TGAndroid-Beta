package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class wy2 implements View.OnClickListener {
    public final byte a;
    public final cz2 b;

    public wy2(cz2 cz2Var, byte b) {
        this.a = b;
        this.b = cz2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cz2 cz2Var = this.b;
        switch (b) {
            case 0:
                o15 o15Var = cz2Var.f2;
                if (o15Var != null) {
                    ArrayList arrayList = new ArrayList(cz2Var.e2.keySet());
                    h72 h72Var = (h72) o15Var.a;
                    ArrayList arrayList2 = h72Var.Q0;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = h72Var.M0;
                    if (i >= 0) {
                        h72Var.r.g(i);
                    }
                }
                cz2Var.dismiss();
                return;
            case 1:
                o15 o15Var2 = cz2Var.f2;
                if (o15Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(cz2Var.e2.keySet());
                    h72 h72Var2 = (h72) o15Var2.a;
                    ArrayList arrayList4 = h72Var2.Q0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = h72Var2.M0;
                    if (i2 >= 0) {
                        h72Var2.r.g(i2);
                    }
                }
                cz2Var.dismiss();
                return;
            case 2:
                HashMap hashMap = cz2Var.e2;
                hashMap.clear();
                cz2Var.c2.b();
                cz2Var.Y1.O(true);
                cz2Var.Z1.c(hashMap.size(), true);
                return;
            case 3:
                cz2Var.c1(view);
                return;
            default:
                int i3 = cz2.m2;
                cz2Var.c1(view);
                return;
        }
    }
}
