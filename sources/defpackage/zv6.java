package defpackage;

import android.media.AudioTrack;
import android.os.Handler;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zv6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public zv6(TLObject tLObject, yg7 yg7Var, b8a b8aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = yg7Var;
        this.b = b8aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        bc6 bc6Var = (bc6) this.d;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new e00(bc6Var, (byte) 5));
            }
            synchronized (h50.s) {
                int i = h50.u - 1;
                h50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = h50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    h50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new e00(bc6Var, (byte) 5));
            }
            synchronized (h50.s) {
                int i2 = h50.u - 1;
                h50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = h50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    h50.t = null;
                }
                throw th;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv6.run():void");
    }

    public zv6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public zv6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public zv6(TLRPC.TL_error tL_error, pic picVar, pic picVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = picVar;
        this.d = picVar2;
    }
}
