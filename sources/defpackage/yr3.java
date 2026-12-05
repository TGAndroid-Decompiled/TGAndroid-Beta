package defpackage;
public final class yr3 implements n16 {
    public static final yr3 a = new Object();
    public static final ft8 b = new ft8("kotlin.Double", et8.c);

    @Override
    public final void b(a40 a40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        xk1 xk1Var = (xk1) ((m41) a40Var.b).c;
        if (a40Var.a) {
            a40Var.k(String.valueOf(doubleValue));
        } else {
            xk1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String xk1Var2 = xk1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) yye.b(-1, xk1Var2)));
    }

    @Override
    public final Object c(etf etfVar) {
        p9c p9cVar = (p9c) etfVar.d;
        String k = p9cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            p9c.m(p9cVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            p9c.m(p9cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final ifa d() {
        return b;
    }
}
