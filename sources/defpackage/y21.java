package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class y21 implements Runnable {
    public final byte a;
    public final a31 b;

    public y21(a31 a31Var, byte b) {
        this.a = b;
        this.b = a31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        a31 a31Var = this.b;
        switch (b) {
            case 0:
                a31Var.u = true;
                a31Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = a31Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    a31Var.n = null;
                }
                a31Var.m = -1L;
                a31Var.r.clear();
                MediaCodec mediaCodec = a31Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    a31Var.g.release();
                    a31Var.g = null;
                }
                a31Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = a31Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    a31Var.d.dispose();
                    a31Var.d = null;
                }
                Surface surface = a31Var.e;
                if (surface != null) {
                    surface.release();
                    a31Var.e = null;
                }
                a31Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    a31Var.d = create;
                    if (create != null) {
                        a31Var.e = new Surface(a31Var.d.getSurfaceTexture());
                        a31Var.d.startListening(new z21(a31Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    a31Var.v.b(a31Var.a, th);
                    return;
                }
            default:
                a31Var.t = false;
                if (!a31Var.u && a31Var.e != null) {
                    try {
                        a31Var.a();
                        if (!a31Var.f.isEmpty() && !a31Var.t && !a31Var.u) {
                            a31Var.t = true;
                            a31Var.c.postDelayed(new y21(a31Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        a31Var.v.b(a31Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
