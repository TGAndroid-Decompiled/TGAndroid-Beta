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
public final class z88 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public z88(hf9 hf9Var, qo4 qo4Var, pg9 pg9Var) {
        this.a = (byte) 9;
        this.c = hf9Var;
        this.b = qo4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((ktc) this.b).a();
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
                swa swaVar = (swa) obj;
                swaVar.setVisibility(8);
                swaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ah8 ah8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = ah8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                ah8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet = ah8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = ah8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                ah8Var.h = true;
                ah8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                ah8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ah8Var, ah8Var.F, 0.0f, 1.0f));
                ah8Var.s.setDuration(250L);
                ah8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                ah8Var.s.addListener(new yg8(ah8Var, (byte) 0));
                ah8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(f73.g);
                photoViewer.B2.addListener(new b48(this, (byte) 12));
                photoViewer.B2.start();
                return;
            case 2:
                ((qm8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((rt8) obj).r1 = false;
                ((ft8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                eu8 eu8Var = (eu8) obj;
                eu8Var.y2 = false;
                eu8Var.x2 = 1.0f;
                eu8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new fl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                mu8 mu8Var = (mu8) obj;
                PremiumPreviewFragment premiumPreviewFragment = mu8Var.n;
                ((ju8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != mu8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 6:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (goa.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new i49(profileStoriesView, (byte) 1), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                uc9 uc9Var = (uc9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    uc9Var.t0.b(uc9Var.A0, false);
                }
                uc9Var.setRotationY(0.0f);
                uc9Var.B0 = 1.0f;
                return;
            case 8:
                ef9 ef9Var = (ef9) obj;
                k27 k27Var = ef9Var.e;
                if (((ValueAnimator) k27Var.g) != null) {
                    ((dg9) k27Var.e).W1 = false;
                    ArrayList arrayList = ef9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof yq5) {
                            ((yq5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((nb6) k27Var.f).getClass();
                        pg9.w0(view);
                        ((dg9) k27Var.e).removeView(view);
                        s8f s8fVar = (s8f) k27Var.i;
                        if (s8fVar != null) {
                            s8fVar.d(view);
                        }
                    }
                    ((dg9) k27Var.e).setScrollEnabled(true);
                    ((dg9) k27Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = o21.a;
                    int childCount = ((dg9) k27Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((dg9) k27Var.e).getChildAt(i4);
                        if (childAt2 instanceof yq5) {
                            ((yq5) childAt2).b(false, false);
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
                        if (view2 instanceof yq5) {
                            ((yq5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    ff9 ff9Var = ef9Var.d;
                    if (ff9Var != null) {
                        ff9Var.E();
                    }
                    s8f s8fVar2 = (s8f) k27Var.i;
                    if (s8fVar2 != null) {
                        s8fVar2.a();
                    }
                    ((SparseArray) k27Var.j).clear();
                    k27Var.g = null;
                    return;
                }
                return;
            case 9:
                qo4 qo4Var = (qo4) obj2;
                qo4Var.setAlpha(1.0f);
                pg9.w0(qo4Var);
                hf9 hf9Var = (hf9) obj;
                hf9Var.c.remove(qo4Var);
                hf9Var.a.removeView(qo4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                hf9 hf9Var2 = (hf9) ((e52) obj).d;
                hf9Var2.g.remove((AnimatorSet) obj2);
                if (hf9Var2.g.isEmpty()) {
                    hf9Var2.b.clear();
                    hf9Var2.d = true;
                    hf9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                tp9 tp9Var = (tp9) obj;
                tp9Var.F = false;
                tp9Var.w.setAlpha(1.0f);
                tp9Var.w.p2.setVisibility(0);
                tp9Var.y.s(bm.M(22.0f));
                tp9Var.y.setAlpha(255);
                ac2 ac2Var = tp9Var.s;
                ac2Var.e = true;
                ac2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                yt9 yt9Var = (yt9) obj;
                yt9Var.b = true;
                yt9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                gl3 gl3Var = (gl3) obj;
                if (gl3Var.h != null) {
                    gl3Var.h = null;
                    gl3Var.n.e();
                    ((nl3) obj2).onTransitionAnimationEnd(true, false);
                    gl3Var.e = 1.0f;
                    gl3Var.g();
                    gl3Var.d(false);
                    return;
                }
                return;
            case 14:
                kd1 kd1Var = (kd1) obj;
                ((ny9) obj2).setDraw(true);
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    return;
                }
                return;
            case 15:
                yl8 yl8Var = (yl8) obj2;
                if (yl8Var != null) {
                    yl8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                bm.f3(new iv9(this, (byte) 17));
                return;
            case 16:
                ((aaa) obj2).run();
                maa maaVar = (maa) obj;
                a9a a9aVar = maaVar.Y0;
                if (a9aVar != null) {
                    a9aVar.dismiss();
                    maaVar.Y0 = null;
                    return;
                }
                return;
            case 17:
                yba ybaVar = (yba) obj;
                ybaVar.removeView((ij5) obj2);
                ybaVar.h.clear();
                ybaVar.b = null;
                ybaVar.c = false;
                ((zba) ybaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                aha ahaVar = (aha) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(ahaVar.C);
                } catch (Exception unused) {
                }
                ty9 ty9Var = ahaVar.D;
                if (ty9Var != null) {
                    bm.r(ty9Var);
                    return;
                }
                return;
            case 19:
                sdb sdbVar = (sdb) obj;
                sdbVar.b = 0.0f;
                sdbVar.invalidate();
                ((u3a) obj2).invalidate();
                return;
            case 20:
                yba ybaVar2 = (yba) obj;
                ybaVar2.removeView((ij5) obj2);
                ybaVar2.h.clear();
                ybaVar2.b = null;
                ybaVar2.c = false;
                vjb vjbVar = (vjb) ybaVar2.n;
                vjbVar.b.setAllowDrawCursor(true);
                jjb jjbVar = vjbVar.h;
                if (jjbVar != null) {
                    jjbVar.run();
                }
                if (vjbVar.M) {
                    vjbVar.fullScroll(130);
                    vjbVar.M = false;
                    return;
                }
                return;
            case 21:
                lpb lpbVar = (lpb) obj;
                lpbVar.b.remove((kpb) obj2);
                lpbVar.i();
                return;
            case 22:
                jmc jmcVar = (jmc) obj;
                jmcVar.removeView((ij5) obj2);
                jmcVar.e = null;
                jmcVar.a = null;
                jmcVar.b = false;
                UsersSelectActivity usersSelectActivity = jmcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((ktc) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                wuc wucVar = (wuc) obj;
                wucVar.f0.setScaleX(1.15f);
                wucVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) wucVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(10.0f);
                marginLayoutParams.rightMargin = bm.M(10.0f);
                wucVar.f0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((oxc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((oxc) obj).removeView((nxc) obj2);
                return;
            default:
                ycd ycdVar = (ycd) obj2;
                ycdVar.a.d(1.0f);
                ucd.e((View) obj, ycdVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((swa) obj).setVisibility(0);
                return;
            case 23:
                ((ktc) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public z88(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public z88(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
