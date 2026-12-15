package defpackage;

import android.graphics.SurfaceTexture;
public final class ztc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final auc c;

    public ztc(auc aucVar, boolean z) {
        this.c = aucVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ztc.run():void");
    }
}
