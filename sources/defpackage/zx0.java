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
public final class zx0 extends FrameLayout {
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
    public final xx0 e;
    public int f;
    public final ll h;
    public int n;
    public final ll r;
    public boolean s;
    public final mm w;
    public int x;
    public boolean y;

    public zx0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        v43 v43Var = v43.h;
        this.h = new ll(this, 200L, v43Var, 0);
        this.r = new ll(this, 200L, v43Var, 0);
        this.w = new mm(this, 0L, 200L, v43Var);
        this.x = wec.t0;
        this.F = new RectF();
        this.J = new HashSet();
        this.K = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(xrb.w0(null, xrb.a7, false));
        xx0 xx0Var = new xx0(this, this);
        this.e = xx0Var;
        hlc.l(this, xx0Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (N == null) {
            TextPaint textPaint = new TextPaint(1);
            N = textPaint;
            textPaint.setTypeface(hl.o());
            N.setTextSize(hl.M(17.0f));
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
        hy0 hy0Var;
        ValueAnimator valueAnimator;
        ArrayList<yx0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        yx0 yx0Var = (yx0) b00.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            hy0Var = null;
        } else {
            hy0Var = launchActivity.x0;
        }
        if (hy0Var != null && (valueAnimator = hy0Var.d) != null) {
            valueAnimator.cancel();
            hy0Var.d = null;
        }
        if (size != 1 && hy0Var != null) {
            hy0Var.f();
        } else {
            e(yx0Var);
        }
    }

