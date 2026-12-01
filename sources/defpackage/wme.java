package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class wme {
    public static t83 a(pg9 pg9Var, String str, f79 f79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = a8f.d(str, f79Var.c);
        long j = f79Var.a;
        long j2 = f79Var.b;
        String a = pg9Var.a();
        if (a == null) {
            a = a8f.d(((hh0) pg9Var.b.get(0)).a, f79Var.c).toString();
        }
        String str2 = a;
        y1f.l(d, "The uri must be set.");
        return new t83(d, 1, null, ie9.h, j, j2, str2, i);
    }
}
