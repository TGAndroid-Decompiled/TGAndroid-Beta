package defpackage;
public final class xj9 implements bma {
    public static final int g;
    public static final ri9 h;
    public final upe a;
    public final nn4 b;
    public final dt c;
    public final zj9 d;
    public final yla e;
    public final tr7 f;

    static {
        int i = rv3.d;
        g = (int) rv3.d(imh.c(24, vv3.HOURS), vv3.SECONDS);
        h = new ri9("com/google/firebase/sessions//");
    }

    public xj9(upe upeVar, nn4 nn4Var, dt dtVar, zj9 zj9Var, yla ylaVar) {
        upeVar.getClass();
        nn4Var.getClass();
        dtVar.getClass();
        zj9Var.getClass();
        ylaVar.getClass();
        this.a = upeVar;
        this.b = nn4Var;
        this.c = dtVar;
        this.d = zj9Var;
        this.e = ylaVar;
        this.f = new tr7();
    }

    public static String e(String str) {
        ri9 ri9Var = h;
        ri9Var.getClass();
        String replaceAll = ri9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.wy2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj9.a(wy2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final rv3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = rv3.d;
            return new rv3(imh.c(num.intValue(), vv3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
