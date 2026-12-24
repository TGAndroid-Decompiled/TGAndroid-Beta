package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class y4f extends dw6 {
    public boolean d;
    public final xpf e;
    public final g4e f;
    public final nwf h;
    public final nqf n;

    public y4f(zy5 zy5Var, g4e g4eVar, nwf nwfVar) {
        super((byte) 1);
        this.d = true;
        zkf.i(zy5Var, "ImageLabelerOptions can not be null");
        this.f = g4eVar;
        this.h = nwfVar;
        hee heeVar = new hee((byte) 6);
        heeVar.b = Float.valueOf(zy5Var.a);
        this.e = new xpf(heeVar);
        this.n = new nqf(fu7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void h() {
        this.f.zzb();
        nwf nwfVar = this.h;
        ?? obj = new Object();
        obj.c = hlf.TYPE_THIN;
        s8b s8bVar = new s8b((byte) 24, false);
        s8bVar.b = this.e;
        v4e v4eVar = e5e.f;
        Object[] objArr = {mlf.NO_ERROR};
        auf.a(1, objArr);
        s8bVar.c = new y7e(1, objArr);
        obj.d = new opf(s8bVar);
        ide.a(1, new ig1(nwfVar, new tz((fr) obj, 0), slf.ON_DEVICE_IMAGE_LABEL_LOAD, nwfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        nwf nwfVar = this.h;
        ?? obj = new Object();
        obj.c = hlf.TYPE_THIN;
        ide.a(1, new ig1(nwfVar, new tz((fr) obj, 0), slf.ON_DEVICE_IMAGE_LABEL_CLOSE, nwfVar.b(), (byte) 4));
    }

    @Override
    public final Object u(x26 x26Var) {
        mlf mlfVar;
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(x26Var);
                v(mlf.NO_ERROR, x26Var, elapsedRealtime);
                this.d = false;
            } catch (gu7 e2) {
                if (e2.a == 14) {
                    mlfVar = mlf.MODEL_NOT_DOWNLOADED;
                } else {
                    mlfVar = mlf.UNKNOWN_ERROR;
                }
                v(mlfVar, x26Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(mlf mlfVar, x26 x26Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        nwf nwfVar = this.h;
        slf slfVar = slf.ON_DEVICE_IMAGE_LABEL_DETECT;
        nwfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (nwfVar.c(slfVar, elapsedRealtime2)) {
            nwfVar.i.put(slfVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = hlf.TYPE_THIN;
            g5e g5eVar = new g5e((byte) 15);
            rq2 rq2Var = new rq2((byte) 22, false);
            rq2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            rq2Var.c = mlfVar;
            rq2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            rq2Var.e = bool;
            rq2Var.f = bool;
            g5eVar.b = new zjf(rq2Var);
            Bitmap bitmap = x26Var.a;
            zkf.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            e6b e6bVar = new e6b((byte) 19, false);
            e6bVar.b = xif.BITMAP;
            e6bVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            g5eVar.d = new hjf(e6bVar);
            g5eVar.c = this.e;
            obj.e = new dpf(g5eVar);
            ide.a(1, new ig1(nwfVar, new tz((fr) obj, 0), slfVar, nwfVar.b(), (byte) 4));
        }
        g5e g5eVar2 = new g5e((byte) 8);
        g5eVar2.d = this.e;
        g5eVar2.b = mlfVar;
        g5eVar2.c = Boolean.valueOf(this.d);
        ide.a(1, new hwf(this.h, new she(g5eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        nqf nqfVar = this.n;
        short s = mlfVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (nqfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (nqfVar.b.get() != -1 && elapsedRealtime3 - nqfVar.b.get() <= 1800000) {
                return;
            }
            nqfVar.a.i(new q4c(0, Arrays.asList(new xt7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new pl2(nqfVar, elapsedRealtime3, (byte) 14));
        }
    }
}
