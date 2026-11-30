package defpackage;
public final class wcc extends ay9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public wcc(defpackage.kx2 r3, defpackage.xx2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wcc.<init>(kx2, xx2):void");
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

    public final void T(xx2 xx2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new v08(xx2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            v08 v08Var = (v08) this.f.get();
            if (v08Var != null) {
                smd.a((xx2) v08Var.a, v08Var.b);
            }
            this.f.remove();
        }
        Object a = d3e.a(obj);
        kx2 kx2Var = this.e;
        xx2 context = kx2Var.getContext();
        wcc wccVar = null;
        Object c = smd.c(context, null);
        if (c != smd.a) {
            wccVar = iie.c(kx2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (wccVar != null && !wccVar.S()) {
                return;
            }
            smd.a(context, c);
        } catch (Throwable th) {
            if (wccVar == null || wccVar.S()) {
                smd.a(context, c);
            }
            throw th;
        }
    }
}
