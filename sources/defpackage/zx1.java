package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.utils.code.highlight.PrismaHighlighter;
public final class zx1 implements ok, mn0, du5, cua, dua, f05, fz4, re, x7f, f93 {
    public final byte a;

    public zx1(byte b) {
        this.a = b;
    }

    public static wl2 a() {
        InputStream open = a.b.getAssets().open("grammars.dat");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = open.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    open.close();
                    return new wl2(new PrismaHighlighter(byteArray));
                }
            }
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void d(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof pa9) {
            pa9 pa9Var = (pa9) s;
            pa9Var.L(0);
            pa9Var.stop();
            pa9Var.P(false, 0.0f);
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override
    public final boolean b(uu6 uu6Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(uu6Var);
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((j32) obj).setLoadProgress(f);
                return;
            case 6:
                ((o32) obj).setSwipeOffsetY(f);
                return;
            case 21:
                hm2 hm2Var = (hm2) obj;
                hm2Var.Q1 = f;
                if (hm2Var.getParent() != null) {
                    ((View) hm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 23:
                hm2 hm2Var2 = (hm2) obj;
                hm2Var2.R1 = f;
                if (hm2Var2.getParent() != null) {
                    ((View) hm2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                hm2 hm2Var3 = (hm2) obj;
                hm2Var3.S1 = f;
                if (hm2Var3.getParent() != null) {
                    ((View) hm2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                hm2 hm2Var4 = (hm2) obj;
                hm2Var4.T1 = f;
                if (hm2Var4.getParent() != null) {
                    ((View) hm2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final h93 createDataSource() {
        return new ty(a.b);
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        return aje.q1(0.94f, aje.u0(aje.A8, wieVar));
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((j32) obj).c;
            case 5:
                return ((o32) obj).getSwipeOffsetY();
            case 20:
                return ((hm2) obj).Q1;
            case 22:
                return ((hm2) obj).R1;
            case 24:
                return ((hm2) obj).S1;
            default:
                return ((hm2) obj).T1;
        }
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return ki6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 7:
                eua euaVar = o32.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 9:
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
                return;
        }
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
