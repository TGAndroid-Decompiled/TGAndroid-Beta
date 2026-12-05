package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zi3 implements View.OnLongClickListener {
    public final byte a;
    public final rl3 b;

    public zi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final boolean onLongClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rl3Var.K2;
                if (rl3Var.getParentActivity() == null) {
                    return false;
                }
                boolean z3 = !arrayList.isEmpty();
                boolean z4 = true;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long longValue = ((Long) arrayList.get(i3)).longValue();
                    if (z3 && longValue != rl3Var.getUserConfig().e()) {
                        z3 = false;
                    }
                    if (uh3.B(longValue)) {
                        z4 = false;
                    }
                    TLRPC.Chat M0 = rl3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (M0 != null && !ne2.B(M0)) {
                        z4 = false;
                    }
                }
                if (rl3Var.z3() && rl3Var.G2()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList2 = rl3Var.F2;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            if (((ws6) obj).b()) {
                                z = false;
                            }
                        }
                    }
                }
                ArrayList arrayList3 = rl3Var.F2;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ny5 K = ny5.K(rl3Var, view);
                if (z2) {
                    i = 2131745307;
                } else {
                    i = 2131745308;
                }
                K.l(2131232367, ag6.M0(i, null), new pi3(rl3Var, (byte) 22), z);
                K.b(2131231515, ag6.M0(2131745255, null), new pi3(rl3Var, (byte) 23), false);
                if (z3) {
                    i2 = 2131745186;
                } else {
                    i2 = 2131745531;
                }
                K.l(2131232085, ag6.M0(i2, null), new mic((byte) 15, rl3Var, z3), z4);
                K.c0();
                return true;
            case 1:
                rl3 rl3Var2 = this.b;
                rl3Var2.K4(rl3Var2.K2, 104, true, true, null);
                return true;
            case 2:
                rl3Var.E4(view);
                return true;
            default:
                rl3Var.getContactsController().B();
                rl3Var.f5();
                return true;
        }
    }
}
