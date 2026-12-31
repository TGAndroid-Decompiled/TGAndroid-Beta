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
public final class zw1 implements qk, gn0, xq5, fpa, gpa, qx4, qw4, te, sjf, r73 {
    public final byte a;

    public zw1(byte b) {
        this.a = b;
    }

    public static kk2 a() {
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
                    return new kk2(new PrismaHighlighter(byteArray));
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

    public static void b(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static void f(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof a79) {
            a79 a79Var = (a79) s;
            a79Var.L(0);
            a79Var.stop();
            a79Var.P(false, 0.0f);
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.a) {
            case 4:
                ((g22) obj).setLoadProgress(f);
                return;
            case 6:
                ((l22) obj).setSwipeOffsetY(f);
                return;
            case 21:
                vk2 vk2Var = (vk2) obj;
                vk2Var.Q1 = f;
                if (vk2Var.getParent() != null) {
                    ((View) vk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 23:
                vk2 vk2Var2 = (vk2) obj;
                vk2Var2.R1 = f;
                if (vk2Var2.getParent() != null) {
                    ((View) vk2Var2.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                vk2 vk2Var3 = (vk2) obj;
                vk2Var3.S1 = f;
                if (vk2Var3.getParent() != null) {
                    ((View) vk2Var3.getParent()).invalidate();
                    return;
                }
                return;
            default:
                vk2 vk2Var4 = (vk2) obj;
                vk2Var4.T1 = f;
                if (vk2Var4.getParent() != null) {
                    ((View) vk2Var4.getParent()).invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final t73 createDataSource() {
        return new py(a.b);
    }

    @Override
    public final boolean d(ds6 ds6Var) {
        switch (this.a) {
            case 8:
                return false;
            default:
                return ChatAttachAlertPhotoLayout.V1.containsValue(ds6Var);
        }
    }

    @Override
    public final int e(wue wueVar, boolean z) {
        return ave.q1(0.94f, ave.u0(ave.A8, wueVar));
    }

    @Override
    public final float get(Object obj) {
        switch (this.a) {
            case 3:
                return ((g22) obj).c;
            case 5:
                return ((l22) obj).getSwipeOffsetY();
            case 20:
                return ((vk2) obj).Q1;
            case 22:
                return ((vk2) obj).R1;
            case 24:
                return ((vk2) obj).S1;
            default:
                return ((vk2) obj).T1;
        }
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        if (num.intValue() == 0) {
            return rf6.H(',', "Stars", num2.intValue());
        }
        return String.valueOf(num2);
    }

    @Override
    public final Object k(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 7:
                hpa hpaVar = l22.f0;
                return Boolean.FALSE;
            default:
                return CheckBoxBase.K;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 9:
                bfVar.dismiss();
                return;
            default:
                bfVar.dismiss();
                return;
        }
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
