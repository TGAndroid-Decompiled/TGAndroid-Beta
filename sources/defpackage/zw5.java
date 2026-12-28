package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
public final class zw5 {
    public volatile Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public zw5(int i, Bitmap bitmap) {
        dvh.h(bitmap);
        this.a = bitmap;
        this.b = bitmap.getWidth();
        this.c = bitmap.getHeight();
        boolean z = true;
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            z = false;
        }
        dvh.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z);
        this.d = i;
    }

    public static zw5 a(int i, Bitmap bitmap) {
        h3i a;
        String a2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        zw5 zw5Var = new zw5(i, bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (b4i.class) {
            a = b4i.a(new Object());
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        vnh vnhVar = vnh.INPUT_IMAGE_CONSTRUCTION;
        Task task = a.e;
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        HashMap hashMap = a.i;
        if (hashMap.get(vnhVar) != null && elapsedRealtime3 - ((Long) hashMap.get(vnhVar)).longValue() <= 30000) {
            return zw5Var;
        }
        hashMap.put(vnhVar, Long.valueOf(elapsedRealtime3));
        ?? obj = new Object();
        obj.c = olh.BITMAP;
        obj.b = pmh.BITMAP;
        obj.d = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        obj.f = Integer.valueOf(height & Integer.MAX_VALUE);
        obj.e = Integer.valueOf(width & Integer.MAX_VALUE);
        obj.a = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
        obj.h = Integer.valueOf(i & Integer.MAX_VALUE);
        ymh ymhVar = new ymh(obj);
        y7g y7gVar = new y7g((byte) 19);
        y7gVar.d = ymhVar;
        ?? obj2 = new Object();
        obj2.b = new Object();
        obj2.a = y7gVar;
        k4i.k();
        if (task.isSuccessful()) {
            a2 = (String) task.getResult();
        } else {
            a2 = q96.c.a(a.g);
        }
        fhg.a(1, new vz1(a, obj2, a2));
        return zw5Var;
    }
}
