package defpackage;
public final class wff extends ky9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public wff(defpackage.hx2 r3, defpackage.ux2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wff.<init>(hx2, ux2):void");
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

    public final void T(ux2 ux2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new u38(ux2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            u38 u38Var = (u38) this.f.get();
            if (u38Var != null) {
                hrg.a((ux2) u38Var.a, u38Var.b);
            }
            this.f.remove();
        }
        Object a = fph.a(obj);
        hx2 hx2Var = this.e;
        ux2 context = hx2Var.getContext();
        wff wffVar = null;
        Object c = hrg.c(context, null);
        if (c != hrg.a) {
            wffVar = sqh.c(hx2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (wffVar != null && !wffVar.S()) {
                return;
            }
            hrg.a(context, c);
        } catch (Throwable th) {
            if (wffVar == null || wffVar.S()) {
                hrg.a(context, c);
            }
            throw th;
        }
    }
}
