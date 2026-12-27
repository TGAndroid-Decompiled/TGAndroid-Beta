package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;
public final class y32 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public y32(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = (View) this.c;
                view.setTranslationY(0.0f);
                if (view instanceof wf2) {
                    ((wf2) view).getTransitionParams().i = false;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                final n00 n00Var = (n00) obj3;
                t42 t42Var = (t42) obj4;
                if (t42Var.C2 == animator) {
                    z32 z32Var = t42Var.m1;
                    h42 h42Var = t42Var.K1;
                    Float valueOf = Float.valueOf(1.0f);
                    z32Var.getClass();
                    z32Var.a(h42Var, valueOf);
                    t42Var.l2.b(0.0f);
                    final float M = an.M(78.0f);
                    z8b z8bVar = new z8b(new mt4(M));
                    a9b a9bVar = new a9b(0.0f);
                    z8bVar.m = a9bVar;
                    a9bVar.a(0.75f);
                    z8bVar.m.b(500.0f);
                    z8bVar.b(new gz3() {
                        @Override
                        public final void a(z8b z8bVar2, float f, float f2) {
                            n00Var.o = f / M;
                            ((t42) y32.this.e).d.invalidate();
                        }
                    });
                    final pt0 pt0Var = (pt0) obj2;
                    final h42 h42Var2 = (h42) obj;
                    z8bVar.a(new fz3() {
                        @Override
                        public final void a(z8b z8bVar2, boolean z, float f, float f2) {
                            t42 t42Var2 = (t42) y32.this.e;
                            if (t42Var2.C2 != z8bVar2) {
                                return;
                            }
                            n00 n00Var2 = n00Var;
                            n00Var2.m = false;
                            n00Var2.o = 0.0f;
                            t42Var2.L1.setTranslationY(0.0f);
                            t42Var2.L1.u();
                            t42Var2.d.invalidate();
                            pt0Var.run();
                            h42Var2.setTranslationY(0.0f);
                            t42Var2.u1();
                        }
                    });
                    t42Var.C2 = z8bVar;
                    z8bVar.h();
                    return;
                }
                return;
            case 1:
                pp9 pp9Var = (pp9) obj3;
                ye2 ye2Var = (ye2) obj4;
                View view = (View) obj2;
                if (view instanceof wf2) {
                    ((wf2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (ye2Var.y.remove(pp9Var)) {
                    ye2Var.u(pp9Var);
                    ye2Var.G();
                    return;
                }
                return;
            case 2:
                ((pp9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                yn3 yn3Var = (yn3) obj4;
                dr3 dr3Var = (dr3) obj3;
                yn3Var.d(dr3Var.a);
                ArrayList arrayList = yn3Var.y;
                arrayList.remove(dr3Var.a);
                yn3Var.A();
                yn3Var.d(dr3Var.b);
                arrayList.remove(dr3Var.b);
                yn3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                aq4 aq4Var = (aq4) obj4;
                pp9 pp9Var2 = (pp9) obj3;
                aq4Var.d(pp9Var2);
                aq4Var.A.remove(pp9Var2);
                aq4Var.G();
                return;
            case 4:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj3;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                t7 t7Var = (t7) obj2;
                if (t7Var != null) {
                    t7Var.setAlpha(1.0f);
                }
                if (profileActivity.fragmentView == null) {
                    runnable.run();
                    return;
                }
                profileActivity.i0.setProgressToExpand(0.0f);
                profileActivity.a.setLayerType(0, null);
                runnable.run();
                if (profileActivity.M1 == 2) {
                    profileActivity.M1 = (byte) 1;
                    profileActivity.i0.setForegroundAlpha(1.0f);
                    profileActivity.b0.setVisibility(8);
                    profileActivity.r0.setAlpha(1.0f);
                    profileActivity.r0.L();
                    profileActivity.r0.setVisibility(0);
                }
                profileActivity.i5 = null;
                profileActivity.j5 = 0.0f;
                profileActivity.k5 = null;
                profileActivity.c0.invalidate();
                profileActivity.v5 = null;
                profileActivity.u5 = null;
                profileActivity.fragmentView.invalidate();
                return;
            case 5:
                ((s1b) obj4).x1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((o0b) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                use useVar = (use) obj4;
                TextView[] textViewArr = useVar.a;
                View view4 = (View) obj3;
                view4.setVisibility(8);
                view4.setAlpha(1.0f);
                view4.setTranslationY(0.0f);
                view4.setScaleY(1.0f);
                view4.setScaleX(1.0f);
                View view5 = (View) obj2;
                view5.setAlpha(1.0f);
                view5.setTranslationY(0.0f);
                view5.setVisibility(0);
                view5.setScaleY(1.0f);
                view5.setScaleX(1.0f);
                Runnable runnable2 = (Runnable) obj;
                if (runnable2 != null) {
                    runnable2.run();
                }
                useVar.f = false;
                CharSequence charSequence = useVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        useVar.e(true);
                    } else {
                        textViewArr[1].setText(useVar.e);
                        useVar.a(textViewArr[0], textViewArr[1], new mre(this, (byte) 6));
                    }
                    useVar.e = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
            case 2:
            case 3:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
