package defpackage;

import android.graphics.SurfaceTexture;
public final class yrc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final zrc c;

    public yrc(zrc zrcVar, boolean z) {
        this.c = zrcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yrc.run():void");
    }
}
