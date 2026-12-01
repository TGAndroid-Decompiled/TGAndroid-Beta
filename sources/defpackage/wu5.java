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
                zi8 zi8Var = (zi8) this.b;
                EglRenderer eglRenderer = zi8Var.a;
                if (!zi8Var.c && zi8Var.b != surfaceTexture) {
                    zi8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                ks9 ks9Var = (ks9) this.b;
                os9 os9Var = ks9Var.j;
                os9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = ks9Var.n;
                if (ks9Var.U && handler != null && ks9Var.c.isAvailable()) {
                    handler.post(new zr9(ks9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                lua luaVar = (lua) this.b;
                if (luaVar.f == null) {
                    kua kuaVar = new kua(luaVar, surfaceTexture, i, i2, new jua(luaVar, (byte) 1));
                    luaVar.f = kuaVar;
                    kuaVar.start();
                    return;
                }
                return;
            case 4:
                ((gsb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final msb msbVar = (msb) this.b;
                ArrayList arrayList = msbVar.c;
                ksb ksbVar = msbVar.a;
                if (ksbVar != null) {
                    ksbVar.g();
                    msbVar.a = null;
                }
                ksb ksbVar2 = new ksb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        msb msbVar2 = msbVar;
                        switch (b) {
                            case 0:
                                msbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = msb.f;
                                Runnable runnable = msbVar2.d;
                                if (runnable != null) {
                                    msbVar2.e = true;
                                    msbVar2.d = null;
                                    msb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        msb msbVar2 = msbVar;
                        switch (b) {
                            case 0:
                                msbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = msb.f;
                                Runnable runnable = msbVar2.d;
                                if (runnable != null) {
                                    msbVar2.e = true;
                                    msbVar2.d = null;
                                    msb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                msbVar.a = ksbVar2;
                ksbVar2.a = k44.l(msbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        lsb lsbVar = (lsb) arrayList.get(i3);
                        Bitmap bitmap = lsbVar.e;
                        if (bitmap != null) {
                            msbVar.a.c(lsbVar.f, bitmap, lsbVar.c, lsbVar.d);
                        } else {
                            ArrayList arrayList2 = lsbVar.b;
                            ksb ksbVar3 = msbVar.a;
                            if (arrayList2 != null) {
                                ksbVar3.d(arrayList2, lsbVar.d);
                            } else {
                                ksbVar3.b(lsbVar.g, lsbVar.a, lsbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(msbVar.b);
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
                os9 os9Var = ((ks9) this.b).j;
                os9Var.b("preview surface destroyed: active=" + ((ks9) this.b).U);
                if (((ks9) this.b).U) {
                    ((ks9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                kua kuaVar = ((lua) this.b).f;
                if (kuaVar != null) {
                    kuaVar.a = false;
                    ((lua) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((gsb) this.b).c.f(null, true);
                return false;
            case 5:
                msb msbVar = (msb) this.b;
                ksb ksbVar = msbVar.a;
                if (ksbVar != null) {
                    ksbVar.g();
                    msbVar.a = null;
                }
                Runnable runnable = msbVar.d;
                if (runnable != null) {
                    msbVar.d = null;
                    msb.b(runnable);
                }
                return false;
            default:
                a4d a4dVar = (a4d) this.b;
                TextureView textureView = a4dVar.d;
                if (!a4dVar.T) {
                    return true;
                }
                if (a4dVar.a0) {
                    a4dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                a4dVar.T = false;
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
                zi8 zi8Var = (zi8) this.b;
                if (i > 0 && i2 > 0) {
                    zi8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                ks9 ks9Var = (ks9) this.b;
                os9 os9Var = ks9Var.j;
                os9Var.b("preview surface size changed: view=" + i + "x" + i2);
                ks9Var.a0();
                return;
            case 3:
                kua kuaVar = ((lua) this.b).f;
                if (kuaVar != null) {
                    synchronized (kuaVar.e) {
                        kuaVar.f = true;
                        kuaVar.h = i;
                        kuaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                ksb ksbVar = ((msb) this.b).a;
                if (ksbVar != null && (handler = ksbVar.getHandler()) != null && ksbVar.b.get()) {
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
                if (((ks9) this.b).X) {
                    ((ks9) this.b).X = false;
                    os9 os9Var = ((ks9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((ks9) this.b).k0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(ks9.x(((ks9) this.b).F0));
                    os9Var.b(sb.toString());
                    du9 du9Var = (du9) ((ks9) this.b).k.b;
                    Handler handler = du9Var.i;
                    th4 th4Var = du9Var.d;
                    Objects.requireNonNull(th4Var);
                    handler.post(new v89(th4Var, (byte) 22));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                ks9 ks9Var = (ks9) this.b;
                if (ks9Var.G0 == 0) {
                    ks9Var.G0 = elapsedRealtimeNanos;
                    os9 os9Var2 = ks9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((ks9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((ks9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    ut5 ut5Var = ((ks9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(ut5Var.getWidth(), ut5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((ks9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((ks9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((ks9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((ks9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((ks9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((ks9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    os9Var2.b(sb2.toString());
                }
                ks9 ks9Var2 = (ks9) this.b;
                long j4 = ks9Var2.I0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    ks9Var2.K0++;
                    ks9Var2.L0 += j5;
                    j2 = 1;
                    double d = j5;
                    ks9Var2.M0 = (d * d) + ks9Var2.M0;
                    long j6 = ks9Var2.N0;
                    if (j6 == 0 || j5 < j6) {
                        ks9Var2.N0 = j5;
                    }
                    ks9Var2.O0 = Math.max(ks9Var2.O0, j5);
                    if (j5 > 50000000) {
                        ks9Var2.P0++;
                    }
                    if (j5 > 100000000) {
                        ks9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                ks9 ks9Var3 = (ks9) this.b;
                ks9Var3.I0 = elapsedRealtimeNanos;
                long j7 = ks9Var3.J0;
                if (timestamp > j7) {
                    if (ks9Var3.S0 == j) {
                        ks9Var3.S0 = timestamp;
                    }
                    ks9Var3.T0 = timestamp;
                    ks9Var3.R0 += j2;
                } else if (j7 != j) {
                    ks9Var3.U0 += j2;
                }
                ks9Var3.J0 = timestamp;
                ks9Var3.H0 += j2;
                if (elapsedRealtimeNanos - ks9Var3.G0 >= 5000000000L) {
                    ut5 ut5Var2 = ks9Var3.c;
                    long j8 = ks9Var3.T0 - ks9Var3.S0;
                    if (j8 > j) {
                        long j9 = ks9Var3.R0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            ks9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) ks9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ks9.d(ks9Var3.L0, ks9Var3.K0) + ", min=" + (((float) ks9Var3.N0) / 1000000.0f) + ", max=" + (((float) ks9Var3.O0) / 1000000.0f) + ", jitter=" + ks9.U(ks9Var3.M0, ks9Var3.L0, ks9Var3.K0) + "}, gaps={over50ms=" + ks9Var3.P0 + ", over100ms=" + ks9Var3.Q0 + "}, nonMonotonicTimestamps=" + ks9Var3.U0 + ", viewState={shown=" + ut5Var2.isShown() + ", alpha=" + ut5Var2.getAlpha() + ", windowVisibility=" + ut5Var2.getWindowVisibility() + "}");
                            ks9Var3.O();
                            ks9Var3.G0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    ks9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) ks9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ks9.d(ks9Var3.L0, ks9Var3.K0) + ", min=" + (((float) ks9Var3.N0) / 1000000.0f) + ", max=" + (((float) ks9Var3.O0) / 1000000.0f) + ", jitter=" + ks9.U(ks9Var3.M0, ks9Var3.L0, ks9Var3.K0) + "}, gaps={over50ms=" + ks9Var3.P0 + ", over100ms=" + ks9Var3.Q0 + "}, nonMonotonicTimestamps=" + ks9Var3.U0 + ", viewState={shown=" + ut5Var2.isShown() + ", alpha=" + ut5Var2.getAlpha() + ", windowVisibility=" + ut5Var2.getWindowVisibility() + "}");
                    ks9Var3.O();
                    ks9Var3.G0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                a4d a4dVar = (a4d) this.b;
                if (a4dVar.r == 1) {
                    a4dVar.n.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 13));
                    a4dVar.n.invalidate();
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
