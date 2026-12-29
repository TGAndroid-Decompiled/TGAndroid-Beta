package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class y5i {
    public static final zl6 d = new zl6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public y5i(String str, Bundle bundle) {
        this.a = str;
        this.b = b7i.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = b7i.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.u9i a(defpackage.h2i r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5i.a(h2i, int):u9i");
    }

    public final s9i b(h2i h2iVar) {
        long j;
        s9i m = u9i.m();
        long j2 = h2iVar.d;
        m.c();
        u9i.t((u9i) m.b, j2);
        int i = h2iVar.e;
        h2iVar.e = i + 1;
        m.c();
        u9i.o((u9i) m.b, i);
        String str = h2iVar.c;
        if (str != null) {
            m.c();
            u9i.y((u9i) m.b, str);
        }
        String str2 = h2iVar.h;
        if (str2 != null) {
            m.c();
            u9i.u((u9i) m.b, str2);
        }
        b9i l = e9i.l();
        l.c();
        e9i.n((e9i) l.b, e);
        l.c();
        e9i.m((e9i) l.b, this.a);
        m.c();
        u9i.r((u9i) m.b, (e9i) l.a());
        g9i l2 = h9i.l();
        if (h2iVar.b != null) {
            aci l3 = cci.l();
            String str3 = h2iVar.b;
            l3.c();
            cci.m((cci) l3.b, str3);
            l2.c();
            h9i.o((h9i) l2.b, (cci) l3.a());
        }
        l2.c();
        boolean z = false;
        h9i.p((h9i) l2.b, false);
        String str4 = h2iVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                zl6 zl6Var = d;
                Log.w(zl6Var.a, zl6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            h9i.q((h9i) l2.b, j);
        }
        int i2 = h2iVar.g;
        l2.c();
        h9i.t((h9i) l2.b, i2);
        if (h2iVar.a.c == 2) {
            z = true;
        }
        l2.c();
        h9i.u((h9i) l2.b, z);
        boolean z2 = h2iVar.i;
        l2.c();
        h9i.x((h9i) l2.b, z2);
        m.c();
        u9i.p((u9i) m.b, (h9i) l2.a());
        return m;
    }
}
