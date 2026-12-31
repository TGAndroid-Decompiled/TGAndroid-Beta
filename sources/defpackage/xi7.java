package defpackage;

import android.app.NotificationChannel;
import android.graphics.Bitmap;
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
public final class xi7 implements q9f, cp5, CallAudioDevice.SamplesCallback, gn0, te, lf3, fpa, gpa, w18, xq5, rv7 {
    public final byte a;

    public xi7(byte b) {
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
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a79 x;
        if (z && !z2 && (x = imageReceiver.x()) != null) {
            x.start();
        }
    }

    @Override
    public final Typeface a() {
        switch (this.a) {
            case 21:
                return pm.r1("fonts/rmedium.ttf");
            case 22:
                return pm.r1("fonts/rmediumitalic.ttf");
            case 23:
                return Typeface.create("serif", 1);
            case 24:
                return pm.r1("fonts/rcondensedbold.ttf");
            case 25:
                return pm.r1("fonts/rmono.ttf");
            default:
                return pm.r1("fonts/mw_bold.ttf");
        }
    }

    @Override
    public final Object apply(Object obj) {
        cj7 cj7Var = (cj7) obj;
        cj7Var.getClass();
        t19 t19Var = l19.a;
        t19Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            t19Var.b(cj7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final String b(int i) {
        if (i == 0) {
            return rf6.M0(2131753753, null);
        }
        if (i == 1) {
            return rf6.a0("AutoLockInTime", null, 2131753752, rf6.G(1, "Minutes", new Object[0]));
        }
        if (i == 2) {
            return rf6.a0("AutoLockInTime", null, 2131753752, rf6.G(5, "Minutes", new Object[0]));
        }
        if (i == 3) {
            return rf6.a0("AutoLockInTime", null, 2131753752, rf6.G(1, "Hours", new Object[0]));
        }
        if (i == 4) {
            return rf6.a0("AutoLockInTime", null, 2131753752, rf6.G(5, "Hours", new Object[0]));
        }
        return "";
    }

    @Override
    public final void c(Object obj, float f) {
        m08 m08Var = (m08) obj;
        switch (this.a) {
            case 15:
                m08Var.f = f;
                if (!m08Var.H || m08Var.J) {
                    m08Var.c.setStrokeWidth(pm.V1(m08Var.w, m08Var.x, f));
                    m08Var.f();
                }
                m08Var.invalidate();
                return;
            case 16:
            default:
                m08Var.s = f;
                m08Var.f();
                return;
            case 17:
                m08Var.n = f;
                if (!m08Var.H || m08Var.J) {
                    m08Var.f();
                }
                m08Var.invalidate();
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
    public final int e(wue wueVar, boolean z) {
        switch (this.a) {
            case 5:
                boolean e = a3i.e(262144);
                float f = 0.85f;
                if (z) {
                    if (!e) {
                        f = 0.76f;
                    }
                } else if (e) {
                    f = 0.9f;
                }
                return u3h.n(f, ave.u0(ave.X5, wueVar), ave.u0(ave.Il, wueVar));
            default:
                Bitmap bitmap = g49.a;
                return (((int) zo6.e(oqg.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
        }
    }

    @Override
    public final float get(Object obj) {
        m08 m08Var = (m08) obj;
        switch (this.a) {
            case 14:
                return m08Var.f;
            case 15:
            default:
                return m08Var.s;
            case 16:
                return m08Var.n;
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 11:
                bfVar.dismiss();
                return;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new wzf());
                    return;
                }
                return;
        }
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void g(x19 x19Var) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
