package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wg5 extends e implements hq7 {
    public boolean E;
    public float F;
    public ValueAnimator G;
    public final String a;
    public final String b;
    public final String c;
    public final n9b d;
    public b6 e;
    public lr1 f;
    public FrameLayout h;
    public tg5 n;
    public hf7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public wg5(String str, trb trbVar) {
        super(null);
        setResourceProvider(trbVar);
        String str2 = "";
        String trim = (str == null ? "" : str).trim();
        if (!trim.startsWith("#") && !trim.startsWith("$")) {
            trim = "#".concat(trim);
        }
        int indexOf = trim.indexOf("@");
        if (indexOf > 0) {
            String substring = trim.substring(0, indexOf);
            this.b = substring;
            this.c = trim.substring(indexOf + 1);
            trim = substring;
        } else {
            this.b = trim;
            this.c = null;
        }
        if (!TextUtils.isEmpty(this.c)) {
            str2 = "@" + this.c;
        }
        this.a = trim.concat(str2);
        this.d = new n9b(this.currentAccount, this.c, trim);
    }

    public final int Y() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = hl.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void Z(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        jv1 jv1Var;
        fu fuVar;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = 0;
        float f4 = 0.0f;
        if (!z2) {
            this.E = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.F = f;
            tg5 tg5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            tg5Var.setScaleX(f2);
            tg5 tg5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            tg5Var2.setScaleY(f3);
            FrameLayout frameLayout = this.h;
            if (z) {
                f4 = 1.0f;
            }
            frameLayout.setAlpha(f4);
            FrameLayout frameLayout2 = this.h;
            if (!z) {
                i = 8;
            }
            frameLayout2.setVisibility(i);
            lr1 lr1Var = this.f;
            if (lr1Var != null && (jv1Var = lr1Var.a) != null && (fuVar = jv1Var.a4) != null) {
                fuVar.setScaleX(hl.S1(1.0f, 0.95f, this.F));
                this.f.a.a4.setScaleY(hl.S1(1.0f, 0.95f, this.F));
            }
        } else if (this.E == z) {
        } else {
            this.E = z;
            this.h.setVisibility(0);
            float f5 = this.F;
            if (z) {
                f4 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new ug5(this, (byte) 1));
            this.G.addListener(new vg5(this, z, (byte) 1));
            this.G.setDuration(320L);
            this.G.setInterpolator(v43.h);
            this.G.start();
        }
    }

    public final void a0(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hf7 hf7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            hf7Var.setVisibility(i);
            hf7 hf7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -hl.M(48.0f);
            }
            hf7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = hl.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = hl.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        hf7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -hl.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new vec((byte) 22, this, z)).setDuration(320L);
        v43 v43Var = v43.h;
        duration.setInterpolator(v43Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new ug5(this, (byte) 0));
        this.y.addListener(new vg5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(v43Var);
        this.y.start();
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        cpa cpaVar = this.simpleActionBar;
        String str = this.a;
        cpaVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = xrb.d6;
        vsb.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, rwe.e(-1, -1, 119));
        hl.w3(this.e, 0, Y(), 0, 0);
        fh5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        lr1 lr1Var = new lr1(context, getParentLayout(), bundle, (byte) 1);
        lr1Var.h = false;
        this.f = lr1Var;
        this.e.addView(lr1Var, rwe.e(-1, -1, 119));
        tg5 tg5Var = new tg5(this, context, new qma(null), this, new Object(), this.resourceProvider);
        this.n = tg5Var;
        if (tg5Var.getSearchOptionsItem() != null) {
            vsb.s(this.n.getSearchOptionsItem(), xrb.G6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.u0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        tg5 tg5Var2 = this.n;
        n9b n9bVar = this.d;
        tg5Var2.X1 = n9bVar;
        ila ilaVar = tg5Var2.f0;
        ilaVar.s = n9bVar;
        ilaVar.f();
        vma vmaVar = tg5Var2.g0;
        vmaVar.s = n9bVar;
        vmaVar.f();
        this.n.i1(0, eg0.e(hl.m) + hl.M(48.0f) + Y(), hl.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, rwe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        vsb.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(hl.o());
        this.w.setTextSize(1, 15.0f);
        vsb.X(this.w, xrb.qf, getResourceProvider());
        this.w.setText(xd6.G(n9bVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, rwe.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        vsb.h(xrb.d7, this.resourceProvider, view);
        this.s.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 55));
        this.h.addView(this.s, rwe.e(-1, 49, 87));
        this.e.addView(this.h, rwe.e(-1, -1, 119));
        hf7 hf7Var = new hf7(context, this.resourceProvider);
        this.r = hf7Var;
        int themedColor = getThemedColor(i);
        int i2 = xrb.i6;
        hf0 g0 = xrb.g0(themedColor, getThemedColor(i2));
        rsb M = vsb.M(i);
        rsb M2 = vsb.M(i2);
        trb resourceProvider = getResourceProvider();
        hf7Var.setBackground(g0);
        vsb.j(hf7Var, g0, M, M2, resourceProvider);
        this.r.setOnClickListener(new uc5(this, (byte) 8));
        a0(this.r.a(n9bVar), false);
        this.r.b(fh5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, rwe.e(-1, 48, 55));
        hl.w3(this.r, 0, Y(), 0, 0);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.i(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new dg0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        cpa cpaVar2 = this.simpleActionBar;
        cpaVar2.setBackground(baseSimpleGlass.a(cpaVar2));
        Z(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lr1 lr1Var;
        if (i == lq7.A5) {
            Object obj = objArr[0];
            n9b n9bVar = this.d;
            if (obj == n9bVar) {
                hf7 hf7Var = this.r;
                if (hf7Var != null) {
                    a0(hf7Var.a(n9bVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(xd6.G(n9bVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == lq7.I0 && (lr1Var = this.f) != null && lr1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            hf7 hf7Var2 = this.r;
            if (hf7Var2 != null) {
                hf7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (fn2.h(xrb.w0(null, xrb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        n9b n9bVar = this.d;
        arrayList.add(n9bVar);
        lq7.f(this.currentAccount).b(this, lq7.A5);
        lq7.f(this.currentAccount).b(this, lq7.I0);
        n9bVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        lq7.f(this.currentAccount).n(this, lq7.A5);
        lq7.f(this.currentAccount).n(this, lq7.I0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
