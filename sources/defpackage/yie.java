package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
public abstract class yie {
    public static w73 a(ee9 ee9Var, String str, v49 v49Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = b5f.d(str, v49Var.c);
        long j = v49Var.a;
        long j2 = v49Var.b;
        String a = ee9Var.a();
        if (a == null) {
            a = b5f.d(((xg0) ee9Var.b.get(0)).a, v49Var.c).toString();
        }
        String str2 = a;
        yye.l(d, "The uri must be set.");
        return new w73(d, 1, null, wb9.h, j, j2, str2, i);
    }
}
