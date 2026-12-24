package defpackage;

import java.util.List;
public abstract class w6f {
    public static void a(vqb vqbVar, int i, cw2 cw2Var) {
        long e = vqbVar.e(i);
        List f = vqbVar.f(e);
        if (!f.isEmpty()) {
            if (i != vqbVar.g() - 1) {
                long e2 = vqbVar.e(i + 1) - vqbVar.e(i);
                if (e2 > 0) {
                    cw2Var.accept(new f73(e, e2, f));
                    return;
                }
                return;
            }
            cub.a();
        }
    }

    public static void b(defpackage.vqb r12, defpackage.erb r13, defpackage.cw2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w6f.b(vqb, erb, cw2):void");
    }
}
