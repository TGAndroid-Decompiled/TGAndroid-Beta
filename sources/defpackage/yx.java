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
        n0a n0aVar;
        h8a h8aVar;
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
                    pd2 pd2Var = (pd2) obj;
                    if (pd2Var != null) {
                        pd2Var.invalidate();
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
                pie pieVar = ((bb2) obj2).S;
                if (this.b) {
                    i = 0;
                }
                pieVar.setVisibility(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setTranslationY(0.0f);
                }
                return;
            case 3:
                super.onAnimationEnd(animator);
                c73 c73Var = (c73) obj2;
                c73Var.F.remove((ValueAnimator) obj);
                c73Var.a(this.b);
                return;
            case 4:
                og5 og5Var = (og5) obj2;
                cf5 cf5Var = og5Var.r4;
                nh5 nh5Var = (nh5) obj;
                if (nh5Var != null) {
                    nh5Var.f = false;
                }
                ex7.f(og5Var.m1.a).j(og5Var.R4);
                og5Var.Q4 = false;
                boolean z = this.b;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                og5Var.V3 = f;
                og5Var.S3.n = f;
                if (!z) {
                    og5Var.K4.setAlpha(0);
                    og5Var.N0();
                    if (og5Var.W3.getParent() != null) {
                        og5Var.b.removeView(og5Var.W3);
                    }
                    og5Var.W3 = null;
                    cf5Var.setVisibility(8);
                    og5Var.X3 = false;
                    og5Var.Q1.X = true;
                    og5Var.T3.setVisibility(8);
                    if (og5Var.k2) {
                        og5Var.k2 = false;
                        og5Var.z0(true);
                    }
                    nh5 nh5Var2 = og5Var.N4;
                    if (nh5Var2 != null) {
                        nh5Var2.a.setRoundCorners(0.0f);
                    }
                } else {
                    cf5Var.setAlpha(1.0f);
                    cf5Var.setScaleX(1.0f);
                    cf5Var.setScaleY(1.0f);
                    cf5Var.setTranslationX(0.0f);
                    cf5Var.setTranslationY(0.0f);
                }
                og5Var.E0();
                og5Var.b.invalidate();
                og5Var.k1.invalidate();
                og5Var.I1.invalidate();
                return;
            case 5:
                nh5 nh5Var3 = (nh5) obj2;
                nh5 nh5Var4 = (nh5) obj;
                nh5Var4.setScaleX(1.0f);
                nh5Var4.setScaleY(1.0f);
                nh5Var4.setAlpha(1.0f);
                if (this.b) {
                    nh5Var3.y.removeView(nh5Var4);
                    nh5Var3.e();
                }
                nh5Var4.setVisibility(8);
                return;
            case 6:
                axa axaVar = (axa) obj;
                kp6 kp6Var = (kp6) obj2;
                if (!kp6Var.N && this.b) {
                    kp6Var.b2(true, true);
                }
                axaVar.setVisibility(8);
                axaVar.g();
                axaVar.setX(0.0f);
                return;
            case 7:
                ns8 ns8Var = (ns8) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                ns8Var.H = f2;
                ns8Var.c.invalidate();
                ns8Var.d.invalidate();
                ns8Var.e();
                fs8 fs8Var = (fs8) obj;
                if (fs8Var != null) {
                    fs8Var.run();
                    return;
                }
                return;
            case 8:
                t99 t99Var = (t99) obj2;
                if (t99Var.a0 == animator) {
                    t99Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    return;
                }
                return;
            case 9:
                ba9 ba9Var = (ba9) obj2;
                ba9Var.u0();
                pa9 pa9Var = ba9Var.d;
                if (!this.b) {
                    f2 = 0.0f;
                }
                pa9Var.setReveal(f2);
                ((Runnable) obj).run();
                return;
            case 10:
                ((c1a) obj2).S.n0 = null;
                if (!this.b && (n0aVar = (n0a) obj) != null) {
                    n0aVar.run();
                    return;
                }
                return;
            case 11:
                l4a l4aVar = (l4a) obj2;
                if (this.b) {
                    f3 = 1.0f;
                }
                l4aVar.r = f3;
                l4aVar.H.setScaleX(nm.V1(0.8f, 1.0f, f3));
                l4aVar.H.setScaleY(nm.V1(0.8f, 1.0f, l4aVar.r));
                l4aVar.H.setAlpha(l4aVar.r);
                l4aVar.s.invalidate();
                l4aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    nm.h3(runnable);
                    return;
                }
                return;
            case 12:
                i8a i8aVar = (i8a) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                i8aVar.s = f2;
                i8aVar.b.invalidate();
                i8aVar.c.invalidate();
                i8aVar.e();
                TextView textView = i8aVar.H;
                if (textView != null) {
                    textView.setAlpha(i8aVar.s);
                }
                if (i8aVar.W) {
                    i8aVar.R.invalidate();
                }
                if (!i8aVar.W && (h8aVar = i8aVar.R) != null && h8aVar.getSeekBarWaveform() != null) {
                    z8a seekBarWaveform = i8aVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = i8aVar.s;
                    pd2 pd2Var2 = seekBarWaveform.n;
                    if (pd2Var2 != null) {
                        pd2Var2.invalidate();
                    }
                }
                c8a c8aVar = (c8a) obj;
                if (c8aVar != null) {
                    c8aVar.run();
                    return;
                }
                return;
            case 13:
                oib oibVar = (oib) obj2;
                t1 t1Var = oibVar.c;
                if (this.b) {
                    f3 = 1.0f;
                }
                oibVar.H = f3;
                t1Var.setAlpha(f3);
                t1Var.setScaleX(nm.V1(0.9f, 1.0f, oibVar.H));
                t1Var.setScaleY(nm.V1(0.9f, 1.0f, oibVar.H));
                oibVar.b.invalidate();
                iib iibVar = (iib) obj;
                if (iibVar != null) {
                    nm.h3(iibVar);
                    return;
                }
                return;
            case 14:
                ((rlb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                return;
            default:
                pre preVar = (pre) obj2;
                if (!this.b) {
                    f2 = 0.0f;
                }
                preVar.y = f2;
                preVar.b.invalidate();
                preVar.c.invalidate();
                preVar.e();
                f18 f18Var = (f18) obj;
                if (f18Var != null) {
                    f18Var.run();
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
