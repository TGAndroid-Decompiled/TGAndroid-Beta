package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class xpe extends mo6 {
    public boolean d;
    public final yaf e;
    public final fpd f;
    public final ohf h;
    public final obf n;

    public xpe(xr5 xr5Var, fpd fpdVar, ohf ohfVar) {
        super((byte) 1);
        this.d = true;
        f5f.i(xr5Var, "ImageLabelerOptions can not be null");
        this.f = fpdVar;
        this.h = ohfVar;
        ?? obj = new Object();
        obj.a = Float.valueOf(xr5Var.a);
        this.e = new yaf(obj);
        this.n = new obf(zl7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        ohf ohfVar = this.h;
        ?? obj = new Object();
        obj.c = g6f.TYPE_THIN;
        qec qecVar = new qec((byte) 19, false);
        qecVar.b = this.e;
        upd updVar = fqd.f;
        Object[] objArr = {l6f.NO_ERROR};
        mef.a(1, objArr);
        qecVar.c = new ysd(1, objArr);
        obj.d = new oaf(qecVar);
        gwb.c(1, new ne1(ohfVar, new ny((dq) obj, 0), r6f.ON_DEVICE_IMAGE_LABEL_LOAD, ohfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        ohf ohfVar = this.h;
        ?? obj = new Object();
        obj.c = g6f.TYPE_THIN;
        gwb.c(1, new ne1(ohfVar, new ny((dq) obj, 0), r6f.ON_DEVICE_IMAGE_LABEL_CLOSE, ohfVar.b(), (byte) 4));
    }

    @Override
    public final Object h(vv5 vv5Var) {
        l6f l6fVar;
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(vv5Var);
                i(l6f.NO_ERROR, vv5Var, elapsedRealtime);
                this.d = false;
            } catch (am7 e) {
                if (e.a == 14) {
                    l6fVar = l6f.MODEL_NOT_DOWNLOADED;
                } else {
                    l6fVar = l6f.UNKNOWN_ERROR;
                }
                i(l6fVar, vv5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(l6f l6fVar, vv5 vv5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ohf ohfVar = this.h;
        r6f r6fVar = r6f.ON_DEVICE_IMAGE_LABEL_DETECT;
        ohfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (ohfVar.c(r6fVar, elapsedRealtime2)) {
            ohfVar.i.put(r6fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = g6f.TYPE_THIN;
            r0e r0eVar = new r0e((byte) 10);
            ao2 ao2Var = new ao2((byte) 20, false);
            ao2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ao2Var.c = l6fVar;
            ao2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            ao2Var.e = bool;
            ao2Var.f = bool;
            r0eVar.b = new y4f(ao2Var);
            Bitmap bitmap = vv5Var.a;
            f5f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            sxa sxaVar = new sxa((byte) 18, false);
            sxaVar.b = w3f.BITMAP;
            sxaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            r0eVar.d = new g4f(sxaVar);
            r0eVar.c = this.e;
            obj.e = new daf(r0eVar);
            gwb.c(1, new ne1(ohfVar, new ny((dq) obj, 0), r6fVar, ohfVar.b(), (byte) 4));
        }
        r0e r0eVar2 = new r0e((byte) 3);
        r0eVar2.d = this.e;
        r0eVar2.b = l6fVar;
        r0eVar2.c = Boolean.valueOf(this.d);
        gwb.c(1, new ihf(this.h, new r2e(r0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        obf obfVar = this.n;
        short s = l6fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (obfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (obfVar.b.get() != -1 && elapsedRealtime3 - obfVar.b.get() <= 1800000) {
                return;
            }
            obfVar.a.i(new rsb(0, Arrays.asList(new rl7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(obfVar, elapsedRealtime3, (byte) 11));
        }
    }
}
