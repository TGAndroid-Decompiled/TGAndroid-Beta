package defpackage;
public final class yta {
    public final yua a;
    public final yua b;

    public yta(yua yuaVar, yua yuaVar2) {
        yuaVar.getClass();
        yuaVar2.getClass();
        this.a = yuaVar;
        this.b = yuaVar2;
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

    public final java.lang.Object b(defpackage.y13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yta.b(y13):java.lang.Object");
    }
}
