package defpackage;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class xnf {
    public static and k;
    public static final snd l;
    public final String a;
    public final String b;
    public final snf c;
    public final ena d;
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
        l = new snd(objArr);
    }

    public xnf(Context context, ena enaVar, snf snfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = sn2.a(context);
        this.d = enaVar;
        this.c = snfVar;
        hof.R();
        this.g = "subject-segmentation";
        al6.u();
        this.e = al6.F(new ej7(this, (byte) 9));
        al6.u();
        enaVar.getClass();
        this.f = al6.F(new o6f(enaVar, (byte) 4));
        snd sndVar = l;
        if (sndVar.containsKey("subject-segmentation")) {
            i = jt3.d(context, (String) sndVar.get("subject-segmentation"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(vnf vnfVar, vef vefVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!d(vefVar, elapsedRealtime)) {
            return;
        }
        this.i.put(vefVar, Long.valueOf(elapsedRealtime));
        irb.c(1, new fd1(this, vnfVar.zza(), vefVar, c(), (byte) 4));
    }

    public final String c() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return a56.c.a(this.g);
    }

    public final boolean d(vef vefVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(vefVar) == null || j - ((Long) hashMap.get(vefVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
