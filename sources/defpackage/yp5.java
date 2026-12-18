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
public final class yp5 extends e implements r18 {
    public boolean H;
    public float I;
    public ValueAnimator J;
    public final String a;
    public final String b;
    public final String c;
    public final jnb d;
    public b6 e;
    public kt1 f;
    public FrameLayout h;
    public vp5 n;
    public hp7 r;
    public FrameLayout s;
    public TextView w;
    public float x;
    public ValueAnimator y;

    public yp5(String str, f6c f6cVar) {
        super(null);
        setResourceProvider(f6cVar);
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
        this.d = new jnb(this.currentAccount, this.c, trim);
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        z2b z2bVar = this.simpleActionBar;
        String str = this.a;
        z2bVar.setTitle(str);
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 28));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i = j6c.X5;
        m7c.h(i, getResourceProvider(), frameLayout);
        frameLayout.setClipChildren(false);
        b6 b6Var = new b6(context, (byte) 17);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout.addView(this.e, zdf.e(-1, -1, 119));
        cm.y3(this.e, 0, g0(), 0, 0);
        hq5.a(this.currentAccount).b(3).a();
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 7);
        bundle.putInt("searchType", 3);
        bundle.putString("searchHashtag", str);
        kt1 kt1Var = new kt1(context, getParentLayout(), bundle, (byte) 1);
        kt1Var.h = false;
        this.f = kt1Var;
        this.e.addView(kt1Var, zdf.e(-1, -1, 119));
        vp5 vp5Var = new vp5(this, context, new e0b(null), this, new Object(), this.resourceProvider);
        this.n = vp5Var;
        if (vp5Var.getSearchOptionsItem() != null) {
            m7c.s(this.n.getSearchOptionsItem(), j6c.A6, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        }
        this.n.setPinnedToTop(true);
        this.n.i0.setTranslationY(0.0f);
        if (this.n.getSearchOptionsItem() != null) {
            this.n.getSearchOptionsItem().setTranslationY(0.0f);
        }
        vp5 vp5Var2 = this.n;
        jnb jnbVar = this.d;
        vp5Var2.I1 = jnbVar;
        tya tyaVar = vp5Var2.S;
        tyaVar.s = jnbVar;
        tyaVar.f();
        this.n.n1(0, zh0.g(cm.m) + cm.M(48.0f) + g0(), cm.M(8.0f), 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.h.addView(this.n, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 49.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        m7c.h(i, getResourceProvider(), frameLayout3);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTypeface(cm.o());
        this.w.setTextSize(1, 15.0f);
        m7c.X(this.w, j6c.kf, getResourceProvider());
        this.w.setText(on6.G(jnbVar.J, "FoundStories", new Object[0]));
        this.s.addView(this.w, zdf.d(-1, -2.0f, 19, 18.0f, 0.0f, 18.0f, 0.0f));
        View view = new View(context);
        m7c.h(j6c.X6, this.resourceProvider, view);
        this.s.addView(view, zdf.a(-1.0f, 1.0f / cm.p, 55));
        this.h.addView(this.s, zdf.e(-1, 49, 87));
        this.e.addView(this.h, zdf.e(-1, -1, 119));
        hp7 hp7Var = new hp7(context, this.resourceProvider);
        this.r = hp7Var;
        int themedColor = getThemedColor(i);
        int i2 = j6c.c6;
        w2a d0 = j6c.d0(themedColor, getThemedColor(i2));
        i7c M = m7c.M(i);
        i7c M2 = m7c.M(i2);
        f6c resourceProvider = getResourceProvider();
        hp7Var.setBackground(d0);
        m7c.j(hp7Var, d0, M, M2, resourceProvider);
        this.r.setOnClickListener(new ck5(this, (byte) 12));
        i0(this.r.a(jnbVar), false);
        this.r.b(hq5.a(this.currentAccount).d.m, this.b, this.c);
        frameLayout.addView(this.r, zdf.e(-1, 48, 55));
        cm.y3(this.r, 0, g0(), 0, 0);
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new yh0(this, frameLayout, (byte) 5);
        this.n.setPagesGlassEngine(this.glassEngine);
        z2b z2bVar2 = this.simpleActionBar;
        z2bVar2.setBackground(baseSimpleGlass.b(z2bVar2));
        h0(false, false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kt1 kt1Var;
        if (i == v18.C5) {
            Object obj = objArr[0];
            jnb jnbVar = this.d;
            if (obj == jnbVar) {
                hp7 hp7Var = this.r;
                if (hp7Var != null) {
                    i0(hp7Var.a(jnbVar), true);
                }
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(on6.G(jnbVar.J, "FoundStories", new Object[0]));
                }
            }
        } else if (i == v18.K0 && (kt1Var = this.f) != null && kt1Var.a != null && ((Integer) objArr[0]).intValue() == this.f.a.getClassGuid()) {
            int intValue = ((Integer) objArr[1]).intValue();
            hp7 hp7Var2 = this.r;
            if (hp7Var2 != null) {
                hp7Var2.b(intValue, this.b, this.c);
            }
        }
    }

    public final int g0() {
        int i;
        if (this.simpleActionBar.getOccupyStatusBar()) {
            i = cm.m;
        } else {
            i = 0;
        }
        return a.getCurrentActionBarHeight() + i;
    }

    public final void h0(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        hx1 hx1Var;
        ev evVar;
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
            vp5 vp5Var = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.95f;
            }
            vp5Var.setScaleX(f2);
            vp5 vp5Var2 = this.n;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.95f;
            }
            vp5Var2.setScaleY(f3);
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
            kt1 kt1Var = this.f;
            if (kt1Var != null && (hx1Var = kt1Var.a) != null && (evVar = hx1Var.d4) != null) {
                evVar.setScaleX(cm.U1(1.0f, 0.95f, this.I));
                this.f.a.d4.setScaleY(cm.U1(1.0f, 0.95f, this.I));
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
            ofFloat.addUpdateListener(new wp5(this, (byte) 1));
            this.J.addListener(new xp5(this, z, (byte) 1));
            this.J.setDuration(320L);
            this.J.setInterpolator(i83.h);
            this.J.start();
        }
    }

    public final void i0(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        this.r.animate().cancel();
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hp7 hp7Var = this.r;
        float f3 = 0.0f;
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            hp7Var.setVisibility(i);
            hp7 hp7Var2 = this.r;
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = -cm.M(48.0f);
            }
            hp7Var2.setTranslationY(f2);
            b6 b6Var = this.e;
            if (z) {
                f3 = cm.M(48.0f);
            }
            b6Var.setTranslationY(f3);
            b6 b6Var2 = this.e;
            if (z) {
                i2 = cm.M(48.0f);
            } else {
                i2 = 0;
            }
            b6Var2.setPadding(0, 0, 0, i2);
            return;
        }
        hp7Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        if (z) {
            f = 0.0f;
        } else {
            f = -cm.M(48.0f);
        }
        ViewPropertyAnimator duration = animate.translationY(f).withEndAction(new ytc((byte) 22, this, z)).setDuration(320L);
        i83 i83Var = i83.h;
        duration.setInterpolator(i83Var).start();
        float f4 = this.x;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f3);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new wp5(this, (byte) 0));
        this.y.addListener(new xp5(this, z, (byte) 0));
        this.y.setDuration(320L);
        this.y.setInterpolator(i83Var);
        this.y.start();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lq2.h(j6c.v0(null, j6c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ArrayList arrayList = getMessagesController().O1().I;
        jnb jnbVar = this.d;
        arrayList.add(jnbVar);
        v18.f(this.currentAccount).b(this, v18.C5);
        v18.f(this.currentAccount).b(this, v18.K0);
        jnbVar.p(18, true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getMessagesController().O1().I.remove(this.d);
        v18.f(this.currentAccount).n(this, v18.C5);
        v18.f(this.currentAccount).n(this, v18.K0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
