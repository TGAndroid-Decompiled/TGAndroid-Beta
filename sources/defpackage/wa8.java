package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;
public final class wa8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public wa8(hg9 hg9Var, lp4 lp4Var, nh9 nh9Var) {
        this.a = (byte) 10;
        this.c = hg9Var;
        this.b = lp4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((xjf) this.b).a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                axa axaVar = (axa) obj;
                axaVar.setVisibility(8);
                axaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                li8 li8Var = photoViewer.G1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = li8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                li8Var.f = z;
                imageReceiver.d0(bitmap);
                imageReceiver.m0(0, 0, false);
                AnimatorSet animatorSet = li8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = li8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                li8Var.h = true;
                li8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                li8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(li8Var, li8Var.I, 0.0f, 1.0f));
                li8Var.s.setDuration(250L);
                li8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                li8Var.s.addListener(new ji8(li8Var, (byte) 0));
                li8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.E2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.D2, photoViewer.g4, 0.0f));
                photoViewer.E2.setDuration(85L);
                photoViewer.E2.setInterpolator(i63.g);
                photoViewer.E2.addListener(new my7(this, (byte) 15));
                photoViewer.E2.start();
                return;
            case 2:
                ((zn8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((dv8) obj).u1 = false;
                ((qu8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                pv8 pv8Var = (pv8) obj;
                pv8Var.B2 = false;
                pv8Var.A2 = 1.0f;
                pv8Var.m2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new rl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                yv8 yv8Var = (yv8) obj;
                PremiumPreviewFragment premiumPreviewFragment = yv8Var.n;
                ((wv8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.Y.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.Y.getChildAt(i);
                    if (childAt != yv8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 6:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.w0;
                    if (apa.o() > 0) {
                        nm.c4(profileStoriesView);
                        nm.i3(new gz8(profileStoriesView, (byte) 12), 180L);
                    }
                }
                profileStoriesView.d0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                zd9 zd9Var = (zd9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    zd9Var.w0.b(zd9Var.D0, false);
                }
                zd9Var.setRotationY(0.0f);
                zd9Var.E0 = 1.0f;
                return;
            case 8:
                if9 if9Var = (if9) obj2;
                if9Var.setLayerType(0, null);
                ((jf9) obj).d.removeView(if9Var);
                return;
            case 9:
                eg9 eg9Var = (eg9) obj;
                t37 t37Var = eg9Var.e;
                if (((ValueAnimator) t37Var.g) != null) {
                    ((ch9) t37Var.e).Z1 = false;
                    ArrayList arrayList = eg9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof er5) {
                            ((er5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((xb6) t37Var.f).getClass();
                        nh9.w0(view);
                        ((ch9) t37Var.e).removeView(view);
                        rzh rzhVar = (rzh) t37Var.i;
                        if (rzhVar != null) {
                            rzhVar.d(view);
                        }
                    }
                    ((ch9) t37Var.e).setScrollEnabled(true);
                    ((ch9) t37Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = z21.a;
                    int childCount = ((ch9) t37Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((ch9) t37Var.e).getChildAt(i4);
                        if (childAt2 instanceof er5) {
                            ((er5) childAt2).b(false, false);
                        }
                        childAt2.setTranslationY(0.0f);
                    }
                    ArrayList arrayList2 = (ArrayList) obj2;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj4 = arrayList2.get(i5);
                        i5++;
                        View view2 = (View) obj4;
                        if (view2 instanceof er5) {
                            ((er5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    fg9 fg9Var = eg9Var.d;
                    if (fg9Var != null) {
                        fg9Var.E();
                    }
                    rzh rzhVar2 = (rzh) t37Var.i;
                    if (rzhVar2 != null) {
                        rzhVar2.a();
                    }
                    ((SparseArray) t37Var.j).clear();
                    t37Var.g = null;
                    return;
                }
                return;
            case 10:
                lp4 lp4Var = (lp4) obj2;
                lp4Var.setAlpha(1.0f);
                nh9.w0(lp4Var);
                hg9 hg9Var = (hg9) obj;
                hg9Var.c.remove(lp4Var);
                hg9Var.a.removeView(lp4Var);
                return;
            case 11:
                super.onAnimationEnd(animator);
                hg9 hg9Var2 = (hg9) ((z42) obj).d;
                hg9Var2.g.remove((AnimatorSet) obj2);
                if (hg9Var2.g.isEmpty()) {
                    hg9Var2.b.clear();
                    hg9Var2.d = true;
                    hg9Var2.a.invalidate();
                    return;
                }
                return;
            case 12:
                qq9 qq9Var = (qq9) obj;
                qq9Var.I = false;
                qq9Var.w.setAlpha(1.0f);
                qq9Var.w.s2.setVisibility(0);
                qq9Var.y.s(nm.M(22.0f));
                qq9Var.y.setAlpha(255);
                ub2 ub2Var = qq9Var.s;
                ub2Var.e = true;
                ub2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 13:
                tu9 tu9Var = (tu9) obj;
                tu9Var.b = true;
                tu9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 14:
                ul3 ul3Var = (ul3) obj;
                if (ul3Var.h != null) {
                    ul3Var.h = null;
                    ul3Var.n.e();
                    ((bm3) obj2).onTransitionAnimationEnd(true, false);
                    ul3Var.e = 1.0f;
                    ul3Var.g();
                    ul3Var.d(false);
                    return;
                }
                return;
            case 15:
                nd1 nd1Var = (nd1) obj;
                ((uz9) obj2).setDraw(true);
                if (nd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) nd1Var.getParent()).removeView(nd1Var);
                    return;
                }
                return;
            case 16:
                gn8 gn8Var = (gn8) obj2;
                if (gn8Var != null) {
                    gn8Var.a.t0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                nm.h3(new um9(this, (byte) 28));
                return;
            case 17:
                ((gba) obj2).run();
                qba qbaVar = (qba) obj;
                gaa gaaVar = qbaVar.b1;
                if (gaaVar != null) {
                    gaaVar.dismiss();
                    qbaVar.b1 = null;
                    return;
                }
                return;
            case 18:
                xca xcaVar = (xca) obj;
                xcaVar.removeView((rj5) obj2);
                xcaVar.h.clear();
                xcaVar.b = null;
                xcaVar.c = false;
                ((yca) xcaVar.n).b.setAllowDrawCursor(true);
                return;
            case 19:
                wha whaVar = (wha) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(whaVar.C);
                } catch (Exception unused) {
                }
                t8a t8aVar = whaVar.D;
                if (t8aVar != null) {
                    nm.r(t8aVar);
                    return;
                }
                return;
            case 20:
                pdb pdbVar = (pdb) obj;
                pdbVar.b = 0.0f;
                pdbVar.invalidate();
                ((w4a) obj2).invalidate();
                return;
            case 21:
                xca xcaVar2 = (xca) obj;
                xcaVar2.removeView((rj5) obj2);
                xcaVar2.h.clear();
                xcaVar2.b = null;
                xcaVar2.c = false;
                ujb ujbVar = (ujb) xcaVar2.n;
                ujbVar.b.setAllowDrawCursor(true);
                jjb jjbVar = ujbVar.h;
                if (jjbVar != null) {
                    jjbVar.run();
                }
                if (ujbVar.P) {
                    ujbVar.fullScroll(130);
                    ujbVar.P = false;
                    return;
                }
                return;
            case 22:
                wpb wpbVar = (wpb) obj;
                wpbVar.b.remove((vpb) obj2);
                wpbVar.i();
                return;
            case 23:
                hbf hbfVar = (hbf) obj;
                hbfVar.removeView((rj5) obj2);
                hbfVar.e = null;
                hbfVar.a = null;
                hbfVar.b = false;
                UsersSelectActivity usersSelectActivity = hbfVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.T.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 24:
                ((xjf) obj2).c();
                return;
            case 25:
                ((Runnable) obj2).run();
                jlf jlfVar = (jlf) obj;
                jlfVar.i0.setScaleX(1.15f);
                jlfVar.i0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jlfVar.i0.getLayoutParams();
                marginLayoutParams.leftMargin = nm.M(10.0f);
                marginLayoutParams.rightMargin = nm.M(10.0f);
                jlfVar.i0.setVisibility(8);
                return;
            case 26:
                TextView textView = ((bof) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 27:
                ((bof) obj).removeView((aof) obj2);
                return;
            default:
                m3g m3gVar = (m3g) obj2;
                m3gVar.a.d(1.0f);
                h3g.e((View) obj, m3gVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((axa) obj).setVisibility(0);
                return;
            case 24:
                ((xjf) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public wa8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public wa8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
