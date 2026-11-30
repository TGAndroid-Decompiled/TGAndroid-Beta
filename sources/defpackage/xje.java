package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class xje extends vj6 {
    public boolean d = true;
    public final y4f e;
    public final djd f;
    public final nbf g;
    public final n5f h;

    public xje(kn5 kn5Var, djd djdVar, nbf nbfVar) {
        vye.i(kn5Var, "ImageLabelerOptions can not be null");
        this.f = djdVar;
        this.g = nbfVar;
        dcd dcdVar = new dcd();
        dcdVar.b = Float.valueOf(kn5Var.a);
        this.e = new y4f(dcdVar);
        this.h = new n5f(rh7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void b() {
        this.f.zzb();
        nbf nbfVar = this.g;
        ?? obj = new Object();
        obj.c = h0f.TYPE_THIN;
        qkc qkcVar = new qkc((byte) 17, false);
        qkcVar.b = this.e;
        sjd sjdVar = dkd.f;
        Object[] objArr = {m0f.NO_ERROR};
        g8f.a(1, objArr);
        qkcVar.c = new vmd(1, objArr);
        obj.d = new p4f(qkcVar);
        mqb.c(1, new fd1(nbfVar, new qx((ep) obj, 0), s0f.ON_DEVICE_IMAGE_LABEL_LOAD, nbfVar.b(), (byte) 3));
    }

    @Override
    public final synchronized void c() {
        this.f.zzc();
        this.d = true;
        nbf nbfVar = this.g;
        ?? obj = new Object();
        obj.c = h0f.TYPE_THIN;
        mqb.c(1, new fd1(nbfVar, new qx((ep) obj, 0), s0f.ON_DEVICE_IMAGE_LABEL_CLOSE, nbfVar.b(), (byte) 3));
    }

    @Override
    public final Object e(ir5 ir5Var) {
        m0f m0fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(ir5Var);
                f(m0f.NO_ERROR, ir5Var, elapsedRealtime);
                this.d = false;
            } catch (sh7 e) {
                if (e.a == 14) {
                    m0fVar = m0f.MODEL_NOT_DOWNLOADED;
                } else {
                    m0fVar = m0f.UNKNOWN_ERROR;
                }
                f(m0fVar, ir5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void f(m0f m0fVar, ir5 ir5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        nbf nbfVar = this.g;
        s0f s0fVar = s0f.ON_DEVICE_IMAGE_LABEL_DETECT;
        nbfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (nbfVar.c(s0fVar, elapsedRealtime2)) {
            nbfVar.i.put(s0fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = h0f.TYPE_THIN;
            ewd ewdVar = new ewd((byte) 8);
            jm2 jm2Var = new jm2((byte) 20, false);
            jm2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            jm2Var.c = m0fVar;
            jm2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            jm2Var.e = bool;
            jm2Var.f = bool;
            ewdVar.b = new zye(jm2Var);
            Bitmap bitmap = ir5Var.a;
            vye.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            z9b z9bVar = new z9b((byte) 18, false);
            z9bVar.b = xxe.BITMAP;
            z9bVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            ewdVar.d = new hye(z9bVar);
            ewdVar.c = this.e;
            obj.e = new e4f(ewdVar);
            mqb.c(1, new fd1(nbfVar, new qx((ep) obj, 0), s0fVar, nbfVar.b(), (byte) 3));
        }
        ewd ewdVar2 = new ewd((byte) 1);
        ewdVar2.d = this.e;
        ewdVar2.b = m0fVar;
        ewdVar2.c = Boolean.valueOf(this.d);
        mqb.c(1, new hbf(this.g, new pwd(ewdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        n5f n5fVar = this.h;
        short s = m0fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (n5fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (n5fVar.b.get() != -1 && elapsedRealtime3 - n5fVar.b.get() <= 1800000) {
                return;
            }
            n5fVar.a.i(new xmb(0, Arrays.asList(new jh7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2(n5fVar, elapsedRealtime3, (byte) 11));
        }
    }
}
