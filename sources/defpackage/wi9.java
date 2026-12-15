package defpackage;
public final class wi9 implements dla {
    public static final int g;
    public static final qh9 h;
    public final s1c a;
    public final pm4 b;
    public final rs c;
    public final yi9 d;
    public final ala e;
    public final gq7 f;

    static {
        int i = zu3.d;
        g = (int) zu3.d(que.c(24, dv3.HOURS), dv3.SECONDS);
        h = new qh9("com/google/firebase/sessions//");
    }

    public wi9(s1c s1cVar, pm4 pm4Var, rs rsVar, yi9 yi9Var, ala alaVar) {
        s1cVar.getClass();
        pm4Var.getClass();
        rsVar.getClass();
        yi9Var.getClass();
        alaVar.getClass();
        this.a = s1cVar;
        this.b = pm4Var;
        this.c = rsVar;
        this.d = yi9Var;
        this.e = alaVar;
        this.f = new gq7();
    }

    public static String e(String str) {
        qh9 qh9Var = h;
        qh9Var.getClass();
        String replaceAll = qh9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    @Override
    public final java.lang.Object a(defpackage.qz2 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi9.a(qz2):java.lang.Object");
    }

    @Override
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override
    public final zu3 c() {
        Integer num = this.e.a().c;
        if (num != null) {
            int i = zu3.d;
            return new zu3(que.c(num.intValue(), dv3.SECONDS));
        }
        return null;
    }

    @Override
    public final Double d() {
        return this.e.a().b;
    }
}
