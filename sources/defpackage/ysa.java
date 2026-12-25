package defpackage;
public final class ysa {
    public final yta a;
    public final yta b;

    public ysa(yta ytaVar, yta ytaVar2) {
        ytaVar.getClass();
        ytaVar2.getClass();
        this.a = ytaVar;
        this.b = ytaVar2;
    }

    public final double a() {
        Double d = this.a.d();
        if (d != null) {
            double doubleValue = d.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double d2 = this.b.d();
        if (d2 != null) {
            double doubleValue2 = d2.doubleValue();
            if (0.0d <= doubleValue2 && doubleValue2 <= 1.0d) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    public final java.lang.Object b(defpackage.w13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ysa.b(w13):java.lang.Object");
    }
}
