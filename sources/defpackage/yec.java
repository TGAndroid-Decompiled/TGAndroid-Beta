package defpackage;
public final class yec extends tz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public yec(defpackage.wy2 r3, defpackage.jz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yec.<init>(wy2, jz2):void");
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
        this.f.set(new q28(jz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            q28 q28Var = (q28) this.f.get();
            if (q28Var != null) {
                xod.a((jz2) q28Var.a, q28Var.b);
            }
            this.f.remove();
        }
        Object a = m5e.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        yec yecVar = null;
        Object c = xod.c(context, null);
        if (c != xod.a) {
            yecVar = pke.c(wy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (yecVar != null && !yecVar.S()) {
                return;
            }
            xod.a(context, c);
        } catch (Throwable th) {
            if (yecVar == null || yecVar.S()) {
                xod.a(context, c);
            }
            throw th;
        }
    }
}
