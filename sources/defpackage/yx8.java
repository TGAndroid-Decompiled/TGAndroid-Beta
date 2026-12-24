package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class yx8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, e8c {
    public final int[] H;
    public final Rect I;
    public ViewTreeObserver J;
    public int K;
    public final fp0 L;
    public final fp0 M;
    public final g10 a;
    public final dd b;
    public final zx8 c;
    public final yx1 d;
    public final FrameLayout.LayoutParams e;
    public final p5b f;
    public ay8 h;
    public eg2 n;
    public int r;
    public hq1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public yx8(yx1 yx1Var, h8c h8cVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.H = new int[2];
        this.I = new Rect();
        xc8 xc8Var = new xc8(this, (byte) 13);
        m93 m93Var = m93.h;
        this.L = new fp0(0, xc8Var, m93Var, 380L, false);
        this.M = new fp0(0, new xc8(this, (byte) 13), m93Var, 380L, false);
        this.d = yx1Var;
        this.y = yx1Var.getMessagesController().r4.a0.f();
        g10 g10Var = new g10(this, activity, h8cVar, (byte) 1);
        this.a = g10Var;
        g10Var.setAllowTextEntitiesIntersection(true);
        n9c.X(g10Var, l8c.A6, h8cVar);
        n9c.G(g10Var, l8c.Rc, h8cVar);
        n9c.D(g10Var, l8c.B6, h8cVar);
        g10Var.setHint(xo6.M0(2131746744, null));
        g10Var.setTextSize(1, 15.0f);
        g10Var.setMaxLines(Integer.MAX_VALUE);
        g10Var.setBackground(null);
        g10Var.setImeOptions(268435462);
        g10Var.setInputType(g10Var.getInputType() | 16384);
        g10Var.addTextChangedListener(new os6(this, (byte) 10));
        dd ddVar = new dd(activity);
        this.b = ddVar;
        int i = l8c.Ei;
        l4a d0 = l8c.d0(l8c.u0(i, h8cVar), 1, -1);
        j9c M = n9c.M(i);
        ddVar.setBackground(d0);
        n9c.j(ddVar, d0, null, M, h8cVar);
        anf.a(ddVar);
        zx8 zx8Var = new zx8(getContext(), 36);
        this.c = zx8Var;
        l4a d02 = l8c.d0(l8c.u0(i, h8cVar), 1, -1);
        j9c M2 = n9c.M(i);
        zx8Var.setBackground(d02);
        n9c.j(zx8Var, d02, null, M2, h8cVar);
        zx8Var.setOnClickListener(new r46(this, yx1Var, (byte) 26));
        anf.a(zx8Var);
        p5b p5bVar = new p5b(getContext());
        this.f = p5bVar;
        p5bVar.setTextSize(13);
        p5bVar.setGravity(17);
        p5bVar.setTranslationY(cn.M(44.0f));
        p5bVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, mgf.c(-2.0f, -1));
        b6Var2.addView(p5bVar, mgf.e(54, 24, 53));
        b6Var2.addView(ddVar, mgf.e(44, 44, 51));
        b6Var2.addView(zx8Var, mgf.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(g10Var, mgf.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        g10Var.setPadding(cn.M(5.0f), cn.M(11.0f), cn.M(5.0f), cn.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.j7));
    }

    public ay8 getAttachedMedia() {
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
        kg2 kg2Var;
        xx8 xx8Var;
        eg2 eg2Var = this.n;
        if (eg2Var != null) {
            int i1 = eg2Var.getMessageObject().i1();
            if (this.n.isAttachedToWindow() && this.r == i1 && (kg2Var = this.n.A2) != null && (xx8Var = kg2Var.l) != null && kg2Var.s) {
                Rect bounds = xx8Var.getBounds();
                Rect rect = this.I;
                rect.set(bounds);
                eg2 eg2Var2 = this.n;
                int[] iArr = this.H;
                eg2Var2.getLocationInWindow(iArr);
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
            hq1 hq1Var = this.s;
            if (hq1Var != null) {
                hq1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(eg2 eg2Var) {
        this.n = eg2Var;
        this.r = eg2Var.getMessageObject().i1();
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
        yx1 yx1Var;
        try {
            p5b p5bVar = this.f;
            if (p5bVar != null && (yx1Var = this.d) != null) {
                p5bVar.setTextColor(or2.f(this.M.e, l8c.u0(l8c.u6, yx1Var.getResourceProvider()), l8c.u0(l8c.j7, yx1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
