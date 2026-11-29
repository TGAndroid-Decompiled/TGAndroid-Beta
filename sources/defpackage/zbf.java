package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
public final class zbf {
    public static hnd k;
    public static final god l;
    public final String a;
    public final String b;
    public final nbf c;
    public final fma d;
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
        l = new god(objArr);
    }

    public zbf(Context context, fma fmaVar, nbf nbfVar) {
        int i;
        this.a = context.getPackageName();
        this.b = oo2.a(context);
        this.d = fmaVar;
        this.c = nbfVar;
        odf.D0();
        this.g = "play-services-mlkit-image-labeling";
        rk6.q();
        this.e = rk6.F(new xi7(this, (byte) 7));
        rk6.q();
        fmaVar.getClass();
        this.f = rk6.F(new i5f(fmaVar, (byte) 2));
        god godVar = l;
        if (godVar.containsKey("play-services-mlkit-image-labeling")) {
            i = eu3.d(context, (String) godVar.get("play-services-mlkit-image-labeling"), false);
        } else {
            i = -1;
        }
        this.h = i;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final String b() {
        Task task = this.e;
        if (task.isSuccessful()) {
            return (String) task.getResult();
        }
        return s46.c.a(this.g);
    }

    public final boolean c(e1f e1fVar, long j) {
        HashMap hashMap = this.i;
        if (hashMap.get(e1fVar) == null || j - ((Long) hashMap.get(e1fVar)).longValue() > 30000) {
            return true;
        }
        return false;
    }
}
