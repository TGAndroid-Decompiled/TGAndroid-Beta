package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class vy4 implements ngc {
    public final byte a;
    public final qz4 b;

    public vy4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                qz4Var.u2.setTitleMinSideInset(hl.M(6.0f) + ((Integer) obj).intValue());
                return;
            default:
                List list = (List) obj;
                if (qz4Var.getContext() != null && !qz4Var.J) {
                    ArrayList c = on0.c(1, list);
                    qz4Var.U1 = c;
                    List d = on0.d(c);
                    qz4Var.U1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        qz4Var.c1();
                        jdc jdcVar = qz4Var.T1;
                        if (jdcVar != null) {
                            jdcVar.O(true);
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
