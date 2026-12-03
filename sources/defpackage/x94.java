package defpackage;

import java.util.Collections;
import java.util.Map;
public final class x94 {
    public static volatile x94 a;
    public static final x94 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static x94 a() {
        x94 x94Var;
        y19 y19Var = y19.c;
        x94 x94Var2 = a;
        if (x94Var2 == null) {
            synchronized (x94.class) {
                x94Var = a;
                if (x94Var == null) {
                    Class cls = w94.a;
                    x94 x94Var3 = null;
                    if (cls != null) {
                        try {
                            x94Var3 = (x94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (x94Var3 != null) {
                        x94Var = x94Var3;
                    } else {
                        x94Var = b;
                    }
                    a = x94Var;
                }
            }
            return x94Var;
        }
        return x94Var2;
    }
}
