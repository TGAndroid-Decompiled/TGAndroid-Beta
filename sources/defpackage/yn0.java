package defpackage;

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.scilab.forge.jlatexmath.ParseException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.webrtc.CallSessionFileRotatingLogSink;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.audio.JavaAudioDeviceModule;
public final class yn0 implements qz7, vd, bqc, sxa, txa, r01, qya, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, bl9, zva, oh9, pwc, um0, bk, ku5 {
    public final byte a;

    public static RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static void j(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().A0(1, i, z, false);
                return;
            default:
                MediaController.y().A0(1, i, z, false);
                return;
        }
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void b(Object obj, float f) {
        by0 by0Var = (by0) obj;
        by0Var.c = f;
        by0Var.f.invalidate();
        by0Var.Y.setAlpha(f);
        by0Var.J();
        by0Var.H();
    }

    @Override
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override
    public final void mo23call() {
        throw null;
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((by0) obj).c;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((mk1) view).a;
    }

    @Override
    public final void l(int i) {
        if (i == 0) {
            hqa.B(3);
        } else if (i == 1) {
            hqa.B(0);
        } else if (i == 2) {
            hqa.B(1);
        } else if (i == 3) {
            hqa.B(2);
        }
    }

    @Override
    public final int m(k0c k0cVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    @Override
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 1:
                deVar.dismiss();
                return;
            case 2:
                deVar.dismiss();
                return;
            case 6:
                deVar.dismiss();
                return;
            case 7:
                deVar.dismiss();
                return;
            case 14:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof cd9) {
            cd9 cd9Var = (cd9) s;
            cd9Var.L(0);
            cd9Var.stop();
            cd9Var.P(false, 0.0f);
        }
    }

    public yn0(byte b) {
        this.a = b;
    }

    public yn0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
