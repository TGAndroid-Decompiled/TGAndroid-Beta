package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class ws7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ws7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xs7 xs7Var = (xs7) obj;
                xs7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xs7Var.invalidate();
                return;
            case 1:
                jz7 jz7Var = (jz7) obj;
                jz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jz7Var.invalidate();
                return;
            case 2:
                yz7 yz7Var = (yz7) obj;
                yz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz7Var.invalidate();
                return;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue);
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * gl.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 4:
                o38 o38Var = ((h38) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o38Var.b0 = floatValue2;
                o38Var.h(floatValue2);
                return;
            case 5:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((va8) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-gl.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * gl.M(4.0f));
                return;
            case 6:
                ((nc8) obj).a();
                return;
            case 7:
                PhotoViewer photoViewer = ((wg8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 8:
                PhotoViewer photoViewer2 = ((wg8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 9:
                ((PhotoViewer) ((yg8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 10:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 11:
                ((mh8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                si8 si8Var = (si8) obj;
                si8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                si8Var.f();
                return;
            case 13:
                ej8 ej8Var = (ej8) obj;
                ej8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ej8Var.invalidate();
                return;
            case 14:
                ln2 ln2Var = (ln2) obj;
                ln2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln2Var.invalidate();
                return;
            case 15:
                fp8 fp8Var = (fp8) obj;
                fp8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fp8Var.f.invalidate();
                dp8 dp8Var = fp8Var.h;
                if (dp8Var != null) {
                    dp8Var.invalidate();
                    return;
                }
                return;
            case 16:
                ar8 ar8Var = (ar8) obj;
                ar8Var.getClass();
                ar8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ar8Var.e();
                return;
            case 17:
                zq8 zq8Var = (zq8) obj;
                zq8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zq8Var.invalidate();
                return;
            case 18:
                ppc ppcVar = (ppc) obj;
                ppcVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                ws8 ws8Var = ppcVar.c;
                ws8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M * ppcVar.F));
                ws8Var.requestLayout();
                return;
            case 19:
                ((tu8) obj).G.a.invalidate();
                return;
            case 20:
                ProfileActivity profileActivity = ((zv8) obj).y2;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.J3();
                return;
            case 21:
                qw8 qw8Var = (qw8) obj;
                float[] fArr = qw8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                qw8Var.G = animatedFraction;
                qw8Var.e(true, gl.T1(animatedFraction, fArr));
                return;
            case 22:
                rw8 rw8Var = (rw8) obj;
                float T1 = gl.T1(valueAnimator.getAnimatedFraction(), rw8Var.e);
                ProfileActivity profileActivity2 = rw8Var.n;
                sqa sqaVar = profileActivity2.U0;
                if (sqaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - T1;
                    sqaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                rw8Var.setScaleX(T1);
                rw8Var.setScaleY(T1);
                rw8Var.setAlpha(T1);
                return;
            case 23:
                sx8 sx8Var = (sx8) obj;
                sx8Var.I.E = gl.S1(sx8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 24:
                zz8 zz8Var = (zz8) obj;
                zz8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz8Var.b();
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                bv8 bv8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                bv8Var.S = floatValue4;
                bv8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                i29 i29Var = (i29) obj;
                i29Var.E = gl.T1(valueAnimator.getAnimatedFraction(), i29Var.F);
                i29Var.h.setTextColor(yn2.f(i29Var.E, etb.w0(null, etb.z6, false), etb.w0(null, etb.q6, false)));
                return;
            case 27:
                d49 d49Var = (d49) obj;
                d49Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d49Var.invalidate();
                return;
            case 28:
                ((l49) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                v79 v79Var = (v79) obj;
                v79Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v79Var.invalidate();
                return;
        }
    }
}
