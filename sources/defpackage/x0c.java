package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class x0c implements c07 {
    public final MediaCodec a;
    public final lv6 b;

    public x0c(MediaCodec mediaCodec, lv6 lv6Var) {
        this.a = mediaCodec;
        this.b = lv6Var;
        if (Build.VERSION.SDK_INT >= 35 && lv6Var != null) {
            lv6Var.a(mediaCodec);
        }
    }

    @Override
    public final void c(int i, z83 z83Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, z83Var.i, j, i2);
    }

    @Override
    public final void flush() {
        this.a.flush();
    }

    @Override
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override
    public final void h(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void i(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final void j() {
        this.a.detachOutputSurface();
    }

    @Override
    public final void k(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int l() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override
    public final int m(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override
    public final boolean n(hk3 hk3Var) {
        return false;
    }

    @Override
    public final void o(fvd fvdVar) {
        fvdVar.run();
    }

    @Override
    public final void p(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void q(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void r(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        lv6 lv6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && lv6Var != null) {
                lv6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && lv6Var != null) {
                lv6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override
    public final void s(t07 t07Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new pz(this, t07Var, (byte) 1), handler);
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override
    public final void t(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
