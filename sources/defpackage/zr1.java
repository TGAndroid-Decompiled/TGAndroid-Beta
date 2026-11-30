package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;
public final class zr1 implements cg8, ni1 {
    public final cv1 a;

    public zr1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final TextureView D() {
        return this.a.M8;
    }

    @Override
    public final void J(y57 y57Var) {
        cv1 cv1Var;
        Bitmap bitmap;
        if (y57Var == null) {
            return;
        }
        if (MediaController.z().H(y57Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                cv1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (cv1Var.A0.getChildAt(i) instanceof ec2) {
                    ec2 ec2Var = (ec2) this.a.A0.getChildAt(i);
                    if (ec2Var.getMessageObject() != null && ec2Var.getMessageObject().e1() == y57Var.e1()) {
                        km m = ec2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                yr1 yr1Var = this.a.Ua;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                eg8 eg8Var = yr1Var.d;
                                if (eg8Var == null) {
                                    bitmap = null;
                                } else {
                                    bitmap = eg8Var.b.getBitmap(width, height);
                                }
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                yc4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            cv1Var.d6(true);
            MediaController z = MediaController.z();
            cv1 cv1Var2 = this.a;
            z.t0(cv1Var2.M8, cv1Var2.L8, cv1Var2.J8, true);
        }
        this.a.A0.invalidate();
    }

    @Override
    public final void f0(boolean z) {
        ga2 ga2Var = this.a.U;
        ga2Var.e = !z;
        ga2Var.invalidate();
    }

    @Override
    public final void k(y57 y57Var) {
        cv1 cv1Var = this.a;
        cv1Var.A0.L0(true);
        cv1Var.A0.F0();
        if (MediaController.z().H(y57Var)) {
            cv1Var.m1.removeView(cv1Var.J8);
            cv1Var.J8 = null;
            cv1Var.M8 = null;
            cv1Var.L8 = null;
        }
        for (int i = 0; i < cv1Var.A0.getChildCount(); i++) {
            if (cv1Var.A0.getChildAt(i) instanceof ec2) {
                ec2 ec2Var = (ec2) cv1Var.A0.getChildAt(i);
                if (ec2Var.getMessageObject() != null && ec2Var.getMessageObject().e1() == y57Var.e1()) {
                    ec2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override
    public final void m0(RectF rectF) {
        rectF.set(this.a.U.r.S.m);
    }

    @Override
    public final View x0() {
        return this.a.U;
    }
}
