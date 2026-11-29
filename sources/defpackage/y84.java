package defpackage;

import java.util.Collections;
import java.util.Map;
public final class y84 {
    public static volatile y84 a;
    public static final y84 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static y84 a() {
        y84 y84Var;
        dz8 dz8Var = dz8.c;
        y84 y84Var2 = a;
        if (y84Var2 == null) {
            synchronized (y84.class) {
                y84Var = a;
                if (y84Var == null) {
                    Class cls = x84.a;
                    y84 y84Var3 = null;
                    if (cls != null) {
                        try {
                            y84Var3 = (y84) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (y84Var3 != null) {
                        y84Var = y84Var3;
                    } else {
                        y84Var = b;
                    }
                    a = y84Var;
                }
            }
            return y84Var;
        }
        return y84Var2;
    }
}
