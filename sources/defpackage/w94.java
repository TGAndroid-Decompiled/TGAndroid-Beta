package defpackage;

import java.util.Collections;
import java.util.Map;
public final class w94 {
    public static volatile w94 a;
    public static final w94 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static w94 a() {
        w94 w94Var;
        f39 f39Var = f39.c;
        w94 w94Var2 = a;
        if (w94Var2 == null) {
            synchronized (w94.class) {
                w94Var = a;
                if (w94Var == null) {
                    Class cls = v94.a;
                    w94 w94Var3 = null;
                    if (cls != null) {
                        try {
                            w94Var3 = (w94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (w94Var3 != null) {
                        w94Var = w94Var3;
                    } else {
                        w94Var = b;
                    }
                    a = w94Var;
                }
            }
            return w94Var;
        }
        return w94Var2;
    }
}
