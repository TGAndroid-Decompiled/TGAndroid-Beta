package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class z03 implements View.OnClickListener {
    public final byte a;
    public final f13 b;

    public z03(f13 f13Var, byte b) {
        this.a = b;
        this.b = f13Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        f13 f13Var = this.b;
        switch (b) {
            case 0:
                d65 d65Var = f13Var.b2;
                if (d65Var != null) {
                    ArrayList arrayList = new ArrayList(f13Var.a2.keySet());
                    q82 q82Var = (q82) d65Var.a;
                    ArrayList arrayList2 = q82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = q82Var.X0;
                    if (i >= 0) {
                        q82Var.K.g(i);
                    }
                }
                f13Var.dismiss();
                return;
            case 1:
                d65 d65Var2 = f13Var.b2;
                if (d65Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(f13Var.a2.keySet());
                    q82 q82Var2 = (q82) d65Var2.a;
                    ArrayList arrayList4 = q82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = q82Var2.X0;
                    if (i2 >= 0) {
                        q82Var2.K.g(i2);
                    }
                }
                f13Var.dismiss();
                return;
            case 2:
                HashMap hashMap = f13Var.a2;
                hashMap.clear();
                f13Var.Y1.b();
                f13Var.U1.O(true);
                f13Var.V1.c(hashMap.size(), true);
                return;
            case 3:
                f13Var.X0(view);
                return;
            default:
                int i3 = f13.i2;
                f13Var.X0(view);
                return;
        }
    }
}
