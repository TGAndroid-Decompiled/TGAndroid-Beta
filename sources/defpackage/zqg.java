package defpackage;
public abstract class zqg {
    public static final Object a(ch3[] ch3VarArr, dob dobVar) {
        if (ch3VarArr.length == 0) {
            return c64.a;
        }
        xe0 xe0Var = new xe0(ch3VarArr);
        lc1 lc1Var = new lc1(1, dph.a(dobVar));
        lc1Var.s();
        int length = ch3VarArr.length;
        ve0[] ve0VarArr = new ve0[length];
        for (int i = 0; i < length; i++) {
            ch3 ch3Var = ch3VarArr[i];
            ch3Var.start();
            ve0 ve0Var = new ve0(xe0Var, lc1Var);
            ve0Var.f = tph.c(ch3Var, true, ve0Var);
            ve0VarArr[i] = ve0Var;
        }
        we0 we0Var = new we0(ve0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ve0 ve0Var2 = ve0VarArr[i2];
            ve0Var2.getClass();
            ny.a.putObjectVolatile(ve0Var2, ve0.n, we0Var);
        }
        if (!(lc1Var.r() instanceof gv7)) {
            we0Var.b();
        } else {
            lc1Var.v(we0Var);
        }
        return lc1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.vy2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqg.b(java.util.Collection, vy2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.h26[] r6, defpackage.vy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqg.c(h26[], vy2):java.lang.Object");
    }
}
