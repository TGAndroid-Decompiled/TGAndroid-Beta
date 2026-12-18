package defpackage;
public final class wrc extends zaa {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public wrc(defpackage.v03 r3, defpackage.i13 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wrc.<init>(v03, i13):void");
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

    public final void T(i13 i13Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new wc8(i13Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            wc8 wc8Var = (wc8) this.f.get();
            if (wc8Var != null) {
                r3e.a((i13) wc8Var.a, wc8Var.b);
            }
            this.f.remove();
        }
        Object a = hze.a(obj);
        v03 v03Var = this.e;
        i13 context = v03Var.getContext();
        wrc wrcVar = null;
        Object c = r3e.c(context, null);
        if (c != r3e.a) {
            wrcVar = l0f.c(v03Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (wrcVar != null && !wrcVar.S()) {
                return;
            }
            r3e.a(context, c);
        } catch (Throwable th) {
            if (wrcVar == null || wrcVar.S()) {
                r3e.a(context, c);
            }
            throw th;
        }
    }
}
