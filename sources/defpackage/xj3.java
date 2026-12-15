package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xj3 implements View.OnLongClickListener {
    public final byte a;
    public final om3 b;

    public xj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = om3Var.K2;
                if (om3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != om3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (si3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = om3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !bf2.B(M0)) {
                        z4 = false;
                    }
                }
                if (om3Var.z3() && om3Var.G2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = om3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((tu6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = om3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s06 K = s06.K(om3Var, view);
                if (z2) {
                    i = 2131745269;
                } else {
                    i = 2131745270;
                }
                K.l(2131232369, hi6.M0(i, null), new nj3(om3Var, (byte) 22), z);
                K.b(2131231515, hi6.M0(2131745217, null), new nj3(om3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745148;
                } else {
                    i2 = 2131745499;
                }
                K.l(2131232087, hi6.M0(i2, null), new clc((byte) 15, om3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                om3 om3Var2 = this.b;
                om3Var2.L4(om3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                om3Var.F4(view);
                return true;
            default:
                om3Var.getContactsController().B();
                om3Var.g5();
                return true;
        }
    }
}
