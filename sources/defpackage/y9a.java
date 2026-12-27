package defpackage;
public final class y9a extends q13 implements dv4 {
    public final dv4 a;
    public final c23 b;
    public final int c;
    public c23 d;
    public p13 e;

    public y9a(dv4 dv4Var, c23 c23Var) {
        super(iu2.c, p94.a);
        this.a = dv4Var;
        this.b = c23Var;
        this.c = ((Number) c23Var.fold(0, new ir2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, p13 p13Var) {
        try {
            Object d = d(p13Var, obj);
            if (d == l23.a) {
                return d;
            }
            return rde.a;
        } catch (Throwable th) {
            this.d = new lx3(p13Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.p13 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9a.d(p13, java.lang.Object):java.lang.Object");
    }

    @Override
    public final m23 getCallerFrame() {
        p13 p13Var = this.e;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }

    @Override
    public final c23 getContext() {
        c23 c23Var = this.d;
        if (c23Var == null) {
            return p94.a;
        }
        return c23Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = pv9.a(obj);
        if (a != null) {
            this.d = new lx3(getContext(), a);
        }
        p13 p13Var = this.e;
        if (p13Var != null) {
            p13Var.resumeWith(obj);
        }
        return l23.a;
    }
}
