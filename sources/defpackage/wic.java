package defpackage;
public final class wic extends d3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public wic(defpackage.qz2 r3, defpackage.d03 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wic.<init>(qz2, d03):void");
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

    public final void T(d03 d03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new c68(d03Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            c68 c68Var = (c68) this.f.get();
            if (c68Var != null) {
                usd.a((d03) c68Var.a, c68Var.b);
            }
            this.f.remove();
        }
        Object a = r9e.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        wic wicVar = null;
        Object c = usd.c(context, null);
        if (c != usd.a) {
            wicVar = toe.c(qz2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (wicVar != null && !wicVar.S()) {
                return;
            }
            usd.a(context, c);
        } catch (Throwable th) {
            if (wicVar == null || wicVar.S()) {
                usd.a(context, c);
            }
            throw th;
        }
    }
}
