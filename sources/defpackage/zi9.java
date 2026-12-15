package defpackage;
public final class zi9 implements gla {
    public static final int g;
    public static final th9 h;
    public final z1c a;
    public final rm4 b;
    public final rs c;
    public final bj9 d;
    public final dla e;
    public final jq7 f;

    static {
        int i = bv3.d;
        g = (int) bv3.d(ave.c(24, fv3.HOURS), fv3.SECONDS);
        h = new th9("com/google/firebase/sessions//");
    }

    public zi9(z1c z1cVar, rm4 rm4Var, rs rsVar, bj9 bj9Var, dla dlaVar) {
        z1cVar.getClass();
        rm4Var.getClass();
        rsVar.getClass();
        bj9Var.getClass();
        dlaVar.getClass();
        this.a = z1cVar;
        this.b = rm4Var;
        this.c = rsVar;
        this.d = bj9Var;
        this.e = dlaVar;
        this.f = new jq7();
    }

    public static String e(String str) {
        th9 th9Var = h;
        th9Var.getClass();
        String replaceAll = th9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.qz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi9.a(qz2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final bv3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = bv3.d;
            return new bv3(ave.c(num.intValue(), fv3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
