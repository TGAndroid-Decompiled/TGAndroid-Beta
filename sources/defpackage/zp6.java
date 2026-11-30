package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class zp6 implements hjc {
    public final byte a;
    public final int b;
    public final a77 c;
    public final MediaController d;

    public zp6(MediaController mediaController, int i, a77 a77Var, byte b) {
        this.a = b;
        this.d = mediaController;
        this.b = i;
        this.c = a77Var;
    }

    @Override
    public final void onError(jjc jjcVar, Exception exc) {
        switch (this.a) {
            case 0:
                return;
            default:
                ed4.g(exc, true);
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                return;
            default:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                MediaController mediaController = this.d;
                mediaController.E();
                ix ixVar = mediaController.M0;
                if (ixVar != null && !ixVar.d) {
                    mediaController.N0 = true;
                    ixVar.setDrawingReady(true);
                    mediaController.O0.setTag(1);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSeekFinished(uj ujVar) {
        byte b = this.a;
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
        byte b = this.a;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                MediaController mediaController = this.d;
                ArrayList arrayList = mediaController.S0;
                if (i2 == mediaController.n0) {
                    a77 a77Var = this.c;
                    if (i != 4 && ((i != 1 && i != 2) || !z || a77Var.b0 < 0.999f)) {
                        jjc jjcVar = mediaController.j0;
                        if (jjcVar != null && mediaController.u0 != 0.0f && (i == 3 || i == 1)) {
                            mediaController.j0.p0((int) (((float) jjcVar.U()) * mediaController.u0), false);
                            mediaController.u0 = 0.0f;
                        }
                    } else {
                        a77Var.b0 = 1.0f;
                        lq7.f(a77Var.K1).k(149, Integer.valueOf(a77Var.e1()), 0);
                        if (!mediaController.d0()) {
                            if (!arrayList.isEmpty() && (arrayList.size() > 1 || !a77.Q4(a77Var.k))) {
                                mediaController.X(true);
                            } else {
                                mediaController.m(true, mediaController.D(), a77.Q4(a77Var.k), false);
                            }
                        }
                    }
                    if (mediaController.j0 != null && go.w()) {
                        mediaController.j0.s0(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                MediaController mediaController2 = this.d;
                if (i2 == mediaController2.n0) {
                    mediaController2.L0(this.c, null, true, z, i);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                return false;
            default:
                if (this.d.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
                    return false;
                }
                PhotoViewer.r0().T2 = surfaceTexture;
                return true;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        switch (this.a) {
            case 0:
                return;
            default:
                if (i2 == 0) {
                    f2 = 1.0f;
                } else {
                    f2 = (i * f) / i2;
                }
                MediaController mediaController = this.d;
                mediaController.P0 = f2;
                ix ixVar = mediaController.M0;
                if (ixVar != null) {
                    ixVar.a(f2, 0);
                    return;
                }
                return;
        }
    }

    private final void b() {
    }

    private final void c(uj ujVar) {
    }

    private final void d(uj ujVar) {
    }

    private final void e(uj ujVar) {
    }

    private final void f(uj ujVar) {
    }

    private final void g(uj ujVar) {
    }

    private final void h(uj ujVar) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void j(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void onRenderedFirstFrame(uj ujVar) {
        byte b = this.a;
    }

    private final void a(jjc jjcVar, Exception exc) {
    }

    private final void k(int i, int i2, float f, int i3) {
    }
}
