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
public final class z02 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public z02(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof hc2) {
                    ((hc2) view).getTransitionParams().i = false;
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
                final uz uzVar = (uz) obj3;
                s12 s12Var = (s12) obj4;
                if (s12Var.C2 == animator) {
                    a12 a12Var = s12Var.m1;
                    g12 g12Var = s12Var.K1;
                    Float valueOf = Float.valueOf(1.0f);
                    a12Var.getClass();
                    a12Var.a(g12Var, valueOf);
                    s12Var.l2.b(0.0f);
                    final float M = pm.M(78.0f);
                    ata ataVar = new ata(new dn4(M));
                    bta btaVar = new bta(0.0f);
                    ataVar.m = btaVar;
                    btaVar.a(0.75f);
                    ataVar.m.b(500.0f);
                    ataVar.b(new qu3() {
                        @Override
                        public final void a(ata ataVar2, float f, float f2) {
                            uzVar.o = f / M;
                            ((s12) z02.this.e).d.invalidate();
                        }
                    });
                    final is0 is0Var = (is0) obj2;
                    final g12 g12Var2 = (g12) obj;
                    ataVar.a(new pu3() {
                        @Override
                        public final void a(ata ataVar2, boolean z, float f, float f2) {
                            s12 s12Var2 = (s12) z02.this.e;
                            if (s12Var2.C2 != ataVar2) {
                                return;
                            }
                            uz uzVar2 = uzVar;
                            uzVar2.m = false;
                            uzVar2.o = 0.0f;
                            s12Var2.L1.setTranslationY(0.0f);
                            s12Var2.L1.u();
                            s12Var2.d.invalidate();
                            is0Var.run();
                            g12Var2.setTranslationY(0.0f);
                            s12Var2.u1();
                        }
                    });
                    s12Var.C2 = ataVar;
                    ataVar.h();
                    return;
                }
                return;
            case 1:
                rc9 rc9Var = (rc9) obj3;
                jb2 jb2Var = (jb2) obj4;
                View view = (View) obj2;
                if (view instanceof hc2) {
                    ((hc2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (jb2Var.y.remove(rc9Var)) {
                    jb2Var.u(rc9Var);
                    jb2Var.G();
                    return;
                }
                return;
            case 2:
                ((rc9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                kj3 kj3Var = (kj3) obj4;
                mm3 mm3Var = (mm3) obj3;
                kj3Var.d(mm3Var.a);
                ArrayList arrayList = kj3Var.y;
                arrayList.remove(mm3Var.a);
                kj3Var.A();
                kj3Var.d(mm3Var.b);
                arrayList.remove(mm3Var.b);
                kj3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                uj4 uj4Var = (uj4) obj4;
                rc9 rc9Var2 = (rc9) obj3;
                uj4Var.d(rc9Var2);
                uj4Var.A.remove(rc9Var2);
                uj4Var.G();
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
                ((tla) obj4).x1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((wka) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                evf evfVar = (evf) obj4;
                TextView[] textViewArr = evfVar.a;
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
                evfVar.f = false;
                CharSequence charSequence = evfVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        evfVar.e(true);
                    } else {
                        textViewArr[1].setText(evfVar.e);
                        evfVar.a(textViewArr[0], textViewArr[1], new tof(this, (byte) 14));
                    }
                    evfVar.e = null;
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
