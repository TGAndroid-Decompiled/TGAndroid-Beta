package defpackage;
public final class xk9 implements ina {
    public static final int g;
    public static final rj9 h;
    public final q4c a;
    public final lm4 b;
    public final rs c;
    public final zk9 d;
    public final fna e;
    public final or7 f;

    static {
        int i = dv3.d;
        g = (int) dv3.d(cye.c(24, hv3.HOURS), hv3.SECONDS);
        h = new rj9("com/google/firebase/sessions//");
    }

    public xk9(q4c q4cVar, lm4 lm4Var, rs rsVar, zk9 zk9Var, fna fnaVar) {
        q4cVar.getClass();
        lm4Var.getClass();
        rsVar.getClass();
        zk9Var.getClass();
        fnaVar.getClass();
        this.a = q4cVar;
        this.b = lm4Var;
        this.c = rsVar;
        this.d = zk9Var;
        this.e = fnaVar;
        this.f = new or7();
    }

    public static String e(String str) {
        rj9 rj9Var = h;
        rj9Var.getClass();
        String replaceAll = rj9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.nz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.a(nz2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final dv3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = dv3.d;
            return new dv3(cye.c(num.intValue(), hv3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
