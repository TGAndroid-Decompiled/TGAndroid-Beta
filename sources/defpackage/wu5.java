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
public final class wu5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public wu5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                yu5 yu5Var = (yu5) this.b;
                if (yu5Var.J == null && surfaceTexture != null) {
                    yu5Var.J = new xu5(yu5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    yu5Var.J.postRunnable(new tb5(this, (byte) 19));
                    xu5 xu5Var = yu5Var.J;
                    xu5Var.postRunnable(xu5Var.x);
                    return;
                }
                return;
            case 1:
                vi8 vi8Var = (vi8) this.b;
                EglRenderer eglRenderer = vi8Var.a;
                if (!vi8Var.c && vi8Var.b != surfaceTexture) {
                    vi8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                fs9 fs9Var = (fs9) this.b;
                js9 js9Var = fs9Var.j;
                js9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = fs9Var.n;
                if (fs9Var.U && handler != null && fs9Var.c.isAvailable()) {
                    handler.post(new ur9(fs9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                hua huaVar = (hua) this.b;
                if (huaVar.f == null) {
                    gua guaVar = new gua(huaVar, surfaceTexture, i, i2, new fua(huaVar, (byte) 1));
                    huaVar.f = guaVar;
                    guaVar.start();
                    return;
                }
                return;
            case 4:
                ((bsb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final hsb hsbVar = (hsb) this.b;
                ArrayList arrayList = hsbVar.c;
                fsb fsbVar = hsbVar.a;
                if (fsbVar != null) {
                    fsbVar.g();
                    hsbVar.a = null;
                }
                fsb fsbVar2 = new fsb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        hsb hsbVar2 = hsbVar;
                        switch (b) {
                            case 0:
                                hsbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = hsb.f;
                                Runnable runnable = hsbVar2.d;
                                if (runnable != null) {
                                    hsbVar2.e = true;
                                    hsbVar2.d = null;
                                    hsb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        hsb hsbVar2 = hsbVar;
                        switch (b) {
                            case 0:
                                hsbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = hsb.f;
                                Runnable runnable = hsbVar2.d;
                                if (runnable != null) {
                                    hsbVar2.e = true;
                                    hsbVar2.d = null;
                                    hsb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                hsbVar.a = fsbVar2;
                fsbVar2.a = k44.l(hsbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        gsb gsbVar = (gsb) arrayList.get(i3);
                        Bitmap bitmap = gsbVar.e;
                        if (bitmap != null) {
                            hsbVar.a.c(gsbVar.f, bitmap, gsbVar.c, gsbVar.d);
                        } else {
                            ArrayList arrayList2 = gsbVar.b;
                            fsb fsbVar3 = hsbVar.a;
                            if (arrayList2 != null) {
                                fsbVar3.d(arrayList2, gsbVar.d);
                            } else {
                                fsbVar3.b(gsbVar.g, gsbVar.a, gsbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(hsbVar.b);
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
                yu5 yu5Var = (yu5) this.b;
                xu5 xu5Var = yu5Var.J;
                if (xu5Var != null) {
                    xu5Var.postRunnable(new tb5(xu5Var, (byte) 21));
                    yu5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                js9 js9Var = ((fs9) this.b).j;
                js9Var.b("preview surface destroyed: active=" + ((fs9) this.b).U);
                if (((fs9) this.b).U) {
                    ((fs9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                gua guaVar = ((hua) this.b).f;
                if (guaVar != null) {
                    guaVar.a = false;
                    ((hua) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((bsb) this.b).c.f(null, true);
                return false;
            case 5:
                hsb hsbVar = (hsb) this.b;
                fsb fsbVar = hsbVar.a;
                if (fsbVar != null) {
                    fsbVar.g();
                    hsbVar.a = null;
                }
                Runnable runnable = hsbVar.d;
                if (runnable != null) {
                    hsbVar.d = null;
                    hsb.b(runnable);
                }
                return false;
            default:
                w3d w3dVar = (w3d) this.b;
                TextureView textureView = w3dVar.d;
                if (!w3dVar.T) {
                    return true;
                }
                if (w3dVar.a0) {
                    w3dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                w3dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((yu5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                vi8 vi8Var = (vi8) this.b;
                if (i > 0 && i2 > 0) {
                    vi8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                fs9 fs9Var = (fs9) this.b;
                js9 js9Var = fs9Var.j;
                js9Var.b("preview surface size changed: view=" + i + "x" + i2);
                fs9Var.a0();
                return;
            case 3:
                gua guaVar = ((hua) this.b).f;
                if (guaVar != null) {
                    synchronized (guaVar.e) {
                        guaVar.f = true;
                        guaVar.h = i;
                        guaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                fsb fsbVar = ((hsb) this.b).a;
                if (fsbVar != null && (handler = fsbVar.getHandler()) != null && fsbVar.b.get()) {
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
                if (((fs9) this.b).X) {
                    ((fs9) this.b).X = false;
                    js9 js9Var = ((fs9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((fs9) this.b).k0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(fs9.x(((fs9) this.b).F0));
                    js9Var.b(sb.toString());
                    zt9 zt9Var = (zt9) ((fs9) this.b).k.b;
                    Handler handler = zt9Var.i;
                    th4 th4Var = zt9Var.d;
                    Objects.requireNonNull(th4Var);
                    handler.post(new r89(th4Var, (byte) 22));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                fs9 fs9Var = (fs9) this.b;
                if (fs9Var.G0 == 0) {
                    fs9Var.G0 = elapsedRealtimeNanos;
                    js9 js9Var2 = fs9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((fs9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((fs9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    ut5 ut5Var = ((fs9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(ut5Var.getWidth(), ut5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((fs9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((fs9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((fs9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((fs9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((fs9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((fs9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    js9Var2.b(sb2.toString());
                }
                fs9 fs9Var2 = (fs9) this.b;
                long j4 = fs9Var2.I0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    fs9Var2.K0++;
                    fs9Var2.L0 += j5;
                    j2 = 1;
                    double d = j5;
                    fs9Var2.M0 = (d * d) + fs9Var2.M0;
                    long j6 = fs9Var2.N0;
                    if (j6 == 0 || j5 < j6) {
                        fs9Var2.N0 = j5;
                    }
                    fs9Var2.O0 = Math.max(fs9Var2.O0, j5);
                    if (j5 > 50000000) {
                        fs9Var2.P0++;
                    }
                    if (j5 > 100000000) {
                        fs9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                fs9 fs9Var3 = (fs9) this.b;
                fs9Var3.I0 = elapsedRealtimeNanos;
                long j7 = fs9Var3.J0;
                if (timestamp > j7) {
                    if (fs9Var3.S0 == j) {
                        fs9Var3.S0 = timestamp;
                    }
                    fs9Var3.T0 = timestamp;
                    fs9Var3.R0 += j2;
                } else if (j7 != j) {
                    fs9Var3.U0 += j2;
                }
                fs9Var3.J0 = timestamp;
                fs9Var3.H0 += j2;
                if (elapsedRealtimeNanos - fs9Var3.G0 >= 5000000000L) {
                    ut5 ut5Var2 = fs9Var3.c;
                    long j8 = fs9Var3.T0 - fs9Var3.S0;
                    if (j8 > j) {
                        long j9 = fs9Var3.R0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            fs9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) fs9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + fs9.d(fs9Var3.L0, fs9Var3.K0) + ", min=" + (((float) fs9Var3.N0) / 1000000.0f) + ", max=" + (((float) fs9Var3.O0) / 1000000.0f) + ", jitter=" + fs9.U(fs9Var3.M0, fs9Var3.L0, fs9Var3.K0) + "}, gaps={over50ms=" + fs9Var3.P0 + ", over100ms=" + fs9Var3.Q0 + "}, nonMonotonicTimestamps=" + fs9Var3.U0 + ", viewState={shown=" + ut5Var2.isShown() + ", alpha=" + ut5Var2.getAlpha() + ", windowVisibility=" + ut5Var2.getWindowVisibility() + "}");
                            fs9Var3.O();
                            fs9Var3.G0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    fs9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) fs9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + fs9.d(fs9Var3.L0, fs9Var3.K0) + ", min=" + (((float) fs9Var3.N0) / 1000000.0f) + ", max=" + (((float) fs9Var3.O0) / 1000000.0f) + ", jitter=" + fs9.U(fs9Var3.M0, fs9Var3.L0, fs9Var3.K0) + "}, gaps={over50ms=" + fs9Var3.P0 + ", over100ms=" + fs9Var3.Q0 + "}, nonMonotonicTimestamps=" + fs9Var3.U0 + ", viewState={shown=" + ut5Var2.isShown() + ", alpha=" + ut5Var2.getAlpha() + ", windowVisibility=" + ut5Var2.getWindowVisibility() + "}");
                    fs9Var3.O();
                    fs9Var3.G0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                w3d w3dVar = (w3d) this.b;
                if (w3dVar.r == 1) {
                    w3dVar.n.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 13));
                    w3dVar.n.invalidate();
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
