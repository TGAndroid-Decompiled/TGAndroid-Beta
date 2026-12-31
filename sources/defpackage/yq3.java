package defpackage;
public final class yq3 extends ar3 implements ey2, hx2 {
    public static final long n = jy.a.objectFieldOffset(yq3.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile Object _reusableCancellableContinuation$volatile;
    public final xx2 d;
    public final ix2 e;
    public Object f;
    public final Object h;

    public yq3(xx2 xx2Var, ix2 ix2Var) {
        super(-1);
        this.d = xx2Var;
        this.e = ix2Var;
        this.f = pef.a;
        this.h = hrg.b(ix2Var.getContext());
    }

    @Override
    public final ey2 getCallerFrame() {
        return this.e;
    }

    @Override
    public final ux2 getContext() {
        return this.e.getContext();
    }

    @Override
    public final Object i() {
        Object obj = this.f;
        this.f = pef.a;
        return obj;
    }

    @Override
    public final void resumeWith(Object obj) {
        Object fq2Var;
        Throwable a = pi9.a(obj);
        if (a == null) {
            fq2Var = obj;
        } else {
            fq2Var = new fq2(a, false);
        }
        ix2 ix2Var = this.e;
        ux2 context = ix2Var.getContext();
        xx2 xx2Var = this.d;
        if (xx2Var.e(context)) {
            this.f = fq2Var;
            this.c = 0;
            xx2Var.d(ix2Var.getContext(), this);
            return;
        }
        f64 a2 = yxe.a();
        if (a2.c >= 4294967296L) {
            this.f = fq2Var;
            this.c = 0;
            wt wtVar = a2.e;
            if (wtVar == null) {
                wtVar = new wt();
                a2.e = wtVar;
            }
            wtVar.addLast(this);
            return;
        }
        a2.j(true);
        try {
            ux2 context2 = ix2Var.getContext();
            Object c = hrg.c(context2, this.h);
            ix2Var.resumeWith(obj);
            hrg.a(context2, c);
            do {
            } while (a2.m());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + x93.b(this.e) + ']';
    }

    @Override
    public final hx2 d() {
        return this;
    }
}
