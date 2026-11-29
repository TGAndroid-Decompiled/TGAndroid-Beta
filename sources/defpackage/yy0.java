package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class yy0 extends FrameLayout {
    public static final HashMap L = new HashMap();
    public static final HashMap M = new HashMap();
    public static TextPaint N;
    public boolean E;
    public final RectF F;
    public ValueAnimator G;
    public float H;
    public int I;
    public final HashSet J;
    public final HashSet K;
    public final Paint a;
    public boolean b;
    public boolean c;
    public final ActionBarLayout d;
    public final wy0 e;
    public int f;
    public final lm h;
    public int n;
    public final lm r;
    public boolean s;
    public final mn w;
    public int x;
    public boolean y;

    public yy0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        r53 r53Var = r53.h;
        this.h = new lm(this, 200L, r53Var, 0);
        this.r = new lm(this, 200L, r53Var, 0);
        this.w = new mn(this, 0L, 200L, r53Var);
        this.x = aec.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(brb.w0(null, brb.a7, false));
        wy0 wy0Var = new wy0(this, this);
        this.e = wy0Var;
        lkc.l(this, wy0Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(hm.o());
            N.setTextSize(hm.L(17.0f));
        }
        return N;
    }

    public static String p(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(35);
        if (indexOf >= 0) {
            return str.substring(0, indexOf + 1);
        }
        return str;
    }

    public final void b() {
        gz0 gz0Var;
        ValueAnimator valueAnimator;
        ArrayList<xy0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        xy0 xy0Var = (xy0) b10.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            gz0Var = null;
        } else {
            gz0Var = launchActivity.x0;
        }
        if (gz0Var != null && (valueAnimator = gz0Var.d) != null) {
            valueAnimator.cancel();
            gz0Var.d = null;
        }
        if (size != 1 && gz0Var != null) {
            gz0Var.f();
        } else {
            e(xy0Var);
        }
    }

    public final vy0 c(xy0 xy0Var) {
        ArrayList<vy0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == xy0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(hm.L(4.0f), (getHeight() - hm.L(4.0f)) - hm.L(50.0f), getWidth() - hm.L(4.0f), getHeight() - hm.L(4.0f));
        rectF.offset(0.0f, (-hm.L(8.0f)) * f);
        float R1 = hm.R1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * R1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * R1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    vy0 vy0Var = tabDrawables.get(i);
                    float c = vy0Var.c();
                    float b = vy0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        vy0Var.w = 0.0f;
                        if (d > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vy0Var.m = a;
                        vy0Var.o = z;
                        canvas2 = canvas;
                        vy0Var.a(hm.L(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        wy0 wy0Var;
        if (this.b && !getTabs().isEmpty() && (wy0Var = this.e) != null && wy0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(xy0 xy0Var) {
        zv1 zv1Var;
        ns1 ns1Var;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.getParentActivity() != null) {
            boolean z = Q instanceof zv1;
            if (z && (ns1Var = (zv1Var = (zv1) Q).a0) != null) {
                ns1Var.U();
                zv1Var.a0.O0(true, false, true);
            }
            if (xy0Var.J != null) {
                x34 sheetFragment = this.d.getSheetFragment();
                o oVar = xy0Var.J;
                sx sxVar = oVar.L;
                sy0.a(sxVar);
                sheetFragment.addSheet(sxVar);
                rx rxVar = sxVar.c;
                sxVar.h = false;
                sxVar.n = false;
                ValueAnimator valueAnimator = sxVar.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = sxVar.F;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                sxVar.y = 0.0f;
                sxVar.x = 0.0f;
                sxVar.r();
                sxVar.A();
                rxVar.invalidate();
                rxVar.requestLayout();
                oVar.W(sheetFragment.getParentActivity(), sheetFragment);
                sxVar.q(sheetFragment);
                sxVar.o();
                h(this.x, xy0Var, false);
                return;
            }
            new y0(this, xy0Var, (byte) 9).a(Q);
            if (xy0Var.C) {
                if (!z || ((zv1) Q).a() != xy0Var.a.c) {
                    this.c = true;
                    hm.d3(new tv0(this, Q, zv1.ha(xy0Var.a.c), (byte) 3), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<xy0> tabs = getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabs.size(); i++) {
            tabs.get(i).a();
        }
        tabs.clear();
        for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
            tabDrawables.get(i2).d = -1;
        }
        n();
        o(true);
        invalidate();
        tabs.isEmpty();
    }

    public final void g(xy0 xy0Var, rfc rfcVar) {
        String str;
        if (xy0Var == null) {
            rfcVar.a(Boolean.TRUE);
        } else if (!xy0Var.y) {
            h(this.x, xy0Var, true);
            rfcVar.a(Boolean.TRUE);
        } else {
            TLRPC.User Y1 = ye7.t1(xy0Var.a.a).Y1(Long.valueOf(xy0Var.a.c));
            if (Y1 != null) {
                str = rw2.m(0, Y1.first_name, Y1.last_name);
            } else {
                n2d n2dVar = xy0Var.a;
                if (n2dVar.g == 6) {
                    str = n2dVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = str;
            ieVar.U = nd6.M0(2131752866, null);
            alertDialog$Builder.j(nd6.M0(2131752865, null), new xh(this, zArr, xy0Var, rfcVar, r9));
            alertDialog$Builder.g(nd6.M0(2131752538, null), new jf(zArr, (Object) rfcVar, (Object) r9, (byte) 8));
            ie[] ieVarArr = {ieVar};
            ieVar.setOnDismissListener(new ty0(zArr, rfcVar));
            ieVarArr[0].show();
            asb.X((TextView) ieVarArr[0].c(-1), brb.q7, null);
        }
    }

    public Paint getBackgroundPaint() {
        return this.a;
    }

    public int getExpandedHeight() {
        int size = getTabs().size();
        if (size == 0) {
            return 0;
        }
        if (size == 1) {
            return hm.L(60.0f);
        }
        return hm.L(68.0f);
    }

    public ArrayList<vy0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<vy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<vy0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<xy0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<xy0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<xy0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, xy0 xy0Var, boolean z) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        Integer valueOf3 = Integer.valueOf(i);
        HashMap hashMap2 = M;
        ArrayList arrayList3 = (ArrayList) hashMap2.get(valueOf3);
        if (arrayList3 == null) {
            Integer valueOf4 = Integer.valueOf(i);
            arrayList3 = new ArrayList();
            hashMap2.put(valueOf4, arrayList3);
        }
        arrayList.remove(xy0Var);
        if (z) {
            xy0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            vy0 vy0Var = (vy0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(vy0Var.a);
            vy0Var.d = indexOf;
            if (indexOf >= 0) {
                vy0Var.c = indexOf;
            }
        }
        n();
        hm.d3(new tv0(this, arrayList3, xy0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        wy0 wy0Var = this.e;
        if (wy0Var != null) {
            wy0Var.i();
        }
        return arrayList.isEmpty();
    }

    public final void i(int i, boolean z) {
        boolean z2;
        float f;
        if (i != this.f) {
            ActionBarLayout actionBarLayout = this.d;
            boolean z3 = false;
            if (!actionBarLayout.R || actionBarLayout.U) {
                z = false;
            }
            this.f = i;
            if (hm.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int v = brb.v(i, brb.p1(f, -1));
            this.n = v;
            if (hm.B(v) < 0.721f) {
                z3 = true;
            }
            this.s = z3;
            if (!z) {
                this.h.a(this.f, true);
                this.r.a(this.n, true);
                this.w.f(this.s, true);
            }
            invalidate();
        }
    }

    public final boolean j(float f, float f2, int i) {
        xy0 xy0Var;
        boolean z;
        ArrayList<xy0> tabs = getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                xy0Var = null;
            } else {
                xy0Var = tabs.get(0);
            }
            vy0 c = c(xy0Var);
            if (c != null) {
                hg0 hg0Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.E && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(xy0Var, new bn0((byte) 2));
                        }
                        this.y = false;
                        this.E = false;
                        hg0Var.setState(new int[0]);
                    }
                } else {
                    boolean contains = hg0Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.E = z;
                    hg0Var.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
                }
                for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
                    if (tabDrawables.get(i2) != c) {
                        tabDrawables.get(i2).l.setState(new int[0]);
                    }
                }
            } else {
                this.E = false;
                this.y = false;
            }
        } else {
            this.E = false;
            this.y = false;
        }
        if (this.E || this.y) {
            return true;
        }
        return false;
    }

    public final xy0 k(s67 s67Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (s67Var == null || (message = s67Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final xy0 l(n2d n2dVar) {
        Integer valueOf = Integer.valueOf(this.x);
        HashMap hashMap = L;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(this.x);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            xy0 xy0Var = (xy0) arrayList.get(i);
            if (n2dVar.equals(xy0Var.a)) {
                e(xy0Var);
                return xy0Var;
            }
        }
        return null;
    }

    public final xy0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<xy0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            xy0 xy0Var = tabs.get(i);
            o oVar = xy0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object g = b10.g(1, xy0Var.J.e0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(xy0Var);
                    return xy0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<xy0> tabs = getTabs();
        ArrayList<vy0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            vy0 vy0Var = tabDrawables.get(i);
            if (tabs.size() > 1 && vy0Var.c == 0) {
                m = uw3.m(nd6.G(tabs.size() - 1, "BotMoreTabs", vy0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    vy0Var.v = null;
                } else {
                    vy0Var.v = new qnb(m, 17.0f, hm.o());
                }
            } else {
                m = uw3.m(vy0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                vy0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(nd6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(nd6.a0(null, null, 2131754744, charSequence));
    }

    public final void o(boolean z) {
        if (this.I != getExpandedHeight()) {
            ValueAnimator valueAnimator = this.G;
            if (valueAnimator != null) {
                this.G = null;
                valueAnimator.cancel();
            }
            this.I = getExpandedHeight();
            Iterator it = this.K.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, this.I);
                this.G = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 21));
                this.G.addListener(new h0(this, (byte) 28));
                this.G.setDuration(250L);
                this.G.setInterpolator(hb.w);
                this.G.start();
            } else {
                this.H = this.I;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = lkc.a;
                bkc.c((View) parent);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!j(motionEvent.getX(), motionEvent.getY(), motionEvent.getAction()) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setCurrentAccount(int i) {
        if (this.x != i) {
            this.x = i;
            o(false);
            invalidate();
        }
    }

    public void setNavigationBarColor(int i) {
        i(i, true);
    }

    public void setupTab(vy0 vy0Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        vy0Var.w = 0.0f;
        if (d > 0.5f) {
            z = true;
        }
        vy0Var.m = a;
        vy0Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
