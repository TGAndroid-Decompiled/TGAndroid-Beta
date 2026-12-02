package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class z01 implements Runnable {
    public final byte a;
    public final b11 b;

    public z01(b11 b11Var, byte b) {
        this.a = b;
        this.b = b11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        b11 b11Var = this.b;
        switch (b) {
            case 0:
                b11Var.u = true;
                b11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = b11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    b11Var.n = null;
                }
                b11Var.m = -1L;
                b11Var.r.clear();
                MediaCodec mediaCodec = b11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    b11Var.g.release();
                    b11Var.g = null;
                }
                b11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = b11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    b11Var.d.dispose();
                    b11Var.d = null;
                }
                Surface surface = b11Var.e;
                if (surface != null) {
                    surface.release();
                    b11Var.e = null;
                }
                b11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    b11Var.d = create;
                    if (create != null) {
                        b11Var.e = new Surface(b11Var.d.getSurfaceTexture());
                        b11Var.d.startListening(new a11(b11Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    b11Var.v.b(b11Var.a, th);
                    return;
                }
            default:
                b11Var.t = false;
                if (!b11Var.u && b11Var.e != null) {
                    try {
                        b11Var.a();
                        if (!b11Var.f.isEmpty() && !b11Var.t && !b11Var.u) {
                            b11Var.t = true;
                            b11Var.c.postDelayed(new z01(b11Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        b11Var.v.b(b11Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
