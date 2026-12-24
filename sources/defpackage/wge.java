package defpackage;
public abstract class wge {
    public static final Object a(gk3[] gk3VarArr, i0c i0cVar) {
        if (gk3VarArr.length == 0) {
            return y94.a;
        }
        sf0 sf0Var = new sf0(gk3VarArr);
        zd1 zd1Var = new zd1(1, jef.a(i0cVar));
        zd1Var.s();
        int length = gk3VarArr.length;
        qf0[] qf0VarArr = new qf0[length];
        for (int i = 0; i < length; i++) {
            gk3 gk3Var = gk3VarArr[i];
            gk3Var.start();
            qf0 qf0Var = new qf0(sf0Var, zd1Var);
            qf0Var.f = qff.c(gk3Var, true, qf0Var);
            qf0VarArr[i] = qf0Var;
        }
        rf0 rf0Var = new rf0(qf0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qf0 qf0Var2 = qf0VarArr[i2];
            qf0Var2.getClass();
            ez.a.putObjectVolatile(qf0Var2, qf0.n, rf0Var);
        }
        if (!(zd1Var.r() instanceof q28)) {
            rf0Var.b();
        } else {
            zd1Var.v(rf0Var);
        }
        return zd1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.y13 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wge.b(java.util.Collection, y13):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.h86[] r6, defpackage.y13 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wge.c(h86[], y13):java.lang.Object");
    }
}
