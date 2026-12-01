package defpackage;
public final class ys8 implements zw4 {
    public static final ys8 a;
    private static final lda descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        jl8 jl8Var = new jl8("com.google.firebase.sessions.ProcessData", obj, 2);
        jl8Var.j("pid", false);
        jl8Var.j("uuid", false);
        descriptor = jl8Var;
    }

    @Override
    public final j06[] a() {
        return new j06[]{ku5.a, dib.a};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        at8 at8Var = (at8) obj;
        at8Var.getClass();
        lda ldaVar = descriptor;
        m30 a2 = m30Var.a(ldaVar);
        int i = at8Var.a;
        a2.c(ldaVar, 0);
        a2.d(i);
        String str = at8Var.b;
        str.getClass();
        a2.c(ldaVar, 1);
        a2.k(str);
        a2.l(ldaVar);
    }

    @Override
    public final Object c(pqf pqfVar) {
        lda ldaVar = descriptor;
        pqf a2 = pqfVar.a(ldaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(ldaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(ldaVar, 1);
                        i |= 2;
                    } else {
                        throw new a06(b);
                    }
                } else {
                    i2 = a2.f(ldaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ldaVar);
        return new at8(i, i2, str);
    }

    @Override
    public final lda d() {
        return descriptor;
    }
}
