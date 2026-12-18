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
public final class vz0 extends FrameLayout {
    public static final HashMap O = new HashMap();
    public static final HashMap P = new HashMap();
    public static TextPaint Q;
    public boolean H;
    public final RectF I;
    public ValueAnimator J;
    public float K;
    public int L;
    public final HashSet M;
    public final HashSet N;
    public final Paint a;
    public boolean b;
    public boolean c;
    public final ActionBarLayout d;
    public final tz0 e;
    public int f;
    public final gm h;
    public int n;
    public final gm r;
    public boolean s;
    public final hn w;
    public int x;
    public boolean y;

    public vz0(Context context, ActionBarLayout actionBarLayout) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = false;
        i83 i83Var = i83.h;
        this.h = new gm(this, 200L, i83Var, 0);
        this.r = new gm(this, 200L, i83Var, 0);
        this.w = new hn(this, 0L, 200L, i83Var);
        this.x = ztc.w0;
        this.I = new RectF();
        this.M = new HashSet();
        this.N = new HashSet();
        this.d = actionBarLayout;
        setNavigationBarColor(j6c.v0(null, j6c.U6, false));
        tz0 tz0Var = new tz0(this, this);
        this.e = tz0Var;
        c2d.l(this, tz0Var);
        n();
        o(false);
    }

    public static TextPaint getTextPaint() {
        if (Q == null) {
            TextPaint textPaint = new TextPaint(1);
            Q = textPaint;
            textPaint.setTypeface(cm.o());
            Q.setTextSize(cm.M(17.0f));
        }
        return Q;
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
        d01 d01Var;
        ValueAnimator valueAnimator;
        ArrayList<uz0> tabs = getTabs();
        int size = tabs.size();
        if (size == 0) {
            return;
        }
        uz0 uz0Var = (uz0) y40.g(1, tabs);
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            d01Var = null;
        } else {
            d01Var = launchActivity.A0;
        }
        if (d01Var != null && (valueAnimator = d01Var.d) != null) {
            valueAnimator.cancel();
            d01Var.d = null;
        }
        if (size != 1 && d01Var != null) {
            d01Var.f();
        } else {
            e(uz0Var);
        }
    }

    public final sz0 c(uz0 uz0Var) {
        ArrayList<sz0> tabDrawables = getTabDrawables();
        for (int i = 0; i < tabDrawables.size(); i++) {
            if (tabDrawables.get(i).a == uz0Var) {
                return tabDrawables.get(i);
            }
        }
        return null;
    }

    public final void d(RectF rectF, float f) {
        rectF.set(cm.M(4.0f), (getHeight() - cm.M(4.0f)) - cm.M(50.0f), getWidth() - cm.M(4.0f), getHeight() - cm.M(4.0f));
        rectF.offset(0.0f, (-cm.M(8.0f)) * f);
        float U1 = cm.U1(1.0f, 0.95f, Math.abs(f));
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float width = rectF.width();
        float height = rectF.height();
        float f2 = (width / 2.0f) * U1;
        rectF.left = centerX - f2;
        rectF.right = centerX + f2;
        float f3 = (height / 2.0f) * U1;
        rectF.top = centerY - f3;
        rectF.bottom = centerY + f3;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        getTabs();
        ArrayList<sz0> tabDrawables = getTabDrawables();
        if (this.K > 0.0f) {
            this.a.setColor(this.h.a(this.f, false));
            super.dispatchDraw(canvas);
            int a = this.r.a(this.n, false);
            float d = this.w.d(this.s);
            if (this.b) {
                int i = 0;
                while (i < tabDrawables.size()) {
                    sz0 sz0Var = tabDrawables.get(i);
                    float c = sz0Var.c();
                    float b = sz0Var.b();
                    if (b <= 0.0f || c > 1.99f) {
                        canvas2 = canvas;
                    } else {
                        RectF rectF = this.I;
                        d(rectF, c);
                        sz0Var.w = 0.0f;
                        if (d > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sz0Var.m = a;
                        sz0Var.o = z;
                        canvas2 = canvas;
                        sz0Var.a(cm.M(18.0f), b, 1.0f, canvas2, rectF);
                    }
                    i++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        tz0 tz0Var;
        if (this.b && !getTabs().isEmpty() && (tz0Var = this.e) != null && tz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void e(uz0 uz0Var) {
        zw1 zw1Var;
        ot1 ot1Var;
        e Q2 = LaunchActivity.Q();
        if (Q2 != null && Q2.getParentActivity() != null) {
            boolean z = Q2 instanceof zw1;
            if (z && (ot1Var = (zw1Var = (zw1) Q2).d0) != null) {
                ot1Var.V();
                zw1Var.d0.Q0(true, false, true);
            }
            if (uz0Var.J != null) {
                m84 sheetFragment = this.d.getSheetFragment();
                o oVar = uz0Var.J;
                rx rxVar = oVar.O;
                pz0.a(rxVar);
                sheetFragment.addSheet(rxVar);
                qx qxVar = rxVar.c;
                rxVar.h = false;
                rxVar.n = false;
                ValueAnimator valueAnimator = rxVar.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = rxVar.I;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                rxVar.y = 0.0f;
                rxVar.x = 0.0f;
                rxVar.r();
                rxVar.A();
                qxVar.invalidate();
                qxVar.requestLayout();
                oVar.W(sheetFragment.getParentActivity(), sheetFragment);
                rxVar.q(sheetFragment);
                rxVar.o();
                h(this.x, uz0Var, false);
                return;
            }
            new x0(this, uz0Var, (byte) 9).a(Q2);
            if (uz0Var.C) {
                if (!z || ((zw1) Q2).a() != uz0Var.a.c) {
                    this.c = true;
                    cm.g3(new lx0(this, Q2, zw1.ka(uz0Var.a.c), (byte) 2), 220L);
                }
            }
        }
    }

    public final void f() {
        ArrayList<uz0> tabs = getTabs();
        ArrayList<sz0> tabDrawables = getTabDrawables();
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

    public final void g(uz0 uz0Var, yvc yvcVar) {
        String str;
        if (uz0Var == null) {
            yvcVar.a(Boolean.TRUE);
        } else if (!uz0Var.y) {
            h(this.x, uz0Var, true);
            yvcVar.a(Boolean.TRUE);
        } else {
            TLRPC.User X1 = ep7.s1(uz0Var.a.a).X1(Long.valueOf(uz0Var.a.c));
            if (X1 != null) {
                str = gz2.m(0, X1.first_name, X1.last_name);
            } else {
                tkd tkdVar = uz0Var.a;
                if (tkdVar.g == 6) {
                    str = tkdVar.e;
                } else {
                    str = null;
                }
            }
            boolean[] zArr = {false};
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = str;
            eeVar.X = on6.M0(2131752892, null);
            alertDialog$Builder.j(on6.M0(2131752891, null), new sh(this, zArr, uz0Var, yvcVar, r9));
            alertDialog$Builder.g(on6.M0(2131752564, null), new df(zArr, (Object) yvcVar, (Object) r9, (byte) 8));
            ee[] eeVarArr = {eeVar};
            eeVar.setOnDismissListener(new qz0(zArr, yvcVar));
            eeVarArr[0].show();
            m7c.X((TextView) eeVarArr[0].d(-1), j6c.k7, null);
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
            return cm.M(60.0f);
        }
        return cm.M(68.0f);
    }

    public ArrayList<sz0> getTabDrawables() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = P;
        ArrayList<sz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<sz0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public ArrayList<uz0> getTabs() {
        int i = this.x;
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList<uz0> arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList<uz0> arrayList2 = new ArrayList<>();
            hashMap.put(valueOf2, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public final boolean h(int i, uz0 uz0Var, boolean z) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = O;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(i);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        Integer valueOf3 = Integer.valueOf(i);
        HashMap hashMap2 = P;
        ArrayList arrayList3 = (ArrayList) hashMap2.get(valueOf3);
        if (arrayList3 == null) {
            Integer valueOf4 = Integer.valueOf(i);
            arrayList3 = new ArrayList();
            hashMap2.put(valueOf4, arrayList3);
        }
        arrayList.remove(uz0Var);
        if (z) {
            uz0Var.a();
        }
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            sz0 sz0Var = (sz0) arrayList3.get(i2);
            int indexOf = arrayList.indexOf(sz0Var.a);
            sz0Var.d = indexOf;
            if (indexOf >= 0) {
                sz0Var.c = indexOf;
            }
        }
        n();
        cm.g3(new lx0(this, arrayList3, uz0Var, (byte) 3), 320L);
        o(true);
        invalidate();
        tz0 tz0Var = this.e;
        if (tz0Var != null) {
            tz0Var.i();
        }
        return arrayList.isEmpty();
    }

    public final void i(int i, boolean z) {
        boolean z2;
        float f;
        if (i != this.f) {
            ActionBarLayout actionBarLayout = this.d;
            boolean z3 = false;
            if (!actionBarLayout.U || actionBarLayout.a0) {
                z = false;
            }
            this.f = i;
            if (cm.B(i) < 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f = 0.08f;
            } else {
                f = 0.75f;
            }
            int s = j6c.s(i, j6c.p1(f, -1));
            this.n = s;
            if (cm.B(s) < 0.721f) {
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
        uz0 uz0Var;
        boolean z;
        ArrayList<uz0> tabs = getTabs();
        ArrayList<sz0> tabDrawables = getTabDrawables();
        if (this.b) {
            if (tabs.isEmpty()) {
                uz0Var = null;
            } else {
                uz0Var = tabs.get(0);
            }
            sz0 c = c(uz0Var);
            if (c != null) {
                w2a w2aVar = c.l;
                float c2 = c.c();
                RectF rectF = this.I;
                d(rectF, c2);
                if (i != 0 && i != 2) {
                    if (i == 1 || i == 3) {
                        if (this.H && i == 1) {
                            b();
                        } else if (this.y && i == 1) {
                            g(uz0Var, new ao0((byte) 2));
                        }
                        this.y = false;
                        this.H = false;
                        w2aVar.setState(new int[0]);
                    }
                } else {
                    boolean contains = w2aVar.getBounds().contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()));
                    this.y = contains;
                    if (!contains && rectF.contains(f, f2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.H = z;
                    w2aVar.setState(this.y ? new int[]{16842919, 16842910} : new int[0]);
                }
                for (int i2 = 0; i2 < tabDrawables.size(); i2++) {
                    if (tabDrawables.get(i2) != c) {
                        tabDrawables.get(i2).l.setState(new int[0]);
                    }
                }
            } else {
                this.H = false;
                this.y = false;
            }
        } else {
            this.H = false;
            this.y = false;
        }
        if (this.H || this.y) {
            return true;
        }
        return false;
    }

    public final uz0 k(ug7 ug7Var) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        if (ug7Var == null || (message = ug7Var.k) == null || (messageMedia = message.media) == null || (webPage = messageMedia.webpage) == null) {
            return null;
        }
        return m(webPage);
    }

    public final uz0 l(tkd tkdVar) {
        Integer valueOf = Integer.valueOf(this.x);
        HashMap hashMap = O;
        ArrayList arrayList = (ArrayList) hashMap.get(valueOf);
        if (arrayList == null) {
            Integer valueOf2 = Integer.valueOf(this.x);
            ArrayList arrayList2 = new ArrayList();
            hashMap.put(valueOf2, arrayList2);
            arrayList = arrayList2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            uz0 uz0Var = (uz0) arrayList.get(i);
            if (tkdVar.equals(uz0Var.a)) {
                e(uz0Var);
                return uz0Var;
            }
        }
        return null;
    }

    public final uz0 m(TLRPC.WebPage webPage) {
        if (webPage == null) {
            return null;
        }
        ArrayList<uz0> tabs = getTabs();
        for (int i = 0; i < tabs.size(); i++) {
            uz0 uz0Var = tabs.get(i);
            o oVar = uz0Var.J;
            if (oVar != null && !oVar.h0.isEmpty()) {
                Object g = y40.g(1, uz0Var.J.h0);
                if ((g instanceof TLRPC.WebPage) && ((TLRPC.WebPage) g).id == webPage.id) {
                    e(uz0Var);
                    return uz0Var;
                }
            }
        }
        return null;
    }

    public final void n() {
        CharSequence m;
        ArrayList<uz0> tabs = getTabs();
        ArrayList<sz0> tabDrawables = getTabDrawables();
        CharSequence charSequence = null;
        for (int i = 0; i < tabDrawables.size(); i++) {
            sz0 sz0Var = tabDrawables.get(i);
            if (tabs.size() > 1 && sz0Var.c == 0) {
                m = m14.m(on6.G(tabs.size() - 1, "BotMoreTabs", sz0Var.a.b()), getTextPaint().getFontMetricsInt(), false, null, 0);
                if (m == null) {
                    sz0Var.v = null;
                } else {
                    sz0Var.v = new y2c(m, 17.0f, cm.o());
                }
            } else {
                m = m14.m(sz0Var.a.b(), getTextPaint().getFontMetricsInt(), false, null, 0);
                sz0Var.v = null;
            }
            charSequence = m;
        }
        if (tabs.isEmpty()) {
            setImportantForAccessibility(2);
            setContentDescription(on6.a0(null, null, 2131754744, ""));
            return;
        }
        setImportantForAccessibility(1);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(on6.a0(null, null, 2131754744, charSequence));
    }

    public final void o(boolean z) {
        if (this.L != getExpandedHeight()) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                this.J = null;
                valueAnimator.cancel();
            }
            this.L = getExpandedHeight();
            Iterator it = this.N.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.K, this.L);
                this.J = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 21));
                this.J.addListener(new g0(this, (byte) 28));
                this.J.setDuration(250L);
                this.J.setInterpolator(kb.w);
                this.J.start();
            } else {
                this.K = this.L;
                invalidate();
            }
            ViewParent parent = getParent();
            if (parent instanceof View) {
                WeakHashMap weakHashMap = c2d.a;
                s1d.c((View) parent);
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

    public void setupTab(sz0 sz0Var) {
        boolean z = false;
        int a = this.r.a(this.n, false);
        float d = this.w.d(this.s);
        sz0Var.w = 0.0f;
        if (d > 0.5f) {
            z = true;
        }
        sz0Var.m = a;
        sz0Var.o = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        super.verifyDrawable(drawable);
        return true;
    }
}
