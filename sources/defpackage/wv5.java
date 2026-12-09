package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class wv5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public wv5(int i, Bitmap bitmap) {
        o5f.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        o5f.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static wv5 a(int i, Bitmap bitmap) {
        bff a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        wv5 wv5Var = new wv5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (wff.class) {
            a = wff.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        qze qzeVar = qze.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(qzeVar) != null && elapsedRealtime3 - ((Long) hashMap.get(qzeVar)).longValue() <= 30000) {
            return wv5Var;
        }
        hashMap.put(qzeVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = ixe.BITMAP;
        obj.b = kye.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        tye tyeVar = new tye(obj);
        z0e z0eVar = new z0e((byte) 8);
        z0eVar.d = tyeVar;
        vec vecVar = new vec(z0eVar);
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = o86.c.a(a.g);
        }
        kwb.c(1, new f02(a, vecVar, a2));
        return wv5Var;
    }
}
