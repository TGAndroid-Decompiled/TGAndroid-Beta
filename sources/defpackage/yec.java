package defpackage;
public final class yec extends tz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public yec(defpackage.xy2 r3, defpackage.kz2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yec.<init>(xy2, kz2):void");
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

    public final void T(kz2 kz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new q28(kz2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            q28 q28Var = (q28) this.f.get();
            if (q28Var != null) {
                wod.a((kz2) q28Var.a, q28Var.b);
            }
            this.f.remove();
        }
        Object a = l5e.a(obj);
        xy2 xy2Var = this.e;
        kz2 context = xy2Var.getContext();
        yec yecVar = null;
        Object c = wod.c(context, null);
        if (c != wod.a) {
            yecVar = oke.c(xy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (yecVar != null && !yecVar.S()) {
                return;
            }
            wod.a(context, c);
        } catch (Throwable th) {
            if (yecVar == null || yecVar.S()) {
                wod.a(context, c);
            }
            throw th;
        }
    }
}
