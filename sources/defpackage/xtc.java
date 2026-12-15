package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class xtc implements Runnable {
    public final byte a;
    public final auc b;

    public xtc(auc aucVar, byte b) {
        this.a = b;
        this.b = aucVar;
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
        auc aucVar = this.b;
        switch (b) {
            case 0:
                synchronized (aucVar.y) {
                    VideoFrame videoFrame = aucVar.E;
                    if (videoFrame != null) {
                        aucVar.E = null;
                        vtc vtcVar = aucVar.r;
                        if (vtcVar != null && vtcVar.hasSurface()) {
                            synchronized (aucVar.f) {
                                long j = aucVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = aucVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + aucVar.n;
                                            aucVar.h = j3;
                                            aucVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(aucVar.I) != 90 && Math.abs(aucVar.I) != 270) {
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
                            synchronized (aucVar.F) {
                                f = aucVar.G;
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
                            aucVar.x.reset();
                            aucVar.x.preTranslate(0.5f, 0.5f);
                            aucVar.x.preRotate(aucVar.I);
                            Matrix matrix = aucVar.x;
                            if (aucVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            aucVar.x.preScale(f3, f2);
                            aucVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        aucVar.s.a(videoFrame, aucVar.w, aucVar.x, aucVar.r.surfaceWidth(), aucVar.r.surfaceHeight(), z2, false);
                                        vtc vtcVar2 = aucVar.r;
                                        EGLSurface eGLSurface2 = vtcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            vtcVar2.c(eGLSurface2);
                                            aucVar.s.a(videoFrame, aucVar.w, aucVar.x, aucVar.r.surfaceWidth(), aucVar.r.surfaceHeight(), z2, true);
                                            aucVar.r.e(true);
                                            aucVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        aucVar.r.e(false);
                                        if (!aucVar.a) {
                                            aucVar.a = true;
                                            bm.f3(new cub((exb) aucVar, (byte) 6));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", aucVar.b + "Error while drawing frame", e);
                                        aucVar.w.d();
                                        wwc wwcVar = aucVar.s;
                                        vwc vwcVar = wwcVar.d;
                                        vwcVar.a = null;
                                        int[] iArr = vwcVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            vwcVar.b = null;
                                        }
                                        wwcVar.e = null;
                                        aucVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            aucVar.d(z);
                            return;
                        }
                        aucVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                vtc vtcVar3 = aucVar.r;
                if (vtcVar3 != null && vtcVar3.hasSurface()) {
                    aucVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    aucVar.r.e(false);
                }
                vtc vtcVar4 = aucVar.r;
                if (vtcVar4 != null && (eGLSurface = vtcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    vtcVar4.c(eGLSurface);
                    aucVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    aucVar.r.e(true);
                    aucVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}
