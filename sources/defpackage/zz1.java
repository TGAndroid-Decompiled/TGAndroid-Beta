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
public final class zz1 implements cl, lo0, xz5, l4b, m4b, j45, j35, we, wwc, ic3 {
    public final byte a;

    public zz1(byte b) {
        this.a = b;
    }

    public static ro2 a() {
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
                    return new ro2(new PrismaHighlighter(byteArray));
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

    public static void e(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((m52) obj).setLoadProgress(f);
                return;
            case 6:
                ((r52) obj).setSwipeOffsetY(f);
                return;
            case 21:
                cp2 cp2Var = (cp2) obj;
                cp2Var.Q1 = f;
                if (cp2Var.getParent() != null) {
                    ((View) cp2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 23:
                cp2 cp2Var2 = (cp2) obj;
                cp2Var2.R1 = f;
                if (cp2Var2.getParent() != null) {
                    ((View) cp2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                cp2 cp2Var3 = (cp2) obj;
                cp2Var3.S1 = f;
                if (cp2Var3.getParent() != null) {
                    ((View) cp2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                cp2 cp2Var4 = (cp2) obj;
                cp2Var4.T1 = f;
                if (cp2Var4.getParent() != null) {
                    ((View) cp2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean c(l17 l17Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(l17Var);
        }
    }

    @Override
    public final kc3 createDataSource() {
        return new kz(a.b);
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((m52) obj).c;
            case 5:
                return ((r52) obj).getSwipeOffsetY();
            case 20:
                return ((cp2) obj).Q1;
            case 22:
                return ((cp2) obj).R1;
            case 24:
                return ((cp2) obj).S1;
            default:
                return ((cp2) obj).T1;
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return uo6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object l(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 7:
                n4b n4bVar = r52.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
        return d7c.q1(0.94f, d7c.u0(d7c.A8, z6cVar));
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof vi9) {
            vi9 vi9Var = (vi9) s;
            vi9Var.L(0);
            vi9Var.stop();
            vi9Var.P(false, 0.0f);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 9:
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
