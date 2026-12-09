package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wx6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public wx6(TLObject tLObject, xi7 xi7Var, paa paaVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = xi7Var;
        this.b = paaVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        xd6 xd6Var = (xd6) this.d;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new bz(xd6Var, (byte) 7));
            }
            synchronized (s50.s) {
                int i = s50.u - 1;
                s50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = s50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    s50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new bz(xd6Var, (byte) 7));
            }
            synchronized (s50.s) {
                int i2 = s50.u - 1;
                s50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = s50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    s50.t = null;
                }
                throw th;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx6.run():void");
    }

    public wx6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public wx6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public wx6(TLRPC.TL_error tL_error, glc glcVar, glc glcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = glcVar;
        this.d = glcVar2;
    }
}
