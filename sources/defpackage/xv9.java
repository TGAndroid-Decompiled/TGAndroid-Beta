package defpackage;
public final class xv9 extends lx2 implements pn4 {
    public final pn4 a;
    public final xx2 b;
    public final int c;
    public xx2 d;
    public kx2 e;

    public xv9(pn4 pn4Var, xx2 xx2Var) {
        super(hq2.c, g34.a);
        this.a = pn4Var;
        this.b = xx2Var;
        this.c = ((Number) xx2Var.fold(0, new hn2((byte) 5))).intValue();
    }

    @Override
    public final Object c(Object obj, kx2 kx2Var) {
        try {
            Object d = d(kx2Var, obj);
            if (d == gy2.a) {
                return d;
            }
            return edc.a;
        } catch (Throwable th) {
            this.d = new hr3(kx2Var.getContext(), th);
            throw th;
        }
    }

    public final java.lang.Object d(defpackage.kx2 r14, java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xv9.d(kx2, java.lang.Object):java.lang.Object");
    }

    @Override
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.e;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }

    @Override
    public final xx2 getContext() {
        xx2 xx2Var = this.d;
        if (xx2Var == null) {
            return g34.a;
        }
        return xx2Var;
    }

    @Override
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        Throwable a = yh9.a(obj);
        if (a != null) {
            this.d = new hr3(getContext(), a);
        }
        kx2 kx2Var = this.e;
        if (kx2Var != null) {
            kx2Var.resumeWith(obj);
        }
        return gy2.a;
    }
}
