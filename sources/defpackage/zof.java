package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class zof {
    public static final mf6 n = new mf6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final bx2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final tde f;
    public final String g;
    public final long h;
    public final long i;
    public od1 j;
    public String k;
    public String l;
    public String m;

    public zof(tde tdeVar, String str) {
        w6f w6fVar = w6f.F;
        bx2 bx2Var = new bx2((byte) 2);
        bx2Var.c = w6fVar;
        this.a = bx2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = tdeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(od1 od1Var) {
        if (od1Var == null) {
            b(2);
            return;
        }
        vye.e("Must be called from the main thread.");
        CastDevice castDevice = od1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = od1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            od1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        qdd qddVar = (qdd) map.get(valueOf);
        if (qddVar == null) {
            qdd qddVar2 = new qdd(new d00(i));
            qddVar2.c = this.h;
            map.put(valueOf, qddVar2);
            return;
        }
        qddVar.d.incrementAndGet();
        qddVar.b = System.currentTimeMillis();
    }
}
