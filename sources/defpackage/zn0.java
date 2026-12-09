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
public final class zn0 implements xx7, vd, flc, lua, mua, u01, jva, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, hi9, ata, ue9, nrc, vm0, bk, bt5 {
    public final byte a;

    public static RenderNode e(Object obj) {
        return (RenderNode) obj;
    }

    public static void i(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.z().F0(1, i, z, false);
                return;
            default:
                MediaController.z().F0(1, i, z, false);
                return;
        }
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof ia9) {
            ia9 ia9Var = (ia9) t;
            ia9Var.L(0);
            ia9Var.stop();
            ia9Var.P(false, 0.0f);
        }
    }

    @Override
    public final void b(Object obj, float f) {
        fy0 fy0Var = (fy0) obj;
        fy0Var.c = f;
        fy0Var.f.invalidate();
        fy0Var.Y.setAlpha(f);
        fy0Var.J();
        fy0Var.H();
    }

    @Override
    public final void mo10call() {
        throw null;
    }

    @Override
    public final String d(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final float f(RecyclerView recyclerView) {
        return cta.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((fy0) obj).c;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((pk1) view).a;
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void k(int i) {
        if (i == 0) {
            bna.z(3);
        } else if (i == 1) {
            bna.z(0);
        } else if (i == 2) {
            bna.z(1);
        } else if (i == 3) {
            bna.z(2);
        }
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void m(de deVar, int i) {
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
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        op9.d(recyclerView);
    }

    public zn0(byte b) {
        this.a = b;
    }

    public zn0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
