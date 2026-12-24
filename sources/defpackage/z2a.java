package defpackage;
public final class z2a extends oz2 implements kq4 {
    public final kq4 a;
    public final a03 b;
    public final int c;
    public a03 d;
    public nz2 e;

    public z2a(kq4 kq4Var, a03 a03Var) {
        super(gs2.c, t54.a);
        this.a = kq4Var;
        this.b = a03Var;
        this.c = ((Number) a03Var.fold(0, new hp2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, nz2 nz2Var) {
        try {
            Object d = d(nz2Var, obj);
            if (d == j03.a) {
                return d;
            }
            return emc.a;
        } catch (Throwable th) {
            this.d = new xt3(nz2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.nz2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2a.d(nz2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final k03 getCallerFrame() {
        nz2 nz2Var = this.e;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }

    @Override
    public final a03 getContext() {
        a03 a03Var = this.d;
        if (a03Var == null) {
            return t54.a;
        }
        return a03Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = bp9.a(obj);
        if (a != null) {
            this.d = new xt3(getContext(), a);
        }
        nz2 nz2Var = this.e;
        if (nz2Var != null) {
            nz2Var.resumeWith(obj);
        }
        return j03.a;
    }
}
