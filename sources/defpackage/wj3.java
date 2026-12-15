package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wj3 implements View.OnLongClickListener {
    public final byte a;
    public final nm3 b;

    public wj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = nm3Var.K2;
                if (nm3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != nm3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (ri3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = nm3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !bf2.B(M0)) {
                        z4 = false;
                    }
                }
                if (nm3Var.z3() && nm3Var.G2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = nm3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((qu6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = nm3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                q06 K = q06.K(nm3Var, view);
                if (z2) {
                    i = 2131745269;
                } else {
                    i = 2131745270;
                }
                K.l(2131232369, fi6.M0(i, null), new mj3(nm3Var, (byte) 22), z);
                K.b(2131231515, fi6.M0(2131745217, null), new mj3(nm3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745148;
                } else {
                    i2 = 2131745499;
                }
                K.l(2131232087, fi6.M0(i2, null), new vkc((byte) 15, nm3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                nm3 nm3Var2 = this.b;
                nm3Var2.L4(nm3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                nm3Var.F4(view);
                return true;
            default:
                nm3Var.getContactsController().B();
                nm3Var.g5();
                return true;
        }
    }
}
