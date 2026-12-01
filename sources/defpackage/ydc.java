package defpackage;
public final class ydc extends zy9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    public ydc(defpackage.dy2 r3, defpackage.qy2 r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ydc.<init>(dy2, qy2):void");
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

    public final void T(qy2 qy2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new w18(qy2Var, obj));
    }

    @Override
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            w18 w18Var = (w18) this.f.get();
            if (w18Var != null) {
                tnd.a((qy2) w18Var.a, w18Var.b);
            }
            this.f.remove();
        }
        Object a = j4e.a(obj);
        dy2 dy2Var = this.e;
        qy2 context = dy2Var.getContext();
        ydc ydcVar = null;
        Object c = tnd.c(context, null);
        if (c != tnd.a) {
            ydcVar = mje.c(dy2Var, context, c);
        }
        try {
            this.e.resumeWith(a);
            if (ydcVar != null && !ydcVar.S()) {
                return;
            }
            tnd.a(context, c);
        } catch (Throwable th) {
            if (ydcVar == null || ydcVar.S()) {
                tnd.a(context, c);
            }
            throw th;
        }
    }
}
