package defpackage;

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class yt7 implements vd, ag3, lua, mua, m38, bt5, xx7, vm0, gz7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final byte a;

    public yt7(byte b) {
        this.a = b;
    }

    public static NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static BlendMode f() {
        return BlendMode.SOFT_LIGHT;
    }

    public static Font g(Object obj) {
        return (Font) obj;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 16:
                return bm.q1("fonts/rmedium.ttf");
            case 17:
                return bm.q1("fonts/rmediumitalic.ttf");
            case 18:
                return Typeface.create("serif", 1);
            case 19:
                return bm.q1("fonts/rcondensedbold.ttf");
            case 20:
                return bm.q1("fonts/rmono.ttf");
            default:
                return bm.q1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ia9 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final void b(Object obj, float f) {
        c28 c28Var = (c28) obj;
        switch (this.a) {
            case 10:
                c28Var.f = f;
                if (!c28Var.E || c28Var.G) {
                    c28Var.c.setStrokeWidth(bm.U1(c28Var.w, c28Var.x, f));
                    c28Var.f();
                }
                c28Var.invalidate();
                return;
            case 11:
            default:
                c28Var.s = f;
                c28Var.f();
                return;
            case 12:
                c28Var.n = f;
                if (!c28Var.E || c28Var.G) {
                    c28Var.f();
                }
                c28Var.invalidate();
                return;
        }
    }

    @Override
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override
    public final String d(int i) {
        if (i == 0) {
            return kh6.M0(2131753784, null);
        }
        if (i == 1) {
            return kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 27:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                return;
        }
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        return sbd.b;
    }

    @Override
    public final float get(Object obj) {
        c28 c28Var = (c28) obj;
        switch (this.a) {
            case 9:
                return c28Var.f;
            case 10:
            default:
                return c28Var.s;
            case 11:
                return c28Var.n;
        }
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
        Bitmap bitmap = o79.a;
        return (((int) j07.d(qqd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 6:
                deVar.dismiss();
                return;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ozc());
                    return;
                }
                return;
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void e(g59 g59Var) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
