package defpackage;
public abstract class y0e {
    public static final Object a(xf3[] xf3VarArr, pnb pnbVar) {
        if (xf3VarArr.length == 0) {
            return f54.a;
        }
        be0 be0Var = new be0(xf3VarArr);
        bc1 bc1Var = new bc1(1, lye.a(pnbVar));
        bc1Var.s();
        int length = xf3VarArr.length;
        zd0[] zd0VarArr = new zd0[length];
        for (int i = 0; i < length; i++) {
            xf3 xf3Var = xf3VarArr[i];
            xf3Var.start();
            zd0 zd0Var = new zd0(be0Var, bc1Var);
            zd0Var.f = xye.c(xf3Var, true, zd0Var);
            zd0VarArr[i] = zd0Var;
        }
        ae0 ae0Var = new ae0(zd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            zd0 zd0Var2 = zd0VarArr[i2];
            zd0Var2.getClass();
            wx.a.putObjectVolatile(zd0Var2, zd0.n, ae0Var);
        }
        if (!(bc1Var.r() instanceof ht7)) {
            ae0Var.b();
        } else {
            bc1Var.v(ae0Var);
        }
        return bc1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.cz2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0e.b(java.util.Collection, cz2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.rz5[] r6, defpackage.cz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0e.c(rz5[], cz2):java.lang.Object");
    }
}
