package defpackage;
public final class zq3 extends br3 implements tz2, wy2 {
    public static final long n = qx.a.objectFieldOffset(zq3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final mz2 d;
    public final xy2 e;
    public Object f;
    public final Object h;

    public zq3(mz2 mz2Var, xy2 xy2Var) {
        super(-1);
        this.d = mz2Var;
        this.e = xy2Var;
        this.f = rdc.a;
        this.h = xod.b(xy2Var.getContext());
    }

    @Override
    public final tz2 getCallerFrame() {
        return this.e;
    }

    @Override
    public final jz2 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = rdc.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object or2Var;
        Throwable a = sj9.a(obj);
        if (a == null) {
            or2Var = obj;
        } else {
            or2Var = new or2(a, false);
        }
        xy2 xy2Var = this.e;
        jz2 context = xy2Var.getContext();
        mz2 mz2Var = this.d;
        if (mz2Var.d(context)) {
            this.f = or2Var;
            this.c = 0;
            mz2Var.c(xy2Var.getContext(), this);
            return;
        }
        a74 a2 = axb.a();
        if (a2.c >= 4294967296L) {
            this.f = or2Var;
            this.c = 0;
            ws wsVar = a2.e;
            if (wsVar == null) {
                wsVar = new ws();
                a2.e = wsVar;
            }
            wsVar.addLast(this);
            return;
        }
        a2.g(true);
        try {
            jz2 context2 = xy2Var.getContext();
            Object c = xod.c(context2, this.h);
            xy2Var.resumeWith(obj);
            xod.a(context2, c);
            do {
            } while (a2.i());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + kb3.d(this.e) + ']';
    }

    @Override
    public final wy2 d() {
        return this;
    }
}
