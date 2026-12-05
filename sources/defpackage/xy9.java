package defpackage;
public final class xy9 extends xy2 implements pp4 {
    public final pp4 a;
    public final jz2 b;
    public final int c;
    public jz2 d;
    public wy2 e;

    public xy9(pp4 pp4Var, jz2 jz2Var) {
        super(or2.c, y44.a);
        this.a = pp4Var;
        this.b = jz2Var;
        this.c = ((Number) jz2Var.fold(0, new oo2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        try {
            Object d = d(wy2Var, obj);
            if (d == sz2.a) {
                return d;
            }
            return vgc.a;
        } catch (Throwable th) {
            this.d = new xs3(wy2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.wy2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy9.d(wy2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.e;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override
    public final jz2 getContext() {
        jz2 jz2Var = this.d;
        if (jz2Var == null) {
            return y44.a;
        }
        return jz2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = yk9.a(obj);
        if (a != null) {
            this.d = new xs3(getContext(), a);
        }
        wy2 wy2Var = this.e;
        if (wy2Var != null) {
            wy2Var.resumeWith(obj);
        }
        return sz2.a;
    }
}
