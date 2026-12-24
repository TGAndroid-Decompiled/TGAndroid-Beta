package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class y9g {
    public static final sr6 n = new sr6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final q13 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final vye f;
    public final String g;
    public final long h;
    public final long i;
    public rg1 j;
    public String k;
    public String l;
    public String m;

    public y9g(vye vyeVar, String str) {
        cyf cyfVar = cyf.I;
        q13 q13Var = new q13((byte) 2);
        q13Var.c = cyfVar;
        this.a = q13Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = vyeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(rg1 rg1Var) {
        if (rg1Var == null) {
            b(2);
            return;
        }
        zkf.e("Must be called from the main thread.");
        CastDevice castDevice = rg1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = rg1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            rg1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        xyd xydVar = (xyd) map.get(valueOf);
        if (xydVar == null) {
            xyd xydVar2 = new xyd(new q20(i));
            xydVar2.c = this.h;
            map.put(valueOf, xydVar2);
            return;
        }
        xydVar.d.incrementAndGet();
        xydVar.b = System.currentTimeMillis();
    }
}
