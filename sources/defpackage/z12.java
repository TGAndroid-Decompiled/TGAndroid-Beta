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
public final class z12 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public z12(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof yd2) {
                    ((yd2) view).getTransitionParams().i = false;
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
                final iz izVar = (iz) obj3;
                u22 u22Var = (u22) obj4;
                if (u22Var.z2 == animator) {
                    a22 a22Var = u22Var.j1;
                    i22 i22Var = u22Var.H1;
                    Float valueOf = Float.valueOf(1.0f);
                    a22Var.getClass();
                    a22Var.a(i22Var, valueOf);
                    u22Var.i2.b(0.0f);
                    final float M = bm.M(78.0f);
                    l1b l1bVar = new l1b(new to4(M));
                    m1b m1bVar = new m1b(0.0f);
                    l1bVar.m = m1bVar;
                    m1bVar.a(0.75f);
                    l1bVar.m.b(500.0f);
                    l1bVar.b(new sv3() {
                        @Override
                        public final void a(l1b l1bVar2, float f, float f2) {
                            izVar.o = f / M;
                            ((u22) z12.this.e).d.invalidate();
                        }
                    });
                    final cs0 cs0Var = (cs0) obj2;
                    final i22 i22Var2 = (i22) obj;
                    l1bVar.a(new rv3() {
                        @Override
                        public final void a(l1b l1bVar2, boolean z, float f, float f2) {
                            u22 u22Var2 = (u22) z12.this.e;
                            if (u22Var2.z2 != l1bVar2) {
                                return;
                            }
                            iz izVar2 = izVar;
                            izVar2.m = false;
                            izVar2.o = 0.0f;
                            u22Var2.I1.setTranslationY(0.0f);
                            u22Var2.I1.u();
                            u22Var2.d.invalidate();
                            cs0Var.run();
                            i22Var2.setTranslationY(0.0f);
                            u22Var2.u1();
                        }
                    });
                    u22Var.z2 = l1bVar;
                    l1bVar.h();
                    return;
                }
                return;
            case 1:
                cj9 cj9Var = (cj9) obj3;
                bd2 bd2Var = (bd2) obj4;
                View view = (View) obj2;
                if (view instanceof yd2) {
                    ((yd2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (bd2Var.y.remove(cj9Var)) {
                    bd2Var.u(cj9Var);
                    bd2Var.G();
                    return;
                }
                return;
            case 2:
                ((cj9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                mk3 mk3Var = (mk3) obj4;
                rn3 rn3Var = (rn3) obj3;
                mk3Var.d(rn3Var.a);
                ArrayList arrayList = mk3Var.y;
                arrayList.remove(rn3Var.a);
                mk3Var.A();
                mk3Var.d(rn3Var.b);
                arrayList.remove(rn3Var.b);
                mk3Var.A();
                return;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                il4 il4Var = (il4) obj4;
                cj9 cj9Var2 = (cj9) obj3;
                il4Var.d(cj9Var2);
                il4Var.A.remove(cj9Var2);
                il4Var.G();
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
                profileActivity.f0.setProgressToExpand(0.0f);
                profileActivity.a.setLayerType(0, null);
                runnable.run();
                if (profileActivity.J1 == 2) {
                    profileActivity.J1 = (byte) 1;
                    profileActivity.f0.setForegroundAlpha(1.0f);
                    profileActivity.Y.setVisibility(8);
                    profileActivity.o0.setAlpha(1.0f);
                    profileActivity.o0.L();
                    profileActivity.o0.setVisibility(0);
                }
                profileActivity.a5 = null;
                profileActivity.b5 = 0.0f;
                profileActivity.c5 = null;
                profileActivity.Z.invalidate();
                profileActivity.n5 = null;
                profileActivity.m5 = null;
                profileActivity.fragmentView.invalidate();
                return;
            case 5:
                ((kua) obj4).u1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((gta) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    return;
                }
                return;
            default:
                zzc zzcVar = (zzc) obj4;
                TextView[] textViewArr = zzcVar.a;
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
                zzcVar.f = false;
                CharSequence charSequence = zzcVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        zzcVar.e(true);
                    } else {
                        textViewArr[1].setText(zzcVar.e);
                        zzcVar.a(textViewArr[0], textViewArr[1], new hsc(this, (byte) 21));
                    }
                    zzcVar.e = null;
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