    public final wx0 c(yx0 yx0Var) {
        ArrayList<wx0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == yx0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(hl.M(4.0f), (getHeight() - hl.M(4.0f)) - hl.M(50.0f), getWidth() - hl.M(4.0f), getHeight() - hl.M(4.0f));
        rectF.offset(0.0f, (-hl.M(8.0f)) * f);
        float S1 = hl.S1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * S1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * S1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        getTabs();
        ArrayList<wx0> tabDrawables = getTabDrawables();
        if (this.H > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    wx0 wx0Var = tabDrawables.get(i);
                    float c = wx0Var.c();
                    float b = wx0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.F;
                        d(rectF, c);
                        wx0Var.w = 0.0f;
                        if (d > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wx0Var.m = a;
                        wx0Var.o = z;
                        canvas2 = canvas;
                        wx0Var.a(hl.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        xx0 xx0Var;
        if (this.b && !getTabs().isEmpty() && (xx0Var = this.e) != null && xx0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(yx0 yx0Var) {
        cv1 cv1Var;
        pr1 pr1Var;
        e Q = LaunchActivity.Q();
        if (Q != null && Q.getParentActivity() != null) {
            boolean z = Q instanceof cv1;
            if (z && (pr1Var = (cv1Var = (cv1) Q).a0) != null) {
                pr1Var.U();
                cv1Var.a0.O0(true, false, true);
            }
            if (yx0Var.J != null) {
                e34 sheetFragment = this.d.getSheetFragment();
                o oVar = yx0Var.J;
                sw swVar = oVar.L;
                tx0.a(swVar);
                sheetFragment.addSheet(swVar);
                rw rwVar = swVar.c;
                swVar.h = false;
                swVar.n = false;
                ValueAnimator valueAnimator = swVar.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = swVar.F;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                swVar.y = 0.0f;
                swVar.x = 0.0f;
                swVar.r();
                swVar.A();
                rwVar.invalidate();
                rwVar.requestLayout();
                oVar.W(sheetFragment.getParentActivity(), sheetFragment);
                swVar.q(sheetFragment);
                swVar.o();
                h(this.x, yx0Var, false);
                return;
            }
            new y0(this, yx0Var, (byte) 8).a(Q);
            if (yx0Var.C) {
                if (!z || ((cv1) Q).a() != yx0Var.a.c) {
                    this.c = true;
                    hl.e3(new tu0(this, Q, cv1.fa(yx0Var.a.c), (byte) 3), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<yx0> tabs = getTabs();
        ArrayList<wx0> tabDrawables = getTabDrawables();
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

    public final void g(yx0 yx0Var, ngc ngcVar) {
        String str;
        if (yx0Var == null) {
            ngcVar.a(Boolean.TRUE);
        } else if (!yx0Var.y) {
            h(this.x, yx0Var, true);
            ngcVar.a(Boolean.TRUE);
        } else {
            TLRPC.User X1 = ef7.s1(yx0Var.a.a).X1(Long.valueOf(yx0Var.a.c));
            if (X1 != null) {
                str = wv2.m(0, X1.first_name, X1.last_name);
            } else {
                u3d u3dVar = yx0Var.a;
                if (u3dVar.g == 6) {
                    str = u3dVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            id idVar = alertDialog$Builder.a;
            idVar.S = str;
            idVar.U = xd6.M0(2131752890, null);
            alertDialog$Builder.j(xd6.M0(2131752889, null), new xg(this, zArr, yx0Var, ngcVar, r9));
            alertDialog$Builder.g(xd6.M0(2131752562, null), new ie(zArr, (Object) ngcVar, (Object) r9, (byte) 8));
            id[] idVarArr = {idVar};
            idVar.setOnDismissListener(new ux0(zArr, ngcVar));
            idVarArr[0].show();
            vsb.X((TextView) idVarArr[0].c(-1), xrb.q7, null);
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
            return hl.M(60.0f);
        }
        return hl.M(68.0f);
    }

    public ArrayList<wx0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = M;
        ArrayList<wx0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<wx0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<yx0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = L;
        ArrayList<yx0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<yx0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, yx0 yx0Var, boolean z) {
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
        arrayList.remove(yx0Var);
        if (z) {
            yx0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            wx0 wx0Var = (wx0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(wx0Var.a);
            wx0Var.d = indexOf;
            if (indexOf >= 0) {
                wx0Var.c = indexOf;
            }
        }
        n();
        hl.e3(new tu0(this, arrayList3, yx0Var, (byte) 4), 320L);
        o(true);
        invalidate();
        xx0 xx0Var = this.e;
        if (xx0Var != null) {
            xx0Var.i();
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
            if (hl.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int v = xrb.v(i, xrb.p1(f, -1));
            this.n = v;
            if (hl.B(v) < 0.721f) {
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
        yx0 yx0Var;
        boolean z;
        ArrayList<yx0> tabs = getTabs();
        ArrayList<wx0> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                yx0Var = null;
            } else {
                yx0Var = tabs.get(0);
            }
            wx0 c = c(yx0Var);
            if (c != null) {
                hf0 hf0Var = c.l;
                float c2 = c.c();
                RectF rectF = this.F;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.E && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(yx0Var, new bm0((byte) 2));
                        }
                        this.y = false;
                        this.E = false;
                        hf0Var.setState(new int[0]);
                    }
                } else {
                    boolean contains = hf0Var.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.E = z;
                    hf0Var.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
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

    public final yx0 k(a77 a77Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (a77Var == null || (message = a77Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final yx0 l(u3d u3dVar) {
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
            yx0 yx0Var = (yx0) arrayList.get(i);
            if (u3dVar.equals(yx0Var.a)) {
                e(yx0Var);
                return yx0Var;
            }
        }
        return null;
    }

    public final yx0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<yx0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            yx0 yx0Var = tabs.get(i);
            o oVar = yx0Var.J;
            if (oVar != null && !oVar.e0.isEmpty()) {
                Object g = b00.g(1, yx0Var.J.e0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(yx0Var);
                    return yx0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<yx0> tabs = getTabs();
        ArrayList<wx0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            wx0 wx0Var = tabDrawables.get(i);
            if (tabs.size() > 1 && wx0Var.c == 0) {
                m = bw3.m(xd6.G(tabs.size() - 1, "BotMoreTabs", wx0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    wx0Var.v = null;
                } else {
                    wx0Var.v = new mob(m, 17.0f, hl.o());
                }
            } else {
                m = bw3.m(wx0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                wx0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(xd6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(xd6.a0(null, null, 2131754744, charSequence));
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
                ofFloat.addUpdateListener(new g0(this, (byte) 20));
                this.G.addListener(new h0(this, (byte) 26));
                this.G.setDuration(250L);
                this.G.setInterpolator(hb.w);
                this.G.start();
            } else {
                this.H = this.I;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = hlc.a;
                xkc.c((View) parent);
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

    public void setupTab(wx0 wx0Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        wx0Var.w = 0.0f;
        if (d > 0.5f) {
            z = true;
        }
        wx0Var.m = a;
        wx0Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
