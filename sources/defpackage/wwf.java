package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wwf implements ax7 {
    public static final ks3 e = new ks3("wallpaperMaskQueue", true);
    public static final wwf[] f = new wwf[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public wwf(int i) {
        this.a = i;
    }

    public static String b(m4d m4dVar) {
        if (!TextUtils.isEmpty(m4dVar.slug)) {
            return m4dVar.slug;
        }
        return "id" + m4dVar.id;
    }

    public final void a(vwf vwfVar, kwf kwfVar) {
        ep5 ep5Var = vwfVar.a;
        ArrayList arrayList = vwfVar.d;
        String a = ep5Var.a();
        HashMap hashMap = this.d;
        if (kwfVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ubf) arrayList.get(i)).a(kwfVar);
        }
    }

    public final void c(vwf vwfVar) {
        int i = this.a;
        pg4.I(i);
        File M = pg4.M(vwfVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new def(this, vwfVar, M, (byte) 22));
            return;
        }
        String t = pg4.t(null, vwfVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            ex7.f(i).a(this, ex7.a2);
            ex7.f(i).a(this, ex7.b2);
        }
        hashMap.put(t, vwfVar);
        pg4 I = pg4.I(i);
        au5 b = au5.b(vwfVar.e);
        Object obj = vwfVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, ubf ubfVar) {
        ep5 c = ep5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            ubfVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        vwf vwfVar = (vwf) hashMap.get(a);
        if (vwfVar != null) {
            vwfVar.d.add(ubfVar);
            return;
        }
        vwf vwfVar2 = new vwf(c, str);
        if (z) {
            str2 = str;
        }
        vwfVar2.c = str2;
        vwfVar2.e = document;
        vwfVar2.f = obj;
        vwfVar2.d.add(ubfVar);
        hashMap.put(a, vwfVar2);
        e.postRunnable(new tmf(this, str, c, vwfVar2, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.b2;
        int i4 = ex7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            vwf vwfVar = (vwf) hashMap.remove((String) objArr[0]);
            if (vwfVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                ex7.f(i2).n(this, i4);
                ex7.f(i2).n(this, i3);
            }
            if (i == i4) {
                pg4.I(i2);
                e.postRunnable(new def(this, vwfVar, pg4.M(vwfVar.e, null, true, true), (byte) 22));
                return;
            }
            e(vwfVar);
        }
    }

    public final void e(vwf vwfVar) {
        String str;
        boolean z = vwfVar.g;
        String str2 = vwfVar.b;
        if (!z && str2.equals(vwfVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                vwfVar.g = true;
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.slug = str2;
                tLMethod.wallpaper = tLObject;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new jmf(this, vwfVar, (byte) 3));
                return;
            }
        }
        a(vwfVar, null);
    }
}
