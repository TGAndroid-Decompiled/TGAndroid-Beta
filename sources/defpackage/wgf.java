package defpackage;

import java.util.List;
public abstract class wgf {
    public static void a(pyb pybVar, int i, ny2 ny2Var) {
        long j = pybVar.j(i);
        List p = pybVar.p(j);
        if (!p.isEmpty()) {
            if (i != pybVar.q() - 1) {
                long j2 = pybVar.j(i + 1) - pybVar.j(i);
                if (j2 > 0) {
                    ny2Var.accept(new r93(j, j2, p));
                    return;
                }
                return;
            }
            w5c.e();
        }
    }

    public static void b(defpackage.pyb r12, defpackage.zyb r13, defpackage.ny2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wgf.b(pyb, zyb, ny2):void");
    }
}
