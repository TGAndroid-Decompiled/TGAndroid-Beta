package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class wff {
    public static final cl6 d = new cl6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public wff(String str, Bundle bundle) {
        this.a = str;
        this.b = jff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = jff.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.rjf a(defpackage.fcf r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wff.a(fcf, int):rjf");
    }

    public final pjf b(fcf fcfVar) {
        long j;
        pjf m = rjf.m();
        long j2 = fcfVar.d;
        m.c();
        rjf.t((rjf) m.b, j2);
        int i = fcfVar.e;
        fcfVar.e = i + 1;
        m.c();
        rjf.o((rjf) m.b, i);
        String str = fcfVar.c;
        if (str != null) {
            m.c();
            rjf.y((rjf) m.b, str);
        }
        String str2 = fcfVar.h;
        if (str2 != null) {
            m.c();
            rjf.u((rjf) m.b, str2);
        }
        yif l = bjf.l();
        l.c();
        bjf.n((bjf) l.b, e);
        l.c();
        bjf.m((bjf) l.b, this.a);
        m.c();
        rjf.r((rjf) m.b, (bjf) l.a());
        djf l2 = ejf.l();
        if (fcfVar.b != null) {
            xlf l3 = zlf.l();
            String str3 = fcfVar.b;
            l3.c();
            zlf.m((zlf) l3.b, str3);
            l2.c();
            ejf.o((ejf) l2.b, (zlf) l3.a());
        }
        l2.c();
        boolean z = false;
        ejf.p((ejf) l2.b, false);
        String str4 = fcfVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                cl6 cl6Var = d;
                Log.w(cl6Var.a, cl6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ejf.q((ejf) l2.b, j);
        }
        int i2 = fcfVar.g;
        l2.c();
        ejf.t((ejf) l2.b, i2);
        if (fcfVar.a.c == 2) {
            z = true;
        }
        l2.c();
        ejf.u((ejf) l2.b, z);
        boolean z2 = fcfVar.i;
        l2.c();
        ejf.x((ejf) l2.b, z2);
        m.c();
        rjf.p((rjf) m.b, (ejf) l2.a());
        return m;
    }
}
