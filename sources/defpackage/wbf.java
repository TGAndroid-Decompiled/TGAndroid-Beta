package defpackage;

import java.util.Collections;
import java.util.Map;
public final class wbf {
    public static volatile wbf a;
    public static volatile wbf b;
    public static final wbf c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (wbf.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
