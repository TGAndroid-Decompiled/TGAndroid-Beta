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
public final class xs7 implements ed, xe3, vqa, wqa, yz7, nq5, hu7, yl0, rv7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, lw4 {
    public final byte a;

    public xs7(byte b) {
        this.a = b;
    }

    public static NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font h(Object obj) {
        return (Font) obj;
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 12:
                return gl.o1("fonts/rmedium.ttf");
            case 13:
                return gl.o1("fonts/rmediumitalic.ttf");
            case 14:
                return Typeface.create("serif", 1);
            case 15:
                return gl.o1("fonts/rcondensedbold.ttf");
            case 16:
                return gl.o1("fonts/rmono.ttf");
            default:
                return gl.o1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final void b(Object obj, float f) {
        oy7 oy7Var = (oy7) obj;
        switch (this.a) {
            case 6:
                oy7Var.f = f;
                if (!oy7Var.E || oy7Var.G) {
                    oy7Var.c.setStrokeWidth(gl.S1(oy7Var.w, oy7Var.x, f));
                    oy7Var.f();
                }
                oy7Var.invalidate();
                return;
            case 7:
            default:
                oy7Var.s = f;
                oy7Var.f();
                return;
            case 8:
                oy7Var.n = f;
                if (!oy7Var.E || oy7Var.G) {
                    oy7Var.f();
                }
                oy7Var.invalidate();
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        o69 y;
        if (z && !z2 && (y = imageReceiver.y()) != null) {
            y.start();
        }
    }

    @Override
    public final String c(int i) {
        if (i == 0) {
            return ue6.M0(2131753784, null);
        }
        if (i == 1) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.j(j);
    }

    @Override
    public final void d(Object obj, jw4 jw4Var, int[] iArr) {
        ArrayList arrayList;
        cc8 cc8Var = (cc8) obj;
        dp dpVar = cc8Var.e;
        if (!dpVar.q(jw4Var, new yb8(cc8Var, (byte) 1)) && cc8Var.d != null) {
            return;
        }
        byte b = cc8Var.E;
        if (b != 1 && b != 2 && b != 10 && cc8Var.F) {
            arrayList = (ArrayList) dpVar.d;
        } else {
            arrayList = (ArrayList) dpVar.e;
        }
        cc8Var.d = arrayList;
        FrameLayout frameLayout = cc8Var.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        qb9 qb9Var = cc8Var.r;
        if (qb9Var != null && qb9Var.getEmptyView() == null) {
            cc8Var.r.setEmptyView(cc8Var.x);
        }
        c30 c30Var = cc8Var.s;
        if (c30Var != null) {
            c30Var.f();
        }
        cc8Var.h = false;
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
        oy7 oy7Var = (oy7) obj;
        switch (this.a) {
            case 5:
                return oy7Var.f;
            case 6:
            default:
                return oy7Var.s;
            case 7:
                return oy7Var.n;
        }
    }

    @Override
    public final int l(vsb vsbVar, boolean z) {
        Bitmap bitmap = t39.a;
        return (((int) rw6.d(and.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 2:
                hdVar.dismiss();
                return;
            case 3:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zvc());
                    return;
                }
                return;
            case 27:
                hdVar.dismiss();
                return;
            default:
                hdVar.dismiss();
                return;
        }
    }

    @Override
    public final void run(long j) {
        PeerConnectionFactory.e(j);
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void f(k19 k19Var) {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
