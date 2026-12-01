package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class zof {
    public static eod k;
    public static final wod l;
    public final String a;
    public final String b;
    public final uof c;
    public final koa d;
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
        l = new wod(objArr);
    }

    public zof(Context context, koa koaVar, uof uofVar) {
        int i;
        this.a = context.getPackageName();
        this.b = ko2.a(context);
        this.d = koaVar;
        this.c = uofVar;
        jpf.T();
        this.g = "subject-segmentation";
        yl6.I0();
        this.e = yl6.O0(new fk7(this, (byte) 9));
        yl6.I0();
        koaVar.getClass();
        this.f = yl6.O0(new q7f(koaVar, (byte) 4));
        wod wodVar = l;
        if (wodVar.containsKey("subject-segmentation")) {
            i = eu3.d(context, (String) wodVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(xof xofVar, xff xffVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(xffVar, elapsedRealtime)) {
            return;
        }
        this.i.put(xffVar, Long.valueOf(elapsedRealtime));
        nsb.c(1, new rd1(this, xofVar.zza(), xffVar, c(), (byte) 5));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return y56.c.a(this.g);
    }

    public final boolean d(xff xffVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(xffVar) == null || j - ((Long) hashMap.get(xffVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
