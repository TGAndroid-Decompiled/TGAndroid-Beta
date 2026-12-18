package defpackage;
public final class yp9 implements hta {
    public static final int g;
    public static final ro9 h;
    public final lac a;
    public final jq4 b;
    public final ss c;
    public final aq9 d;
    public final eta e;
    public final lw7 f;

    static {
        int i = px3.d;
        g = (int) px3.d(v5f.c(24, tx3.HOURS), tx3.SECONDS);
        h = new ro9("com/google/firebase/sessions//");
    }

    public yp9(lac lacVar, jq4 jq4Var, ss ssVar, aq9 aq9Var, eta etaVar) {
        lacVar.getClass();
        jq4Var.getClass();
        ssVar.getClass();
        aq9Var.getClass();
        etaVar.getClass();
        this.a = lacVar;
        this.b = jq4Var;
        this.c = ssVar;
        this.d = aq9Var;
        this.e = etaVar;
        this.f = new lw7();
    }

    public static String e(String str) {
        ro9 ro9Var = h;
        ro9Var.getClass();
        String replaceAll = ro9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.v03 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp9.a(v03):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final px3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = px3.d;
            return new px3(v5f.c(num.intValue(), tx3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
