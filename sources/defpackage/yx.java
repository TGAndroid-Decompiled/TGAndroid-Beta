package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class yx extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;
    public final Object d;

    public yx(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 8:
                this.b = true;
                return;
            case 9:
            default:
                super.onAnimationCancel(animator);
                return;
            case 10:
                this.b = true;
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        uy9 uy9Var;
        m6a m6aVar;
        byte b = this.a;
        int i = 8;
        float f2 = 1.0f;
        float f3 = 0.0f;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ay ayVar = (ay) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                ayVar.y = f2;
                if (!ayVar.n) {
                    ayVar.A();
                }
                ayVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                ayVar.r();
                return;
            case 1:
                yv1 yv1Var = (yv1) obj2;
                if (!this.b) {
                    Bitmap bitmap = yv1Var.a9;
                    if (bitmap != null) {
                        yv1Var.b9 = null;
                        yv1Var.c9 = null;
                        bitmap.recycle();
                        yv1Var.a9 = null;
                    }
                    od2 od2Var = (od2) obj;
                    if (od2Var != null) {
                        od2Var.invalidate();
                    }
                    yv1Var.ac(null);
                    yv1Var.l9 = null;
                    yv1Var.q1.invalidate();
                    yv1Var.E0.invalidate();
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                tfe tfeVar = ((ab2) obj2).S;
                if (this.b) {
                    i = 0;
                }
                tfeVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                b73 b73Var = (b73) obj2;
                b73Var.F.remove((ValueAnimator) obj);
                b73Var.a(this.b);
                return;
            case 4:
                mg5 mg5Var = (mg5) obj2;
                af5 af5Var = mg5Var.r4;
                lh5 lh5Var = (lh5) obj;
                if (lh5Var != null) {
                    lh5Var.f = false;
                }
                yv7.f(mg5Var.m1.a).j(mg5Var.R4);
                mg5Var.Q4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                mg5Var.V3 = f;
                mg5Var.S3.n = f;
                if (!z) {
                    mg5Var.K4.setAlpha(0);
                    mg5Var.N0();
                    if (mg5Var.W3.getParent() != null) {
                        mg5Var.b.removeView(mg5Var.W3);
                    }
                    mg5Var.W3 = null;
                    af5Var.setVisibility(8);
                    mg5Var.X3 = false;
                    mg5Var.Q1.X = true;
                    mg5Var.T3.setVisibility(8);
                    if (mg5Var.k2) {
                        mg5Var.k2 = false;
                        mg5Var.z0(true);
                    }
                    lh5 lh5Var2 = mg5Var.N4;
                    if (lh5Var2 != null) {
                        lh5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    af5Var.setAlpha(1.0f);
                    af5Var.setScaleX(1.0f);
                    af5Var.setScaleY(1.0f);
                    af5Var.setTranslationX(0.0f);
                    af5Var.setTranslationY(0.0f);
                }
                mg5Var.E0();
                mg5Var.b.invalidate();
                mg5Var.k1.invalidate();
                mg5Var.I1.invalidate();
                return;
            case 5:
                lh5 lh5Var3 = (lh5) obj2;
                lh5 lh5Var4 = (lh5) obj;
                lh5Var4.setScaleX(1.0f);
                lh5Var4.setScaleY(1.0f);
                lh5Var4.setAlpha(1.0f);
                if (this.b) {
                    lh5Var3.y.removeView(lh5Var4);
                    lh5Var3.e();
                }
                lh5Var4.setVisibility(8);
                return;
            case 6:
                fva fvaVar = (fva) obj;
                po6 po6Var = (po6) obj2;
                if (!po6Var.N && this.b) {
                    po6Var.b2(true, true);
                }
                fvaVar.setVisibility(8);
                fvaVar.g();
                fvaVar.setX(0.0f);
                return;
            case 7:
                vq8 vq8Var = (vq8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                vq8Var.H = f2;
                vq8Var.c.invalidate();
                vq8Var.d.invalidate();
                vq8Var.e();
                nq8 nq8Var = (nq8) obj;
                if (nq8Var != null) {
                    nq8Var.run();
                    return;
                }
                return;
            case 8:
                y79 y79Var = (y79) obj2;
                if (y79Var.a0 == animator) {
                    y79Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                i89 i89Var = (i89) obj2;
                i89Var.u0();
                w89 w89Var = i89Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                w89Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((jz9) obj2).S.n0 = null;
                if (!this.b && (uy9Var = (uy9) obj) != null) {
                    uy9Var.run();
                    return;
                }
                return;
            case 11:
                q2a q2aVar = (q2a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                q2aVar.r = f3;
                q2aVar.H.setScaleX(nm.V1(0.8f, 1.0f, f3));
                q2aVar.H.setScaleY(nm.V1(0.8f, 1.0f, q2aVar.r));
                q2aVar.H.setAlpha(q2aVar.r);
                q2aVar.s.invalidate();
                q2aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    nm.h3(runnable);
                    return;
                }
                return;
            case 12:
                n6a n6aVar = (n6a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                n6aVar.s = f2;
                n6aVar.b.invalidate();
                n6aVar.c.invalidate();
                n6aVar.e();
                TextView textView = n6aVar.H;
                if (textView != null) {
                    textView.setAlpha(n6aVar.s);
                }
                if (n6aVar.W) {
                    n6aVar.R.invalidate();
                }
                if (!n6aVar.W && (m6aVar = n6aVar.R) != null && m6aVar.getSeekBarWaveform() != null) {
                    d7a seekBarWaveform = n6aVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = n6aVar.s;
                    od2 od2Var2 = seekBarWaveform.n;
                    if (od2Var2 != null) {
                        od2Var2.invalidate();
                    }
                }
                h6a h6aVar = (h6a) obj;
                if (h6aVar != null) {
                    h6aVar.run();
                    return;
                }
                return;
            case 13:
                tgb tgbVar = (tgb) obj2;
                t1 t1Var = tgbVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                tgbVar.H = f3;
                t1Var.setAlpha(f3);
                t1Var.setScaleX(nm.V1(0.9f, 1.0f, tgbVar.H));
                t1Var.setScaleY(nm.V1(0.9f, 1.0f, tgbVar.H));
                tgbVar.b.invalidate();
                ngb ngbVar = (ngb) obj;
                if (ngbVar != null) {
                    nm.h3(ngbVar);
                    return;
                }
                return;
            case 14:
                ((xjb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                ooe ooeVar = (ooe) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                ooeVar.y = f2;
                ooeVar.b.invalidate();
                ooeVar.c.invalidate();
                ooeVar.e();
                dc8 dc8Var = (dc8) obj;
                if (dc8Var != null) {
                    dc8Var.run();
                    return;
                }
                return;
        }
    }

    public yx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public yx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
