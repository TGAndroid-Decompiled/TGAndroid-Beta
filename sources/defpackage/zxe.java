package defpackage;

import java.util.List;
public abstract class zxe {
    public static void a(hjb hjbVar, int i, ru2 ru2Var) {
        long u = hjbVar.u(i);
        List w = hjbVar.w(u);
        if (!w.isEmpty()) {
            if (i != hjbVar.y() - 1) {
                long u2 = hjbVar.u(i + 1) - hjbVar.u(i);
                if (u2 > 0) {
                    ru2Var.accept(new v53(u, u2, w));
                    return;
                }
                return;
            }
            nmb.c();
        }
    }

    public static void b(defpackage.hjb r12, defpackage.qjb r13, defpackage.ru2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxe.b(hjb, qjb, ru2):void");
    }
}
