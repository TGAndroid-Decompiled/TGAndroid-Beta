package defpackage;
public abstract class y6e {
    public static final Object a(kg3[] kg3VarArr, lsb lsbVar) {
        if (kg3VarArr.length == 0) {
            return w54.a;
        }
        he0 he0Var = new he0(kg3VarArr);
        gc1 gc1Var = new gc1(1, l4f.a(lsbVar));
        gc1Var.s();
        int length = kg3VarArr.length;
        fe0[] fe0VarArr = new fe0[length];
        for (int i = 0; i < length; i++) {
            kg3 kg3Var = kg3VarArr[i];
            kg3Var.start();
            fe0 fe0Var = new fe0(he0Var, gc1Var);
            fe0Var.f = x4f.c(kg3Var, true, fe0Var);
            fe0VarArr[i] = fe0Var;
        }
        ge0 ge0Var = new ge0(fe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            fe0 fe0Var2 = fe0VarArr[i2];
            fe0Var2.getClass();
            cy.a.putObjectVolatile(fe0Var2, fe0.n, ge0Var);
        }
        if (!(gc1Var.r() instanceof fw7)) {
            ge0Var.b();
        } else {
            gc1Var.v(ge0Var);
        }
        return gc1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.oz2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6e.b(java.util.Collection, oz2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.f26[] r6, defpackage.oz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y6e.c(f26[], oz2):java.lang.Object");
    }
}
