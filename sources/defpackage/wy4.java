package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class wy4 implements rfc {
    public final byte a;
    public final rz4 b;

    public wy4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.u2.setTitleMinSideInset(hm.L(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (rz4Var.getContext() != null && !rz4Var.J) {
                    ArrayList c = oo0.c(1, list);
                    rz4Var.U1 = c;
                    List d = oo0.d(c);
                    rz4Var.U1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        rz4Var.c1();
                        ncc nccVar = rz4Var.T1;
                        if (nccVar != null) {
                            nccVar.O(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
