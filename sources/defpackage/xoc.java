package defpackage;

import android.graphics.SurfaceTexture;
public final class xoc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final yoc c;

    public xoc(yoc yocVar, boolean z) {
        this.c = yocVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xoc.run():void");
    }
}
