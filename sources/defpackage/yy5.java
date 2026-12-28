package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.voip.VoIPService;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;
public final class yy5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public yy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                az5 az5Var = (az5) this.b;
                if (az5Var.M == null && surfaceTexture != null) {
                    az5Var.M = new zy5(az5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    az5Var.M.postRunnable(new xy5(this, (byte) 0));
                    zy5 zy5Var = az5Var.M;
                    zy5Var.postRunnable(zy5Var.x);
                    return;
                }
                return;
            case 1:
                vm8 vm8Var = (vm8) this.b;
                EglRenderer eglRenderer = vm8Var.a;
                if (!vm8Var.c && vm8Var.b != surfaceTexture) {
                    vm8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                ov9 ov9Var = (ov9) this.b;
                rv9 rv9Var = ov9Var.j;
                rv9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = ov9Var.n;
                if (ov9Var.V && handler != null && ov9Var.c.isAvailable()) {
                    handler.post(new cv9(ov9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                kz9 kz9Var = (kz9) this.b;
                kz9Var.u0 = new Surface(surfaceTexture);
                kz9Var.v();
                return;
            case 4:
                oxa oxaVar = (oxa) this.b;
                if (oxaVar.f == null) {
                    nxa nxaVar = new nxa(oxaVar, surfaceTexture, i, i2, new mxa(oxaVar, (byte) 1));
                    oxaVar.f = nxaVar;
                    nxaVar.start();
                    return;
                }
                return;
            case 5:
                ((die) this.b).c.a(surfaceTexture, true);
                return;
            case 6:
                final jie jieVar = (jie) this.b;
                ArrayList arrayList = jieVar.c;
                hie hieVar = jieVar.a;
                if (hieVar != null) {
                    hieVar.g();
                    jieVar.a = null;
                }
                hie hieVar2 = new hie(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jie jieVar2 = jieVar;
                        switch (b) {
                            case 0:
                                jieVar2.invalidate();
                                return;
                            default:
                                Boolean bool = jie.f;
                                Runnable runnable = jieVar2.d;
                                if (runnable != null) {
                                    jieVar2.e = true;
                                    jieVar2.d = null;
                                    jie.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jie jieVar2 = jieVar;
                        switch (b) {
                            case 0:
                                jieVar2.invalidate();
                                return;
                            default:
                                Boolean bool = jie.f;
                                Runnable runnable = jieVar2.d;
                                if (runnable != null) {
                                    jieVar2.e = true;
                                    jieVar2.d = null;
                                    jie.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                jieVar.a = hieVar2;
                hieVar2.a = h64.m(jieVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        iie iieVar = (iie) arrayList.get(i3);
                        Bitmap bitmap = iieVar.e;
                        if (bitmap != null) {
                            jieVar.a.c(iieVar.f, bitmap, iieVar.c, iieVar.d);
                        } else {
                            ArrayList arrayList2 = iieVar.b;
                            hie hieVar3 = jieVar.a;
                            if (arrayList2 != null) {
                                hieVar3.d(arrayList2, iieVar.d);
                            } else {
                                hieVar3.b(iieVar.g, iieVar.a, iieVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(jieVar.b);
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
                az5 az5Var = (az5) this.b;
                zy5 zy5Var = az5Var.M;
                if (zy5Var != null) {
                    zy5Var.postRunnable(new xy5(zy5Var, (byte) 2));
                    az5Var.M = null;
                }
                return true;
            case 1:
                break;
            case 2:
                rv9 rv9Var = ((ov9) this.b).j;
                rv9Var.b("preview surface destroyed: active=" + ((ov9) this.b).V + ", stopping=" + ((ov9) this.b).Z);
                if (((ov9) this.b).V && !((ov9) this.b).Z) {
                    ((ov9) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                kz9 kz9Var = (kz9) this.b;
                Surface surface = kz9Var.u0;
                kz9Var.u0 = null;
                xg6 xg6Var = new xg6(surface, surfaceTexture, (byte) 3);
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (kz9Var.v0 && sharedInstance != null) {
                    kz9Var.v0 = false;
                    sharedInstance.setRtmpStreamVideoOutput(null, xg6Var);
                } else {
                    kz9Var.v0 = false;
                    xg6Var.run();
                }
                return false;
            case 4:
                nxa nxaVar = ((oxa) this.b).f;
                if (nxaVar != null) {
                    nxaVar.a = false;
                    ((oxa) this.b).f = null;
                }
                return true;
            case 5:
                ThreadUtils.checkIsOnMainThread();
                ((die) this.b).c.f(null, true);
                return false;
            case 6:
                jie jieVar = (jie) this.b;
                hie hieVar = jieVar.a;
                if (hieVar != null) {
                    hieVar.g();
                    jieVar.a = null;
                }
                Runnable runnable = jieVar.d;
                if (runnable != null) {
                    jieVar.d = null;
                    jie.b(runnable);
                }
                return false;
            default:
                awf awfVar = (awf) this.b;
                TextureView textureView = awfVar.d;
                if (!awfVar.W) {
                    return true;
                }
                if (awfVar.d0) {
                    awfVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                awfVar.W = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((az5) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                vm8 vm8Var = (vm8) this.b;
                if (i > 0 && i2 > 0) {
                    vm8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                ov9 ov9Var = (ov9) this.b;
                rv9 rv9Var = ov9Var.j;
                rv9Var.b("preview surface size changed: view=" + i + "x" + i2);
                ov9Var.f0();
                return;
            case 3:
                return;
            case 4:
                nxa nxaVar = ((oxa) this.b).f;
                if (nxaVar != null) {
                    synchronized (nxaVar.e) {
                        nxaVar.f = true;
                        nxaVar.h = i;
                        nxaVar.n = i2;
                    }
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                hie hieVar = ((jie) this.b).a;
                if (hieVar != null && (handler = hieVar.getHandler()) != null && hieVar.b.get()) {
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
                ew9 ew9Var = ((ov9) this.b).v;
                if (ew9Var != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j4 = ew9Var.I1;
                    if (j4 != 0 && timestamp >= j4) {
                        ew9Var.J1 = true;
                    }
                    if (ew9Var.D1) {
                        ew9Var.Q1++;
                        if (timestamp != ew9Var.S1) {
                            ew9Var.R1++;
                        }
                        ew9Var.S1 = timestamp;
                    }
                }
                if (((ov9) this.b).Y) {
                    ((ov9) this.b).Y = false;
                    rv9 rv9Var = ((ov9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((ov9) this.b).n0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(ov9.y(((ov9) this.b).J0));
                    rv9Var.b(sb.toString());
                    ox9 ox9Var = (ox9) ((ov9) this.b).k.b;
                    Handler handler = ox9Var.i;
                    mk4 mk4Var = ox9Var.d;
                    Objects.requireNonNull(mk4Var);
                    handler.post(new fx9(mk4Var, (byte) 0));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                ov9 ov9Var = (ov9) this.b;
                if (!ov9Var.C1 && ov9Var.e0) {
                    ov9 ov9Var2 = (ov9) this.b;
                    ov9Var2.C1 = true;
                    ox9 ox9Var2 = (ox9) ov9Var2.k.b;
                    Handler handler2 = ox9Var2.i;
                    mk4 mk4Var2 = ox9Var2.d;
                    Objects.requireNonNull(mk4Var2);
                    handler2.post(new fx9(mk4Var2, (byte) 1));
                }
                ov9 ov9Var3 = (ov9) this.b;
                if (ov9Var3.K0 == 0) {
                    ov9Var3.K0 = elapsedRealtimeNanos;
                    rv9 rv9Var2 = ov9Var3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((ov9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((ov9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    rx5 rx5Var = ((ov9) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(rx5Var.getWidth(), rx5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((ov9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((ov9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((ov9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((ov9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((ov9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((ov9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    rv9Var2.b(sb2.toString());
                }
                ov9 ov9Var4 = (ov9) this.b;
                long j5 = ov9Var4.M0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j = 0;
                    ov9Var4.O0++;
                    ov9Var4.P0 += j6;
                    j2 = 1;
                    double d = j6;
                    ov9Var4.Q0 = (d * d) + ov9Var4.Q0;
                    long j7 = ov9Var4.R0;
                    if (j7 == 0 || j6 < j7) {
                        ov9Var4.R0 = j6;
                    }
                    ov9Var4.S0 = Math.max(ov9Var4.S0, j6);
                    if (j6 > 50000000) {
                        ov9Var4.T0++;
                    }
                    if (j6 > 100000000) {
                        ov9Var4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                ov9 ov9Var5 = (ov9) this.b;
                ov9Var5.M0 = elapsedRealtimeNanos;
                long j8 = ov9Var5.N0;
                if (timestamp2 > j8) {
                    if (ov9Var5.W0 == j) {
                        ov9Var5.W0 = timestamp2;
                    }
                    ov9Var5.X0 = timestamp2;
                    ov9Var5.V0 += j2;
                } else if (j8 != j) {
                    ov9Var5.Y0 += j2;
                }
                ov9Var5.N0 = timestamp2;
                ov9Var5.L0 += j2;
                if (elapsedRealtimeNanos - ov9Var5.K0 >= 5000000000L) {
                    rx5 rx5Var2 = ov9Var5.c;
                    long j9 = ov9Var5.X0 - ov9Var5.W0;
                    if (j9 > j) {
                        long j10 = ov9Var5.V0;
                        if (j10 > j2) {
                            f = (((float) (j10 - j2)) * 1.0E9f) / ((float) j9);
                            ov9Var5.j.b("preview frame delivery: callbackFps=" + ((((float) ov9Var5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ov9.d(ov9Var5.P0, ov9Var5.O0) + ", min=" + (((float) ov9Var5.R0) / 1000000.0f) + ", max=" + (((float) ov9Var5.S0) / 1000000.0f) + ", jitter=" + ov9.Y(ov9Var5.Q0, ov9Var5.P0, ov9Var5.O0) + "}, gaps={over50ms=" + ov9Var5.T0 + ", over100ms=" + ov9Var5.U0 + "}, nonMonotonicTimestamps=" + ov9Var5.Y0 + ", viewState={shown=" + rx5Var2.isShown() + ", alpha=" + rx5Var2.getAlpha() + ", windowVisibility=" + rx5Var2.getWindowVisibility() + "}");
                            ov9Var5.T();
                            ov9Var5.K0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    ov9Var5.j.b("preview frame delivery: callbackFps=" + ((((float) ov9Var5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ov9.d(ov9Var5.P0, ov9Var5.O0) + ", min=" + (((float) ov9Var5.R0) / 1000000.0f) + ", max=" + (((float) ov9Var5.S0) / 1000000.0f) + ", jitter=" + ov9.Y(ov9Var5.Q0, ov9Var5.P0, ov9Var5.O0) + "}, gaps={over50ms=" + ov9Var5.T0 + ", over100ms=" + ov9Var5.U0 + "}, nonMonotonicTimestamps=" + ov9Var5.Y0 + ", viewState={shown=" + rx5Var2.isShown() + ", alpha=" + rx5Var2.getAlpha() + ", windowVisibility=" + rx5Var2.getWindowVisibility() + "}");
                    ov9Var5.T();
                    ov9Var5.K0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
                kz9 kz9Var = (kz9) this.b;
                if (!kz9Var.x0) {
                    kz9Var.x0 = true;
                    nm.r(kz9Var.P0);
                    kz9Var.w.setVisibility(8);
                    kz9Var.x.setVisibility(8);
                    kz9Var.p();
                    kz9Var.j();
                    return;
                }
                return;
            case 4:
            case 5:
            case 6:
                return;
            default:
                awf awfVar = (awf) this.b;
                if (awfVar.r == 1) {
                    awfVar.n.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 12));
                    awfVar.n.invalidate();
                    return;
                }
                return;
        }
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void d(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
