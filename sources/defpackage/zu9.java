package defpackage;
public final class zu9 extends gy2 implements qn4 {
    public final qn4 a;
    public final sy2 b;
    public final int c;
    public sy2 d;
    public fy2 e;

    public zu9(qn4 qn4Var, sy2 sy2Var) {
        super(dr2.c, z34.a);
        this.a = qn4Var;
        this.b = sy2Var;
        this.c = ((Number) sy2Var.fold(0, new eo2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, fy2 fy2Var) {
        try {
            Object d = d(fy2Var, obj);
            if (d == bz2.a) {
                return d;
            }
            return icc.a;
        } catch (Throwable th) {
            this.d = new bs3(fy2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.fy2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu9.d(fy2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final cz2 getCallerFrame() {
        fy2 fy2Var = this.e;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }

    @Override
    public final sy2 getContext() {
        sy2 sy2Var = this.d;
        if (sy2Var == null) {
            return z34.a;
        }
        return sy2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = bh9.a(obj);
        if (a != null) {
            this.d = new bs3(getContext(), a);
        }
        fy2 fy2Var = this.e;
        if (fy2Var != null) {
            fy2Var.resumeWith(obj);
        }
        return bz2.a;
    }
}
