package defpackage;

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
public final class xr7 implements fd, ce3, spa, tpa, xy7, rp5, gt7, nl0, qu7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, pv4 {
    public final byte a;

    public xr7(byte b) {
        this.a = b;
    }

    public static NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font g(Object obj) {
        return (Font) obj;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        return a7d.b;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 12:
                return hl.o1("fonts/rmedium.ttf");
            case 13:
                return hl.o1("fonts/rmediumitalic.ttf");
            case 14:
                return Typeface.create("serif", 1);
            case 15:
                return hl.o1("fonts/rcondensedbold.ttf");
            case 16:
                return hl.o1("fonts/rmono.ttf");
            default:
                return hl.o1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void b(Object obj, nv4 nv4Var, int[] iArr) {
        ArrayList arrayList;
        bb8 bb8Var = (bb8) obj;
        ep epVar = bb8Var.e;
        if (!epVar.q(nv4Var, new xa8(bb8Var, (byte) 1)) && bb8Var.d != null) {
            return;
        }
        byte b = bb8Var.E;
        if (b != 1 && b != 2 && b != 10 && bb8Var.F) {
            arrayList = (ArrayList) epVar.d;
        } else {
            arrayList = (ArrayList) epVar.e;
        }
        bb8Var.d = arrayList;
        FrameLayout frameLayout = bb8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ra9 ra9Var = bb8Var.r;
        if (ra9Var != null && ra9Var.getEmptyView() == null) {
            bb8Var.r.setEmptyView(bb8Var.x);
        }
        s20 s20Var = bb8Var.s;
        if (s20Var != null) {
            s20Var.f();
        }
        bb8Var.h = false;
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return xd6.M0(2131753784, null);
        }
        if (i == 1) {
            return xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void d(Object obj, float f) {
        nx7 nx7Var = (nx7) obj;
        switch (this.a) {
            case 6:
                nx7Var.f = f;
                if (!nx7Var.E || nx7Var.G) {
                    nx7Var.c.setStrokeWidth(hl.S1(nx7Var.w, nx7Var.x, f));
                    nx7Var.f();
                }
                nx7Var.invalidate();
                return;
            case 7:
            default:
                nx7Var.s = f;
                nx7Var.f();
                return;
            case 8:
                nx7Var.n = f;
                if (!nx7Var.E || nx7Var.G) {
                    nx7Var.f();
                }
                nx7Var.invalidate();
                return;
        }
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 23:
                PeerConnection.lambda$dispose$48(j);
                return;
            default:
                PeerConnectionFactory.n(j);
                return;
        }
    }

    @Override
    public final float get(Object obj) {
        nx7 nx7Var = (nx7) obj;
        switch (this.a) {
            case 5:
                return nx7Var.f;
            case 6:
            default:
                return nx7Var.s;
            case 7:
                return nx7Var.n;
        }
    }

    @Override
    public final int k(trb trbVar, boolean z) {
        Bitmap bitmap = t29.a;
        return (((int) uv6.d(zld.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.e(j);
    }

    @Override
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 2:
                idVar.dismiss();
                return;
            case 3:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zuc());
                    return;
                }
                return;
            case 27:
                idVar.dismiss();
                return;
            default:
                idVar.dismiss();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        p59 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final void i(k09 k09Var) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
