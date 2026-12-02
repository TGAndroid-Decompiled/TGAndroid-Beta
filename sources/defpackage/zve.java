package defpackage;

import java.util.Collections;
import java.util.Map;
public final class zve {
    public static volatile zve a;
    public static volatile zve b;
    public static final zve c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (zve.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
