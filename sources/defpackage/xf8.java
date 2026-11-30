package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.UsersSelectActivity;
public final class xf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public xf8(q89 q89Var, pl4 pl4Var, y99 y99Var) {
        this.a = (byte) 7;
        this.c = q89Var;
        this.b = pl4Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((tlc) this.b).a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((yf8) obj).h = null;
                ((Runnable) obj2).run();
                return;
            case 1:
                ((an8) obj).v1 = false;
                ((nm8) obj2).setOffset(0.0f);
                super.onAnimationEnd(animator);
                return;
            case 2:
                on8 on8Var = (on8) obj;
                on8Var.C2 = false;
                on8Var.B2 = 1.0f;
                on8Var.n2.invalidate();
                Drawable drawable = (Drawable) obj2;
                if (drawable != null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
                    ofInt.addUpdateListener(new kk(this, drawable, (byte) 20));
                    ofInt.start();
                }
                super.onAnimationEnd(animator);
                return;
            case 3:
                wn8 wn8Var = (wn8) obj;
                PremiumPreviewFragment premiumPreviewFragment = wn8Var.n;
                ((tn8) obj2).setVisibility(8);
                for (int i = 0; i < premiumPreviewFragment.V.getChildCount(); i++) {
                    View childAt = premiumPreviewFragment.V.getChildAt(i);
                    if (childAt != wn8Var.e) {
                        childAt.setTranslationY(0.0f);
                    }
                }
                return;
            case 4:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    int i2 = ProfileStoriesView.t0;
                    if (kha.o() > 0) {
                        gl.X3(profileStoriesView);
                        gl.e3(new om8(profileStoriesView, (byte) 18), 180L);
                    }
                }
                profileStoriesView.a0 = 1.0f;
                profileStoriesView.invalidate();
                return;
            case 5:
                a69 a69Var = (a69) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    a69Var.t0.b(a69Var.A0, false);
                }
                a69Var.setRotationY(0.0f);
                a69Var.B0 = 1.0f;
                return;
            case 6:
                n89 n89Var = (n89) obj;
                lx6 lx6Var = n89Var.e;
                if (((ValueAnimator) lx6Var.h) != null) {
                    ((l99) lx6Var.e).W1 = false;
                    ArrayList arrayList = n89Var.b;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        View view = (View) obj3;
                        if (view instanceof ol5) {
                            ((ol5) view).b(false, true);
                        }
                        view.setTranslationY(0.0f);
                        ((a66) lx6Var.f).getClass();
                        y99.w0(view);
                        ((l99) lx6Var.e).removeView(view);
                        a0f a0fVar = (a0f) lx6Var.r;
                        if (a0fVar != null) {
                            a0fVar.d(view);
                        }
                    }
                    ((l99) lx6Var.e).setScrollEnabled(true);
                    ((l99) lx6Var.e).setVerticalScrollBarEnabled(true);
                    boolean z = g11.a;
                    int childCount = ((l99) lx6Var.e).getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt2 = ((l99) lx6Var.e).getChildAt(i4);
                        if (childAt2 instanceof ol5) {
                            ((ol5) childAt2).b(false, false);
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
                        if (view2 instanceof ol5) {
                            ((ol5) view2).b(false, false);
                        }
                        view2.setTranslationY(0.0f);
                    }
                    o89 o89Var = n89Var.d;
                    if (o89Var != null) {
                        o89Var.E();
                    }
                    a0f a0fVar2 = (a0f) lx6Var.r;
                    if (a0fVar2 != null) {
                        a0fVar2.a();
                    }
                    ((SparseArray) lx6Var.s).clear();
                    lx6Var.h = null;
                    return;
                }
                return;
            case 7:
                pl4 pl4Var = (pl4) obj2;
                pl4Var.setAlpha(1.0f);
                y99.w0(pl4Var);
                q89 q89Var = (q89) obj;
                q89Var.c.remove(pl4Var);
                q89Var.a.removeView(pl4Var);
                return;
            case 8:
                super.onAnimationEnd(animator);
                q89 q89Var2 = (q89) ((w32) obj).d;
                q89Var2.g.remove((AnimatorSet) obj2);
                if (q89Var2.g.isEmpty()) {
                    q89Var2.b.clear();
                    q89Var2.d = true;
                    q89Var2.a.invalidate();
                    return;
                }
                return;
            case 9:
                gj9 gj9Var = (gj9) obj;
                gj9Var.F = false;
                gj9Var.w.setAlpha(1.0f);
                gj9Var.w.p2.setVisibility(0);
                gj9Var.y.s(gl.M(22.0f));
                gj9Var.y.setAlpha(255);
                ga2 ga2Var = gj9Var.s;
                ga2Var.e = true;
                ga2Var.invalidate();
                ((Runnable) obj2).run();
                return;
            case 10:
                ln9 ln9Var = (ln9) obj;
                ln9Var.b = true;
                ln9Var.f = null;
                View view3 = (View) obj2;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
            case 11:
                ui3 ui3Var = (ui3) obj;
                if (ui3Var.h != null) {
                    ui3Var.h = null;
                    ui3Var.n.e();
                    ((bj3) obj2).onTransitionAnimationEnd(true, false);
                    ui3Var.e = 1.0f;
                    ui3Var.g();
                    ui3Var.d(false);
                    return;
                }
                return;
            case 12:
                zb1 zb1Var = (zb1) obj;
                ((zr9) obj2).setDraw(true);
                if (zb1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zb1Var.getParent()).removeView(zb1Var);
                    return;
                }
                return;
            case 13:
                ff8 ff8Var = (ff8) obj2;
                if (ff8Var != null) {
                    ff8Var.a.v0(true, true);
                }
                ((SecretMediaViewer) obj).s = false;
                gl.d3(new jz9(this, (byte) 2));
                return;
            case 14:
                ((n3a) obj2).run();
                y3a y3aVar = (y3a) obj;
                n2a n2aVar = y3aVar.Y0;
                if (n2aVar != null) {
                    n2aVar.dismiss();
                    y3aVar.Y0 = null;
                    return;
                }
                return;
            case 15:
                l5a l5aVar = (l5a) obj;
                l5aVar.removeView((xd5) obj2);
                l5aVar.h.clear();
                l5aVar.b = null;
                l5aVar.c = false;
                ((m5a) l5aVar.n).b.setAllowDrawCursor(true);
                return;
            case 16:
                oaa oaaVar = (oaa) obj;
                try {
                    ((WindowManager) obj2).removeViewImmediate(oaaVar.B);
                } catch (Exception unused) {
                }
                x9a x9aVar = oaaVar.C;
                if (x9aVar != null) {
                    gl.r(x9aVar);
                    return;
                }
                return;
            case 17:
                k6b k6bVar = (k6b) obj;
                k6bVar.b = 0.0f;
                k6bVar.invalidate();
                ((hx9) obj2).invalidate();
                return;
            case 18:
                l5a l5aVar2 = (l5a) obj;
                l5aVar2.removeView((xd5) obj2);
                l5aVar2.h.clear();
                l5aVar2.b = null;
                l5aVar2.c = false;
                lcb lcbVar = (lcb) l5aVar2.n;
                lcbVar.b.setAllowDrawCursor(true);
                acb acbVar = lcbVar.h;
                if (acbVar != null) {
                    acbVar.run();
                }
                if (lcbVar.M) {
                    lcbVar.fullScroll(130);
                    lcbVar.M = false;
                    return;
                }
                return;
            case 19:
                aib aibVar = (aib) obj;
                aibVar.b.remove((zhb) obj2);
                aibVar.i();
                return;
            case 20:
                tec tecVar = (tec) obj;
                tecVar.removeView((xd5) obj2);
                tecVar.e = null;
                tecVar.a = null;
                tecVar.b = false;
                UsersSelectActivity usersSelectActivity = tecVar.f;
                usersSelectActivity.c.setAllowDrawCursor(true);
                if (usersSelectActivity.Q.isEmpty()) {
                    usersSelectActivity.c.t(true, true);
                    return;
                }
                return;
            case 21:
                ((tlc) obj2).c();
                return;
            case 22:
                ((Runnable) obj2).run();
                enc encVar = (enc) obj;
                encVar.f0.setScaleX(1.15f);
                encVar.f0.setScaleY(1.15f);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) encVar.f0.getLayoutParams();
                marginLayoutParams.leftMargin = gl.M(10.0f);
                marginLayoutParams.rightMargin = gl.M(10.0f);
                encVar.f0.setVisibility(8);
                return;
            case 23:
                TextView textView = ((xpc) obj).d;
                textView.setText((String) obj2);
                textView.setTranslationY(0.0f);
                textView.setAlpha(1.0f);
                return;
            case 24:
                ((xpc) obj).removeView((wpc) obj2);
                return;
            default:
                ((t4d) obj2).a.d(1.0f);
                p4d.e((View) obj);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 21:
                ((tlc) this.b).b();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public xf8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xf8(Object obj, View view, byte b) {
        this.a = b;
        this.b = obj;
        this.c = view;
    }
}
