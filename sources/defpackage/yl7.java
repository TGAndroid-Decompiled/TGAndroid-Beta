package defpackage;

import android.app.NotificationChannel;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yl7 implements dye, hs5, CallAudioDevice.SamplesCallback, mn0, re, bh3, cua, dua, n48, du5, sy7 {
    public final byte a;

    public yl7(byte b) {
        this.a = b;
    }

    public static NotificationChannel f(Object obj) {
        return (NotificationChannel) obj;
    }

    public static Font h(Object obj) {
        return (Font) obj;
    }

    public static void i(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static void j(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        pa9 x;
        if (z && !z2 && (x = imageReceiver.x()) != null) {
            x.start();
        }
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return nm.r1("fonts/rmedium.ttf");
            case 23:
                return nm.r1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return nm.r1("fonts/rcondensedbold.ttf");
            case 26:
                return nm.r1("fonts/rmono.ttf");
            default:
                return nm.r1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final Object apply(Object obj) {
        dm7 dm7Var = (dm7) obj;
        dm7Var.getClass();
        j59 j59Var = a59.a;
        j59Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            j59Var.b(dm7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final String b(int i) {
        if (i == 0) {
            return ki6.M0(2131753753, null);
        }
        if (i == 1) {
            return ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final void c(Object obj, float f) {
        f38 f38Var = (f38) obj;
        switch (this.a) {
            case 16:
                f38Var.f = f;
                if (!f38Var.H || f38Var.J) {
                    f38Var.c.setStrokeWidth(nm.V1(f38Var.w, f38Var.x, f));
                    f38Var.f();
                }
                f38Var.invalidate();
                return;
            case 17:
            default:
                f38Var.s = f;
                f38Var.f();
                return;
            case 18:
                f38Var.n = f;
                if (!f38Var.H || f38Var.J) {
                    f38Var.f();
                }
                f38Var.invalidate();
                return;
        }
    }

    @Override
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 != 67 || i3 != 79 || i4 != 77 || (i5 != 77 && i != 2)) {
            if (i2 == 77 && i3 == 76 && i4 == 76) {
                if (i5 == 84 || i == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        boolean e = crh.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return ksg.n(f, aje.u0(aje.X5, wieVar), aje.u0(aje.Il, wieVar));
    }

    @Override
    public final float get(Object obj) {
        f38 f38Var = (f38) obj;
        switch (this.a) {
            case 15:
                return f38Var.f;
            case 16:
            default:
                return f38Var.s;
            case 17:
                return f38Var.n;
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 12:
                zeVar.dismiss();
                return;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new cof());
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(n59 n59Var) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
