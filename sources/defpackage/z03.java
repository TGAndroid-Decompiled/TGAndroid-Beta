package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z03 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final d13 c;

    public z03(d13 d13Var, ArrayList arrayList, boolean z) {
        this.c = d13Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        h13 h13Var = this.c.a;
        if (h13Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    f13 f13Var = h13Var.l;
                    if (f13Var != null) {
                        f13Var.U(h13Var.a0, h13Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    q57.e0(h13Var.r).d(2, h13Var.b0, h13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = h13Var.W;
                    Object obj = h13Var.b0;
                    String str = h13Var.Y;
                    f13 f13Var2 = h13Var.l;
                    if (f13Var2 == null) {
                        return;
                    }
                    dl.J(h13Var.w, f13Var2.a(), new mv((Object) f13Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    q57.e0(h13Var.r).d(0, h13Var.b0, h13Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    h13Var.l.O(h13Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    h13Var.l.r(h13Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    h13Var.l.I(h13Var.W);
                }
            } else {
                f13 f13Var3 = h13Var.l;
                if (f13Var3 != null) {
                    TLRPC.Document document2 = h13Var.W;
                    String str2 = h13Var.Y;
                    boolean z = true;
                    Object obj2 = h13Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    f13Var3.o(document2, str2, obj2, z, 0, 0);
                }
            }
            h13Var.d();
        }
    }
}
