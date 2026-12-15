package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class yff {
    public static final el6 d = new el6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public yff(String str, Bundle bundle) {
        this.a = str;
        this.b = lff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = lff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.tjf a(defpackage.hcf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yff.a(hcf, int):tjf");
    }

    public final rjf b(hcf hcfVar) {
        long j;
        rjf m = tjf.m();
        long j2 = hcfVar.d;
        m.c();
        tjf.t((tjf) m.b, j2);
        int i = hcfVar.e;
        hcfVar.e = i + 1;
        m.c();
        tjf.o((tjf) m.b, i);
        String str = hcfVar.c;
        if (str != null) {
            m.c();
            tjf.y((tjf) m.b, str);
        }
        String str2 = hcfVar.h;
        if (str2 != null) {
            m.c();
            tjf.u((tjf) m.b, str2);
        }
        ajf l = djf.l();
        l.c();
        djf.n((djf) l.b, e);
        l.c();
        djf.m((djf) l.b, this.a);
        m.c();
        tjf.r((tjf) m.b, (djf) l.a());
        fjf l2 = gjf.l();
        if (hcfVar.b != null) {
            zlf l3 = bmf.l();
            String str3 = hcfVar.b;
            l3.c();
            bmf.m((bmf) l3.b, str3);
            l2.c();
            gjf.o((gjf) l2.b, (bmf) l3.a());
        }
        l2.c();
        boolean z = false;
        gjf.p((gjf) l2.b, false);
        String str4 = hcfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                el6 el6Var = d;
                Log.w(el6Var.a, el6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            gjf.q((gjf) l2.b, j);
        }
        int i2 = hcfVar.g;
        l2.c();
        gjf.t((gjf) l2.b, i2);
        if (hcfVar.a.c == 2) {
            z = true;
        }
        l2.c();
        gjf.u((gjf) l2.b, z);
        boolean z2 = hcfVar.i;
        l2.c();
        gjf.x((gjf) l2.b, z2);
        m.c();
        tjf.p((tjf) m.b, (gjf) l2.a());
        return m;
    }
}
