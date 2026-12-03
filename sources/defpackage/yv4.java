package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
public final class yv4 extends Thread {
    public final SurfaceTexture a;
    public volatile boolean b;
    public boolean c;
    public final zv4 d;

    public yv4(zv4 zv4Var, SurfaceTexture surfaceTexture) {
        this.d = zv4Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        int[] iArr;
        int i;
        boolean z;
        zv4 zv4Var;
        pv4 pv4Var;
        zv4 zv4Var2 = this.d;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        zv4Var2.r = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        zv4Var2.f = eglGetDisplay;
        EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
        EGL10 egl102 = zv4Var2.r;
        if (eglGetDisplay != eGLDisplay) {
            if (egl102.eglInitialize(eglGetDisplay, new int[2])) {
                int[] iArr2 = new int[1];
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (f54.l(zv4Var2.getContext()).h()) {
                    iArr = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344};
                } else {
                    iArr = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12338, 1, 12337, zv4Var2.getMsaaSamples(), 12344};
                }
                zv4Var2.s = null;
                if (!f54.l(zv4Var2.getContext()).h() && zv4Var2.r.eglChooseConfig(zv4Var2.f, iArr, eGLConfigArr, 1, iArr2) && iArr2[0] != 0) {
                    zv4Var2.s = eGLConfigArr[0];
                } else if (zv4Var2.r.eglChooseConfig(zv4Var2.f, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 0, 12344}, eGLConfigArr, 1, iArr2)) {
                    if (iArr2[0] > 0) {
                        zv4Var2.s = eGLConfigArr[0];
                    }
                } else {
                    k32.b(GLUtils.getEGLErrorString(zv4Var2.r.eglGetError()), "eglChooseConfig failed ");
                    return;
                }
                EGLConfig eGLConfig = zv4Var2.s;
                if (eGLConfig != null) {
                    if (zv4Var2.T == 4) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    EGL10 egl103 = zv4Var2.r;
                    EGLDisplay eGLDisplay2 = zv4Var2.f;
                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                    EGLContext eglCreateContext = egl103.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, new int[]{12440, i, 12344});
                    zv4Var2.n = eglCreateContext;
                    if (eglCreateContext != null && eglCreateContext != eGLContext) {
                        zv4Var2.c();
                        zv4Var2.h = zv4Var2.r.eglCreateWindowSurface(zv4Var2.f, zv4Var2.s, zv4Var2.c, null);
                        zv4Var2.c();
                        EGLSurface eGLSurface = zv4Var2.h;
                        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
                            if (zv4Var2.r.eglMakeCurrent(zv4Var2.f, eGLSurface, eGLSurface, zv4Var2.n)) {
                                zv4Var2.c();
                                zv4Var2.w = (GL10) zv4Var2.n.getGL();
                                zv4Var2.c();
                            } else {
                                qkc.d(GLUtils.getEGLErrorString(zv4Var2.r.eglGetError()), "eglMakeCurrent failed ");
                                return;
                            }
                        } else {
                            int eglGetError = zv4Var2.r.eglGetError();
                            if (eglGetError == 12299) {
                                ue4.d("eglCreateWindowSurface returned EGL10.EGL_BAD_NATIVE_WINDOW");
                            } else {
                                qkc.d(GLUtils.getEGLErrorString(eglGetError), "eglCreateWindowSurface failed ");
                                return;
                            }
                        }
                        this.d.d();
                        long nanoTime = System.nanoTime();
                        while (!this.b) {
                            synchronized (this.d) {
                                if (this.d.I && (pv4Var = (zv4Var = this.d).b) != null) {
                                    zv4Var.f(pv4Var);
                                    this.d.I = false;
                                }
                            }
                            zv4 zv4Var3 = this.d;
                            if (zv4Var3.b != null && !zv4Var3.H) {
                                long nanoTime2 = System.nanoTime();
                                this.d.e(((float) (nanoTime2 - nanoTime)) / 1.0E9f);
                                if (!this.c) {
                                    this.c = true;
                                    ol.d3(new xv4(this, (byte) 1));
                                }
                                nanoTime = nanoTime2;
                            }
                            try {
                                zv4 zv4Var4 = this.d;
                                if (zv4Var4.b != null && !zv4Var4.H) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    Thread.sleep(100L);
                                } else {
                                    long nanoTime3 = this.d.x - (System.nanoTime() - nanoTime);
                                    if (nanoTime3 > 0) {
                                        Thread.sleep(nanoTime3 / 1000000, (int) (nanoTime3 % 1000000));
                                    }
                                }
                            } catch (InterruptedException unused) {
                            }
                        }
                        return;
                    }
                    g7d.g(zv4Var2.r.eglGetError(), "eglCreateContext failed: ");
                    return;
                }
                dl4.i("eglConfig not initialized");
                return;
            }
            qkc.d(GLUtils.getEGLErrorString(zv4Var2.r.eglGetError()), "eglInitialize failed ");
            return;
        }
        qkc.d(GLUtils.getEGLErrorString(egl102.eglGetError()), "eglGetDisplay failed ");
    }

    @Override
    public final void run() {
        synchronized (this.d.d) {
            if (this.b) {
                return;
            }
            zv4 zv4Var = this.d;
            zv4Var.c = this.a;
            zv4Var.I = true;
            try {
                a();
            } catch (Exception e) {
                if (!this.b) {
                    ue4.g(e, true);
                    ol.d3(new xv4(this, (byte) 0));
                }
            }
            this.d.i();
        }
    }
}
