package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class ytf {
    public static ctd k;
    public static final utd l;
    public final String a;
    public final String b;
    public final ttf c;
    public final ssa d;
    public final Task e;
    public final Task f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        l = new utd(objArr);
    }

    public ytf(Context context, ssa ssaVar, ttf ttfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = tp2.a(context);
        this.d = ssaVar;
        this.c = ttfVar;
        iuf.S();
        this.g = "subject-segmentation";
        ui9.O();
        this.e = ui9.T(new fn7(this, (byte) 9));
        ui9.O();
        ssaVar.getClass();
        this.f = ui9.T(new ocf(ssaVar, (byte) 4));
        utd utdVar = l;
        if (utdVar.containsKey("subject-segmentation")) {
            i = tv3.d(context, (String) utdVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(wtf wtfVar, vkf vkfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(vkfVar, elapsedRealtime)) {
            return;
        }
        this.i.put(vkfVar, Long.valueOf(elapsedRealtime));
        c4c.c(1, new re1(this, wtfVar.zza(), vkfVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return i96.c.a(this.g);
    }

    public final boolean d(vkf vkfVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(vkfVar) == null || j - ((Long) hashMap.get(vkfVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
