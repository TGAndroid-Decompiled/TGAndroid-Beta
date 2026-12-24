package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xy2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final bz2 c;

    public xy2(bz2 bz2Var, ArrayList arrayList, boolean z) {
        this.c = bz2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        fz2 fz2Var = this.c.a;
        if (fz2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    dz2 dz2Var = fz2Var.l;
                    if (dz2Var != null) {
                        dz2Var.Q(fz2Var.a0, fz2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    uz6.e0(fz2Var.r).d(2, fz2Var.b0, fz2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = fz2Var.W;
                    Object obj = fz2Var.b0;
                    String str = fz2Var.Y;
                    dz2 dz2Var2 = fz2Var.l;
                    if (dz2Var2 == null) {
                        return;
                    }
                    dk.J(fz2Var.w, dz2Var2.a(), new mu((Object) dz2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    uz6.e0(fz2Var.r).d(0, fz2Var.b0, fz2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    fz2Var.l.K(fz2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    fz2Var.l.n(fz2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    fz2Var.l.D(fz2Var.W);
                }
            } else {
                dz2 dz2Var3 = fz2Var.l;
                if (dz2Var3 != null) {
                    TLRPC.Document document2 = fz2Var.W;
                    String str2 = fz2Var.Y;
                    boolean z = true;
                    Object obj2 = fz2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    dz2Var3.l(document2, str2, obj2, z, 0, 0);
                }
            }
            fz2Var.d();
        }
    }
}
