package defpackage;
public final class xec extends sz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public xec(defpackage.wy2 r3, defpackage.jz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xec.<init>(wy2, jz2):void");
    }

    public final boolean S() {
        boolean z;
        if (this.threadLocalIsSet && this.f.get() == null) {
            z = true;
        } else {
            z = false;
        }
        this.f.remove();
        return !z;
    }

    public final void T(jz2 jz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new p28(jz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            p28 p28Var = (p28) this.f.get();
            if (p28Var != null) {
                wod.a((jz2) p28Var.a, p28Var.b);
            }
            this.f.remove();
        }
        Object a = l5e.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        xec xecVar = null;
        Object c = wod.c(context, null);
        if (c != wod.a) {
            xecVar = oke.c(wy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (xecVar != null && !xecVar.S()) {
                return;
            }
            wod.a(context, c);
        } catch (Throwable th) {
            if (xecVar == null || xecVar.S()) {
                wod.a(context, c);
            }
            throw th;
        }
    }
}
