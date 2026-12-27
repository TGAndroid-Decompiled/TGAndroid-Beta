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
public final class wq5 extends e implements a38 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final apb d;
    public b6 e;
    public au1 f;
    public FrameLayout h;
    public tq5 n;
    public nq7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public wq5(String str, krd krdVar) {
        super(null);
        setResourceProvider(krdVar);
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
        this.d = new apb(this.currentAccount, this.c, trim);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        n4b n4bVar = this.simpleActionBar;
        String str = this.a;
        n4bVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = ord.X5;
        qsd.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 18);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, tzg.e(-1, -1, 119));
        an.A3(this.e, 0, h0(), 0, 0);
        fr5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        au1 au1Var = new au1(context, getParentLayout(), bundle, (byte) 1);
        au1Var.h = false;
        this.f = au1Var;
        this.e.addView(au1Var, tzg.e(-1, -1, 119));
        tq5 tq5Var = new tq5(this, context, new k1b(null), this, new Object(), this.resourceProvider);
        this.n = tq5Var;
        if (tq5Var.getSearchOptionsItem() != null) {
            qsd.s(this.n.getSearchOptionsItem(), ord.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        tq5 tq5Var2 = this.n;
        apb apbVar = this.d;
        tq5Var2.K1 = apbVar;
        c0b c0bVar = tq5Var2.S;
        c0bVar.s = apbVar;
        c0bVar.f();
        this.n.o1(0, wi0.g(an.m) + an.M(48.0f) + h0(), an.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        qsd.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(an.o());
        this.w.setTextSize(1, 15.0f);
        qsd.X(this.w, ord.kf, getResourceProvider());
        this.w.setText(qo6.G(apbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, tzg.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        qsd.h(ord.X6, this.resourceProvider, view);
        this.s.addView(view, tzg.a(-1.0f, 1.0f / an.p, 55));
        this.h.addView(this.s, tzg.e(-1, 49, 87));
        this.e.addView(this.h, tzg.e(-1, -1, 119));
        nq7 nq7Var = new nq7(context, this.resourceProvider);
        this.r = nq7Var;
        int themedColor = getThemedColor(i);
        int i2 = ord.c6;
        e4a e0 = ord.e0(themedColor, getThemedColor(i2));
        msd M = qsd.M(i);
        msd M2 = qsd.M(i2);
        krd resourceProvider = getResourceProvider();
        nq7Var.setBackground(e0);
        qsd.j(nq7Var, e0, M, M2, resourceProvider);
        this.r.setOnClickListener(new t75(this, (byte) 14));
        j0(this.r.a(apbVar), false);
        this.r.b(fr5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, tzg.e(-1, 48, 55));
        an.A3(this.r, 0, h0(), 0, 0);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new vi0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        n4b n4bVar2 = this.simpleActionBar;
        n4bVar2.setBackground(baseSimpleGlass.b(n4bVar2));
        i0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        au1 au1Var;
        if (i == e38.G5) {
            Object obj = objArr[0];
            apb apbVar = this.d;
            if (obj == apbVar) {
                nq7 nq7Var = this.r;
                if (nq7Var != null) {
                    j0(nq7Var.a(apbVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(qo6.G(apbVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == e38.K0 && (au1Var = this.f) != null && au1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            nq7 nq7Var2 = this.r;
            if (nq7Var2 != null) {
                nq7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    public final int h0() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = an.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void i0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        zx1 zx1Var;
        cw cwVar;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = 0;
        float f4 = 0.0f;
        if (!z2) {
            this.H = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.I = f;
            tq5 tq5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            tq5Var.setScaleX(f2);
            tq5 tq5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            tq5Var2.setScaleY(f3);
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
            au1 au1Var = this.f;
            if (au1Var != null && (zx1Var = au1Var.a) != null && (cwVar = zx1Var.e4) != null) {
                cwVar.setScaleX(an.V1(1.0f, 0.95f, this.I));
                this.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, this.I));
            }
        } else if (this.H == z) {
        } else {
            this.H = z;
            this.h.setVisibility(0);
            float f5 = this.I;
            if (z) {
                f4 = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new uq5(this, (byte) 1));
            this.J.addListener(new vq5(this, z, (byte) 1));
            this.J.setDuration(320L);
            this.J.setInterpolator(d93.h);
            this.J.start();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gr2.h(ord.v0(null, ord.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        nq7 nq7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            nq7Var.setVisibility(i);
            nq7 nq7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -an.M(48.0f);
            }
            nq7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = an.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = an.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        nq7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -an.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new lfe((byte) 22, this, z)).setDuration(320L);
        d93 d93Var = d93.h;
        duration.setInterpolator(d93Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new uq5(this, (byte) 0));
        this.y.addListener(new vq5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(d93Var);
        this.y.start();
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().S1().I;
        apb apbVar = this.d;
        arrayList.add(apbVar);
        e38.f(this.currentAccount).b(this, e38.G5);
        e38.f(this.currentAccount).b(this, e38.K0);
        apbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().S1().I.remove(this.d);
        e38.f(this.currentAccount).n(this, e38.G5);
        e38.f(this.currentAccount).n(this, e38.K0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
