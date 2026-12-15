package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class ztc implements Runnable {
    public final byte a;
    public final cuc b;

    public ztc(cuc cucVar, byte b) {
        this.a = b;
        this.b = cucVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int rotatedWidth;
        int rotatedHeight;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z3;
        EGLSurface eGLSurface;
        byte b = this.a;
        cuc cucVar = this.b;
        switch (b) {
            case 0:
                synchronized (cucVar.y) {
                    VideoFrame videoFrame = cucVar.E;
                    if (videoFrame != null) {
                        cucVar.E = null;
                        xtc xtcVar = cucVar.r;
                        if (xtcVar != null && xtcVar.hasSurface()) {
                            synchronized (cucVar.f) {
                                long j = cucVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = cucVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + cucVar.n;
                                            cucVar.h = j3;
                                            cucVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(cucVar.I) != 90 && Math.abs(cucVar.I) != 270) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                rotatedWidth = videoFrame.getRotatedHeight();
                            } else {
                                rotatedWidth = videoFrame.getRotatedWidth();
                            }
                            float f5 = rotatedWidth;
                            if (z2) {
                                rotatedHeight = videoFrame.getRotatedWidth();
                            } else {
                                rotatedHeight = videoFrame.getRotatedHeight();
                            }
                            float f6 = f5 / rotatedHeight;
                            synchronized (cucVar.F) {
                                f = cucVar.G;
                                if (f == 0.0f) {
                                    f = f6;
                                }
                            }
                            if (f6 > f) {
                                f3 = f / f6;
                                f2 = 1.0f;
                            } else {
                                f2 = f6 / f;
                                f3 = 1.0f;
                            }
                            cucVar.x.reset();
                            cucVar.x.preTranslate(0.5f, 0.5f);
                            cucVar.x.preRotate(cucVar.I);
                            Matrix matrix = cucVar.x;
                            if (cucVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            cucVar.x.preScale(f3, f2);
                            cucVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        cucVar.s.a(videoFrame, cucVar.w, cucVar.x, cucVar.r.surfaceWidth(), cucVar.r.surfaceHeight(), z2, false);
                                        xtc xtcVar2 = cucVar.r;
                                        EGLSurface eGLSurface2 = xtcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            xtcVar2.c(eGLSurface2);
                                            cucVar.s.a(videoFrame, cucVar.w, cucVar.x, cucVar.r.surfaceWidth(), cucVar.r.surfaceHeight(), z2, true);
                                            cucVar.r.e(true);
                                            cucVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        cucVar.r.e(false);
                                        if (!cucVar.a) {
                                            cucVar.a = true;
                                            bm.f3(new fub((gxb) cucVar, (byte) 6));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", cucVar.b + "Error while drawing frame", e);
                                        cucVar.w.d();
                                        zwc zwcVar = cucVar.s;
                                        ywc ywcVar = zwcVar.d;
                                        ywcVar.a = null;
                                        int[] iArr = ywcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            ywcVar.b = null;
                                        }
                                        zwcVar.e = null;
                                        cucVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            cucVar.d(z);
                            return;
                        }
                        cucVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                xtc xtcVar3 = cucVar.r;
                if (xtcVar3 != null && xtcVar3.hasSurface()) {
                    cucVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    cucVar.r.e(false);
                }
                xtc xtcVar4 = cucVar.r;
                if (xtcVar4 != null && (eGLSurface = xtcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    xtcVar4.c(eGLSurface);
                    cucVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    cucVar.r.e(true);
                    cucVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}
