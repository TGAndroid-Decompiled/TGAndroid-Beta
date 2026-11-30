package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;
public final class zt5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public zt5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                bu5 bu5Var = (bu5) this.b;
                if (bu5Var.J == null && surfaceTexture != null) {
                    bu5Var.J = new au5(bu5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    bu5Var.J.postRunnable(new ub5(this, (byte) 16));
                    au5 au5Var = bu5Var.J;
                    au5Var.postRunnable(au5Var.x);
                    return;
                }
                return;
            case 1:
                uh8 uh8Var = (uh8) this.b;
                EglRenderer eglRenderer = uh8Var.a;
                if (!uh8Var.c && uh8Var.b != surfaceTexture) {
                    uh8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                gr9 gr9Var = (gr9) this.b;
                kr9 kr9Var = gr9Var.j;
                kr9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = gr9Var.n;
                if (gr9Var.U && handler != null && gr9Var.c.isAvailable()) {
                    handler.post(new vq9(gr9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                gta gtaVar = (gta) this.b;
                if (gtaVar.f == null) {
                    fta ftaVar = new fta(gtaVar, surfaceTexture, i, i2, new eta(gtaVar, (byte) 1));
                    gtaVar.f = ftaVar;
                    ftaVar.start();
                    return;
                }
                return;
            case 4:
                ((zqb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final frb frbVar = (frb) this.b;
                ArrayList arrayList = frbVar.c;
                drb drbVar = frbVar.a;
                if (drbVar != null) {
                    drbVar.g();
                    frbVar.a = null;
                }
                drb drbVar2 = new drb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        frb frbVar2 = frbVar;
                        switch (b) {
                            case 0:
                                frbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = frb.f;
                                Runnable runnable = frbVar2.d;
                                if (runnable != null) {
                                    frbVar2.e = true;
                                    frbVar2.d = null;
                                    frb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        frb frbVar2 = frbVar;
                        switch (b) {
                            case 0:
                                frbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = frb.f;
                                Runnable runnable = frbVar2.d;
                                if (runnable != null) {
                                    frbVar2.e = true;
                                    frbVar2.d = null;
                                    frb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                frbVar.a = drbVar2;
                drbVar2.a = o34.l(frbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        erb erbVar = (erb) arrayList.get(i3);
                        Bitmap bitmap = erbVar.e;
                        if (bitmap != null) {
                            frbVar.a.c(erbVar.f, bitmap, erbVar.c, erbVar.d);
                        } else {
                            ArrayList arrayList2 = erbVar.b;
                            drb drbVar3 = frbVar.a;
                            if (arrayList2 != null) {
                                drbVar3.d(arrayList2, erbVar.d);
                            } else {
                                drbVar3.b(erbVar.g, erbVar.a, erbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(frbVar.b);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                bu5 bu5Var = (bu5) this.b;
                au5 au5Var = bu5Var.J;
                if (au5Var != null) {
                    au5Var.postRunnable(new ub5(au5Var, (byte) 18));
                    bu5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                kr9 kr9Var = ((gr9) this.b).j;
                kr9Var.b("preview surface destroyed: active=" + ((gr9) this.b).U);
                if (((gr9) this.b).U) {
                    ((gr9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                fta ftaVar = ((gta) this.b).f;
                if (ftaVar != null) {
                    ftaVar.a = false;
                    ((gta) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((zqb) this.b).c.f(null, true);
                return false;
            case 5:
                frb frbVar = (frb) this.b;
                drb drbVar = frbVar.a;
                if (drbVar != null) {
                    drbVar.g();
                    frbVar.a = null;
                }
                Runnable runnable = frbVar.d;
                if (runnable != null) {
                    frbVar.d = null;
                    frb.b(runnable);
                }
                return false;
            default:
                w2d w2dVar = (w2d) this.b;
                TextureView textureView = w2dVar.d;
                if (!w2dVar.T) {
                    return true;
                }
                if (w2dVar.a0) {
                    w2dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                w2dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((bu5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                uh8 uh8Var = (uh8) this.b;
                if (i > 0 && i2 > 0) {
                    uh8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                gr9 gr9Var = (gr9) this.b;
                kr9 kr9Var = gr9Var.j;
                kr9Var.b("preview surface size changed: view=" + i + "x" + i2);
                gr9Var.a0();
                return;
            case 3:
                fta ftaVar = ((gta) this.b).f;
                if (ftaVar != null) {
                    synchronized (ftaVar.e) {
                        ftaVar.f = true;
                        ftaVar.h = i;
                        ftaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                drb drbVar = ((frb) this.b).a;
                if (drbVar != null && (handler = drbVar.getHandler()) != null && drbVar.b.get()) {
                    handler.sendMessage(handler.obtainMessage(1, i, i2));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        long j;
        long j2;
        long j3;
        float f;
        Object valueOf;
        String str;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                if (((gr9) this.b).X) {
                    ((gr9) this.b).X = false;
                    kr9 kr9Var = ((gr9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((gr9) this.b).k0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(gr9.x(((gr9) this.b).F0));
                    kr9Var.b(sb.toString());
                    at9 at9Var = (at9) ((gr9) this.b).k.b;
                    Handler handler = at9Var.i;
                    bj4 bj4Var = at9Var.d;
                    Objects.requireNonNull(bj4Var);
                    handler.post(new j99(bj4Var, (byte) 18));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                gr9 gr9Var = (gr9) this.b;
                if (gr9Var.G0 == 0) {
                    gr9Var.G0 = elapsedRealtimeNanos;
                    kr9 kr9Var2 = gr9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((gr9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((gr9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    xs5 xs5Var = ((gr9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(xs5Var.getWidth(), xs5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((gr9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((gr9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((gr9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((gr9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((gr9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((gr9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    kr9Var2.b(sb2.toString());
                }
                gr9 gr9Var2 = (gr9) this.b;
                long j4 = gr9Var2.I0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    gr9Var2.K0++;
                    gr9Var2.L0 += j5;
                    j2 = 1;
                    double d = j5;
                    gr9Var2.M0 = (d * d) + gr9Var2.M0;
                    long j6 = gr9Var2.N0;
                    if (j6 == 0 || j5 < j6) {
                        gr9Var2.N0 = j5;
                    }
                    gr9Var2.O0 = Math.max(gr9Var2.O0, j5);
                    if (j5 > 50000000) {
                        gr9Var2.P0++;
                    }
                    if (j5 > 100000000) {
                        gr9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                gr9 gr9Var3 = (gr9) this.b;
                gr9Var3.I0 = elapsedRealtimeNanos;
                long j7 = gr9Var3.J0;
                if (timestamp > j7) {
                    if (gr9Var3.S0 == j) {
                        gr9Var3.S0 = timestamp;
                    }
                    gr9Var3.T0 = timestamp;
                    gr9Var3.R0 += j2;
                } else if (j7 != j) {
                    gr9Var3.U0 += j2;
                }
                gr9Var3.J0 = timestamp;
                gr9Var3.H0 += j2;
                if (elapsedRealtimeNanos - gr9Var3.G0 >= 5000000000L) {
                    xs5 xs5Var2 = gr9Var3.c;
                    long j8 = gr9Var3.T0 - gr9Var3.S0;
                    if (j8 > j) {
                        long j9 = gr9Var3.R0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            gr9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) gr9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + gr9.d(gr9Var3.L0, gr9Var3.K0) + ", min=" + (((float) gr9Var3.N0) / 1000000.0f) + ", max=" + (((float) gr9Var3.O0) / 1000000.0f) + ", jitter=" + gr9.U(gr9Var3.M0, gr9Var3.L0, gr9Var3.K0) + "}, gaps={over50ms=" + gr9Var3.P0 + ", over100ms=" + gr9Var3.Q0 + "}, nonMonotonicTimestamps=" + gr9Var3.U0 + ", viewState={shown=" + xs5Var2.isShown() + ", alpha=" + xs5Var2.getAlpha() + ", windowVisibility=" + xs5Var2.getWindowVisibility() + "}");
                            gr9Var3.O();
                            gr9Var3.G0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    gr9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) gr9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + gr9.d(gr9Var3.L0, gr9Var3.K0) + ", min=" + (((float) gr9Var3.N0) / 1000000.0f) + ", max=" + (((float) gr9Var3.O0) / 1000000.0f) + ", jitter=" + gr9.U(gr9Var3.M0, gr9Var3.L0, gr9Var3.K0) + "}, gaps={over50ms=" + gr9Var3.P0 + ", over100ms=" + gr9Var3.Q0 + "}, nonMonotonicTimestamps=" + gr9Var3.U0 + ", viewState={shown=" + xs5Var2.isShown() + ", alpha=" + xs5Var2.getAlpha() + ", windowVisibility=" + xs5Var2.getWindowVisibility() + "}");
                    gr9Var3.O();
                    gr9Var3.G0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                w2d w2dVar = (w2d) this.b;
                if (w2dVar.r == 1) {
                    w2dVar.n.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 13));
                    w2dVar.n.invalidate();
                    return;
                }
                return;
        }
    }

    private final void d(SurfaceTexture surfaceTexture) {
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
