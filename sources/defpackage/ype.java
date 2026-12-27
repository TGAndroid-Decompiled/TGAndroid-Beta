package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class ype implements Runnable {
    public final byte a;
    public final bqe b;

    public ype(bqe bqeVar, byte b) {
        this.a = b;
        this.b = bqeVar;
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
        bqe bqeVar = this.b;
        switch (b) {
            case 0:
                synchronized (bqeVar.y) {
                    VideoFrame videoFrame = bqeVar.H;
                    if (videoFrame != null) {
                        bqeVar.H = null;
                        xpe xpeVar = bqeVar.r;
                        if (xpeVar != null && xpeVar.hasSurface()) {
                            synchronized (bqeVar.f) {
                                long j = bqeVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = bqeVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + bqeVar.n;
                                            bqeVar.h = j3;
                                            bqeVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(bqeVar.L) != 90 && Math.abs(bqeVar.L) != 270) {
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
                            synchronized (bqeVar.I) {
                                f = bqeVar.J;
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
                            bqeVar.x.reset();
                            bqeVar.x.preTranslate(0.5f, 0.5f);
                            bqeVar.x.preRotate(bqeVar.L);
                            Matrix matrix = bqeVar.x;
                            if (bqeVar.K) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            bqeVar.x.preScale(f3, f2);
                            bqeVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        bqeVar.s.a(videoFrame, bqeVar.w, bqeVar.x, bqeVar.r.surfaceWidth(), bqeVar.r.surfaceHeight(), z2, false);
                                        xpe xpeVar2 = bqeVar.r;
                                        EGLSurface eGLSurface2 = xpeVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            xpeVar2.c(eGLSurface2);
                                            bqeVar.s.a(videoFrame, bqeVar.w, bqeVar.x, bqeVar.r.surfaceWidth(), bqeVar.r.surfaceHeight(), z2, true);
                                            bqeVar.r.e(true);
                                            bqeVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        bqeVar.r.e(false);
                                        if (!bqeVar.a) {
                                            bqeVar.a = true;
                                            an.h3(new oub((qqd) bqeVar, (byte) 15));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", bqeVar.b + "Error while drawing frame", e);
                                        bqeVar.w.d();
                                        dte dteVar = bqeVar.s;
                                        cte cteVar = dteVar.d;
                                        cteVar.a = null;
                                        int[] iArr = cteVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            cteVar.b = null;
                                        }
                                        dteVar.e = null;
                                        bqeVar.M.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            bqeVar.d(z);
                            return;
                        }
                        bqeVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                xpe xpeVar3 = bqeVar.r;
                if (xpeVar3 != null && xpeVar3.hasSurface()) {
                    bqeVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    bqeVar.r.e(false);
                }
                xpe xpeVar4 = bqeVar.r;
                if (xpeVar4 != null && (eGLSurface = xpeVar4.e) != EGL14.EGL_NO_SURFACE) {
                    xpeVar4.c(eGLSurface);
                    bqeVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    bqeVar.r.e(true);
                    bqeVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}
