package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
public final class xbh {
    public static final lr6 d = new lr6("ApplicationAnalyticsUtils", null);
    public static final String e = "21.4.0";
    public final String a;
    public final Map b;
    public final Map c;

    public xbh(String str, Bundle bundle) {
        this.a = str;
        this.b = nch.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.c = nch.a("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    public final defpackage.sfh a(defpackage.h8h r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xbh.a(h8h, int):sfh");
    }

    public final qfh b(h8h h8hVar) {
        long j;
        qfh m = sfh.m();
        long j2 = h8hVar.d;
        m.c();
        sfh.t((sfh) m.b, j2);
        int i = h8hVar.e;
        h8hVar.e = i + 1;
        m.c();
        sfh.o((sfh) m.b, i);
        String str = h8hVar.c;
        if (str != null) {
            m.c();
            sfh.y((sfh) m.b, str);
        }
        String str2 = h8hVar.h;
        if (str2 != null) {
            m.c();
            sfh.u((sfh) m.b, str2);
        }
        zeh l = cfh.l();
        l.c();
        cfh.n((cfh) l.b, e);
        l.c();
        cfh.m((cfh) l.b, this.a);
        m.c();
        sfh.r((sfh) m.b, (cfh) l.a());
        efh l2 = ffh.l();
        if (h8hVar.b != null) {
            zhh l3 = aih.l();
            String str3 = h8hVar.b;
            l3.c();
            aih.m((aih) l3.b, str3);
            l2.c();
            ffh.o((ffh) l2.b, (aih) l3.a());
        }
        l2.c();
        boolean z = false;
        ffh.p((ffh) l2.b, false);
        String str4 = h8hVar.f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e2) {
                Object[] objArr = {str4};
                lr6 lr6Var = d;
                Log.w(lr6Var.a, lr6Var.d("receiverSessionId %s is not valid for hash", objArr), e2);
                j = 0;
            }
            l2.c();
            ffh.q((ffh) l2.b, j);
        }
        int i2 = h8hVar.g;
        l2.c();
        ffh.t((ffh) l2.b, i2);
        if (h8hVar.a.c == 2) {
            z = true;
        }
        l2.c();
        ffh.u((ffh) l2.b, z);
        boolean z2 = h8hVar.i;
        l2.c();
        ffh.x((ffh) l2.b, z2);
        m.c();
        sfh.p((sfh) m.b, (ffh) l2.a());
        return m;
    }
}
