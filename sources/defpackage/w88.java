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
public final class w88 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public w88(ef9 ef9Var, oo4 oo4Var, mg9 mg9Var) {
        this.a = (byte) 9;
        this.c = ef9Var;
        this.b = oo4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 23:
                ((ctc) this.b).a();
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
                pwa pwaVar = (pwa) obj;
                pwaVar.setVisibility(8);
                pwaVar.setX(0.0f);
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                xg8 xg8Var = photoViewer.D1;
                Bitmap bitmap = (Bitmap) obj2;
                ImageReceiver imageReceiver = xg8Var.e;
                if (bitmap != null) {
                    z = true;
                } else {
                    z = false;
                }
                xg8Var.f = z;
                imageReceiver.f0(bitmap);
                imageReceiver.o0(0, 0, false);
                AnimatorSet animatorSet = xg8Var.s;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = xg8Var.w;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                xg8Var.h = true;
                xg8Var.n = 1.0f;
                AnimatorSet animatorSet3 = new AnimatorSet();
                xg8Var.s = animatorSet3;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(xg8Var, xg8Var.F, 0.0f, 1.0f));
                xg8Var.s.setDuration(250L);
                xg8Var.s.setInterpolator(new OvershootInterpolator(1.01f));
                xg8Var.s.addListener(new vg8(xg8Var, (byte) 0));
                xg8Var.s.start();
                AnimatorSet animatorSet4 = new AnimatorSet();
                photoViewer.B2 = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(photoViewer.A2, photoViewer.d4, 0.0f));
                photoViewer.B2.setDuration(85L);
                photoViewer.B2.setInterpolator(f73.g);
                photoViewer.B2.addListener(new x38(this, (byte) 12));
                photoViewer.B2.start();
                return;
            case 2:
                ((nm8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 3:
                ((ot8) obj).r1 = false;
                ((ct8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 4:
                bu8 bu8Var = (bu8) obj;
                bu8Var.y2 = false;
                bu8Var.x2 = 1.0f;
                bu8Var.j2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new fl(this, drawable, (byte) 23));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 5:
                ju8 ju8Var = (ju8) obj;
                PremiumPreviewFragment premiumPreviewFragment = ju8Var.n;
                ((gu8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != ju8Var.e) {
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
                    if (doa.o() > 0) {
                        bm.Z3(profileStoriesView);
                        bm.g3(new f49(profileStoriesView, (byte) 1), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 7:
                rc9 rc9Var = (rc9) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    rc9Var.t0.b(rc9Var.A0, false);
                }
                rc9Var.setRotationY(0.0f);
                rc9Var.B0 = 1.0f;
                return;
            case 8:
                bf9 bf9Var = (bf9) obj;
                h27 h27Var = bf9Var.e;
                if (((ValueAnimator) h27Var.g) != null) {
                    ((ag9) h27Var.e).W1 = false;
                    ArrayList arrayList = bf9Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof wq5) {
                            ((wq5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((lb6) h27Var.f).getClass();
                        mg9.w0(view);
                        ((ag9) h27Var.e).removeView(view);
                        i8f i8fVar = (i8f) h27Var.i;
                        if (i8fVar != null) {
                            i8fVar.d(view);
                        }
                    }
                    ((ag9) h27Var.e).setScrollEnabled(true);
                    ((ag9) h27Var.e).setVerticalScrollBarEnabled(true);
                    boolean z2 = o21.a;
                    int childCount = ((ag9) h27Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((ag9) h27Var.e).getChildAt(i4);
                        if (childAt2 instanceof wq5) {
                            ((wq5) childAt2).b(false, false);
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
                        if (view2 instanceof wq5) {
                            ((wq5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    cf9 cf9Var = bf9Var.d;
                    if (cf9Var != null) {
                        cf9Var.E();
                    }
                    i8f i8fVar2 = (i8f) h27Var.i;
                    if (i8fVar2 != null) {
                        i8fVar2.a();
                    }
                    ((SparseArray) h27Var.j).clear();
                    h27Var.g = null;
                    return;
                }
                return;
            case 9:
                oo4 oo4Var = (oo4) obj2;
                oo4Var.setAlpha(1.0f);
                mg9.w0(oo4Var);
                ef9 ef9Var = (ef9) obj;
                ef9Var.c.remove(oo4Var);
                ef9Var.a.removeView(oo4Var);
                return;
            case 10:
                super.onAnimationEnd(animator);
                ef9 ef9Var2 = (ef9) ((e52) obj).d;
                ef9Var2.g.remove((AnimatorSet) obj2);
                if (ef9Var2.g.isEmpty()) {
                    ef9Var2.b.clear();
                    ef9Var2.d = true;
                    ef9Var2.a.invalidate();
                    return;
                }
                return;
            case 11:
                pp9 pp9Var = (pp9) obj;
                pp9Var.F = false;
                pp9Var.w.setAlpha(1.0f);
                pp9Var.w.p2.setVisibility(0);
                pp9Var.y.s(bm.M(22.0f));
                pp9Var.y.setAlpha(255);
                ac2 ac2Var = pp9Var.s;
                ac2Var.e = true;
                ac2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 12:
                vt9 vt9Var = (vt9) obj;
                vt9Var.b = true;
                vt9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 13:
                fl3 fl3Var = (fl3) obj;
                if (fl3Var.h != null) {
                    fl3Var.h = null;
                    fl3Var.n.e();
                    ((ml3) obj2).onTransitionAnimationEnd(true, false);
                    fl3Var.e = 1.0f;
                    fl3Var.g();
                    fl3Var.d(false);
                    return;
                }
                return;
            case 14:
                kd1 kd1Var = (kd1) obj;
                ((ky9) obj2).setDraw(true);
                if (kd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) kd1Var.getParent()).removeView(kd1Var);
                    return;
                }
                return;
            case 15:
                vl8 vl8Var = (vl8) obj2;
                if (vl8Var != null) {
                    vl8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                bm.f3(new fv9(this, (byte) 17));
                return;
            case 16:
                ((x9a) obj2).run();
                jaa jaaVar = (jaa) obj;
                x8a x8aVar = jaaVar.Y0;
                if (x8aVar != null) {
                    x8aVar.dismiss();
                    jaaVar.Y0 = null;
                    return;
                }
                return;
            case 17:
                vba vbaVar = (vba) obj;
                vbaVar.removeView((gj5) obj2);
                vbaVar.h.clear();
                vbaVar.b = null;
                vbaVar.c = false;
                ((wba) vbaVar.n).b.setAllowDrawCursor(true);
                return;
            case 18:
                xga xgaVar = (xga) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(xgaVar.C);
                } catch (Exception unused) {
                }
                ty9 ty9Var = xgaVar.D;
                if (ty9Var != null) {
                    bm.r(ty9Var);
                    return;
                }
                return;
            case 19:
                pdb pdbVar = (pdb) obj;
                pdbVar.b = 0.0f;
                pdbVar.invalidate();
                ((r3a) obj2).invalidate();
                return;
            case 20:
                vba vbaVar2 = (vba) obj;
                vbaVar2.removeView((gj5) obj2);
                vbaVar2.h.clear();
                vbaVar2.b = null;
                vbaVar2.c = false;
                ojb ojbVar = (ojb) vbaVar2.n;
                ojbVar.b.setAllowDrawCursor(true);
                cjb cjbVar = ojbVar.h;
                if (cjbVar != null) {
                    cjbVar.run();
                }
                if (ojbVar.M) {
                    ojbVar.fullScroll(130);
                    ojbVar.M = false;
                    return;
                }
                return;
            case 21:
                epb epbVar = (epb) obj;
                epbVar.b.remove((dpb) obj2);
                epbVar.i();
                return;
            case 22:
                cmc cmcVar = (cmc) obj;
                cmcVar.removeView((gj5) obj2);
                cmcVar.e = null;
                cmcVar.a = null;
                cmcVar.b = false;
                UsersSelectActivity usersSelectActivity = cmcVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.u(true, true);
                    return;
                }
                return;
            case 23:
                ((ctc) obj2).c();
                return;
            case 24:
                ((Runnable) obj2).run();
                ouc oucVar = (ouc) obj;
                oucVar.f0.setScaleX(1.15f);
                oucVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) oucVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(10.0f);
                marginLayoutParams.rightMargin = bm.M(10.0f);
                oucVar.f0.setVisibility(8);
                return;
            case 25:
                TextView textView = ((gxc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 26:
                ((gxc) obj).removeView((fxc) obj2);
                return;
            default:
                pcd pcdVar = (pcd) obj2;
                pcdVar.a.d(1.0f);
                lcd.e((View) obj, pcdVar);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pwa) obj).setVisibility(0);
                return;
            case 23:
                ((ctc) obj).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public w88(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public w88(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
