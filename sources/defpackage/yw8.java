package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class yw8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, w6c {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final ep0 L;
    public final ep0 M;
    public final g10 a;
    public final dd b;
    public final zw8 c;
    public final wx1 d;
    public final FrameLayout.LayoutParams e;
    public final q4b f;
    public ax8 h;
    public dg2 n;
    public int r;
    public fq1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public yw8(wx1 wx1Var, z6c z6cVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        dc8 dc8Var = new dc8(this, (byte) 12);
        k93 k93Var = k93.h;
        this.L = new ep0(0, dc8Var, k93Var, 380L, false);
        this.M = new ep0(0, new dc8(this, (byte) 12), k93Var, 380L, false);
        this.d = wx1Var;
        this.y = wx1Var.getMessagesController().r4.a0.f();
        g10 g10Var = new g10(this, activity, z6cVar, (byte) 1);
        this.a = g10Var;
        g10Var.setAllowTextEntitiesIntersection(true);
        f8c.X(g10Var, d7c.A6, z6cVar);
        f8c.G(g10Var, d7c.Rc, z6cVar);
        f8c.D(g10Var, d7c.B6, z6cVar);
        g10Var.setHint(uo6.M0(2131746747, null));
        g10Var.setTextSize(1, 15.0f);
        g10Var.setMaxLines(Integer.MAX_VALUE);
        g10Var.setBackground(null);
        g10Var.setImeOptions(268435462);
        g10Var.setInputType(g10Var.getInputType() | 16384);
        g10Var.addTextChangedListener(new ms6(this, (byte) 10));
        dd ddVar = new dd(activity);
        this.b = ddVar;
        int i = d7c.Ei;
        k3a d0 = d7c.d0(d7c.u0(i, z6cVar), 1, -1);
        b8c M = f8c.M(i);
        ddVar.setBackground(d0);
        f8c.j(ddVar, d0, null, M, z6cVar);
        slf.a(ddVar);
        zw8 zw8Var = new zw8(getContext(), 36);
        this.c = zw8Var;
        k3a d02 = d7c.d0(d7c.u0(i, z6cVar), 1, -1);
        b8c M2 = f8c.M(i);
        zw8Var.setBackground(d02);
        f8c.j(zw8Var, d02, null, M2, z6cVar);
        zw8Var.setOnClickListener(new o46(this, wx1Var, (byte) 26));
        slf.a(zw8Var);
        q4b q4bVar = new q4b(getContext());
        this.f = q4bVar;
        q4bVar.setTextSize(13);
        q4bVar.setGravity(17);
        q4bVar.setTranslationY(cn.M(44.0f));
        q4bVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, eff.c(-2.0f, -1));
        b6Var2.addView(q4bVar, eff.e(54, 24, 53));
        b6Var2.addView(ddVar, eff.e(44, 44, 51));
        b6Var2.addView(zw8Var, eff.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(g10Var, eff.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        g10Var.setPadding(cn.M(5.0f), cn.M(11.0f), cn.M(5.0f), cn.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.j7));
    }

    public ax8 getAttachedMedia() {
        return this.h;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
        }
        this.J = null;
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onPreDraw() {
        jg2 jg2Var;
        xw8 xw8Var;
        dg2 dg2Var = this.n;
        if (dg2Var != null) {
            int i1 = dg2Var.getMessageObject().i1();
            if (this.n.isAttachedToWindow() && this.r == i1 && (jg2Var = this.n.A2) != null && (xw8Var = jg2Var.l) != null && jg2Var.s) {
                Rect bounds = xw8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                dg2 dg2Var2 = this.n;
                int[] iArr = this.H;
                dg2Var2.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                getLocationInWindow(iArr);
                rect.offset(i - iArr[0], i2 - iArr[1]);
                int width = rect.width();
                FrameLayout.LayoutParams layoutParams = this.e;
                int i3 = layoutParams.width;
                b6 b6Var = this.x;
                if (i3 != width) {
                    layoutParams.width = width;
                    b6Var.setLayoutParams(layoutParams);
                }
                b6Var.setTranslationX(rect.left);
                b6Var.setTranslationY(cn.M(0.66f) + rect.top);
                return true;
            }
            fq1 fq1Var = this.s;
            if (fq1Var != null) {
                fq1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(dg2 dg2Var) {
        this.n = dg2Var;
        this.r = dg2Var.getMessageObject().i1();
    }

    public void setColor(int i) {
        if (this.K != i) {
            this.K = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            dd ddVar = this.b;
            ((Drawable) ddVar.b).setColorFilter(porterDuffColorFilter);
            ((Drawable) ddVar.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            g10 g10Var = this.a;
            g10Var.setCursorColor(i);
            g10Var.setHandlesColor(i);
            g10Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        wx1 wx1Var;
        try {
            q4b q4bVar = this.f;
            if (q4bVar != null && (wx1Var = this.d) != null) {
                q4bVar.setTextColor(mr2.f(this.M.e, d7c.u0(d7c.u6, wx1Var.getResourceProvider()), d7c.u0(d7c.j7, wx1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
