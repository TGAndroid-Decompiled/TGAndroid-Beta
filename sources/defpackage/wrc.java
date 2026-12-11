package defpackage;

import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import org.webrtc.GlUtil;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
public final class wrc implements Runnable {
    public final byte a;
    public final zrc b;

    public wrc(zrc zrcVar, byte b) {
        this.a = b;
        this.b = zrcVar;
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
        zrc zrcVar = this.b;
        switch (b) {
            case 0:
                synchronized (zrcVar.y) {
                    VideoFrame videoFrame = zrcVar.E;
                    if (videoFrame != null) {
                        zrcVar.E = null;
                        urc urcVar = zrcVar.r;
                        if (urcVar != null && urcVar.hasSurface()) {
                            synchronized (zrcVar.f) {
                                long j = zrcVar.n;
                                if (j != Long.MAX_VALUE) {
                                    if (j > 0) {
                                        long nanoTime = System.nanoTime();
                                        long j2 = zrcVar.h;
                                        if (nanoTime >= j2) {
                                            long j3 = j2 + zrcVar.n;
                                            zrcVar.h = j3;
                                            zrcVar.h = Math.max(j3, nanoTime);
                                        }
                                    }
                                    z = true;
                                }
                                z = false;
                            }
                            System.nanoTime();
                            if (Math.abs(zrcVar.I) != 90 && Math.abs(zrcVar.I) != 270) {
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
                            synchronized (zrcVar.F) {
                                f = zrcVar.G;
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
                            zrcVar.x.reset();
                            zrcVar.x.preTranslate(0.5f, 0.5f);
                            zrcVar.x.preRotate(zrcVar.I);
                            Matrix matrix = zrcVar.x;
                            if (zrcVar.H) {
                                f4 = -1.0f;
                            } else {
                                f4 = 1.0f;
                            }
                            matrix.preScale(f4, 1.0f);
                            zrcVar.x.preScale(f3, f2);
                            zrcVar.x.preTranslate(-0.5f, -0.5f);
                            if (z) {
                                try {
                                    try {
                                        zrcVar.s.a(videoFrame, zrcVar.w, zrcVar.x, zrcVar.r.surfaceWidth(), zrcVar.r.surfaceHeight(), z2, false);
                                        urc urcVar2 = zrcVar.r;
                                        EGLSurface eGLSurface2 = urcVar2.e;
                                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            urcVar2.c(eGLSurface2);
                                            zrcVar.s.a(videoFrame, zrcVar.w, zrcVar.x, zrcVar.r.surfaceWidth(), zrcVar.r.surfaceHeight(), z2, true);
                                            zrcVar.r.e(true);
                                            zrcVar.r.makeCurrent();
                                        }
                                        System.nanoTime();
                                        zrcVar.r.e(false);
                                        if (!zrcVar.a) {
                                            zrcVar.a = true;
                                            am.f3(new hub((kvb) zrcVar, (byte) 3));
                                        }
                                    } catch (GlUtil.GlOutOfMemoryException e) {
                                        Logging.e("VoIPEglRenderer", zrcVar.b + "Error while drawing frame", e);
                                        zrcVar.w.d();
                                        vuc vucVar = zrcVar.s;
                                        uuc uucVar = vucVar.d;
                                        uucVar.a = null;
                                        int[] iArr = uucVar.b;
                                        if (iArr != null) {
                                            GLES20.glDeleteTextures(3, iArr, 0);
                                            uucVar.b = null;
                                        }
                                        vucVar.e = null;
                                        zrcVar.J.release();
                                    }
                                } finally {
                                    videoFrame.release();
                                }
                            }
                            zrcVar.d(z);
                            return;
                        }
                        zrcVar.c("Dropping frame - No surface");
                        return;
                    }
                    return;
                }
            default:
                urc urcVar3 = zrcVar.r;
                if (urcVar3 != null && urcVar3.hasSurface()) {
                    zrcVar.c("clearSurface");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    zrcVar.r.e(false);
                }
                urc urcVar4 = zrcVar.r;
                if (urcVar4 != null && (eGLSurface = urcVar4.e) != EGL14.EGL_NO_SURFACE) {
                    urcVar4.c(eGLSurface);
                    zrcVar.c("clearSurface in background");
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    zrcVar.r.e(true);
                    zrcVar.r.makeCurrent();
                    return;
                }
                return;
        }
    }
}
