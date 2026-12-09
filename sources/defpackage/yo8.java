package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class yo8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, fwb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final nn0 I;
    public final nn0 J;
    public final a00 a;
    public final ep4 b;
    public final zo8 c;
    public final kw1 d;
    public final FrameLayout.LayoutParams e;
    public final qua f;
    public ap8 h;
    public vd2 n;
    public int r;
    public so1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public yo8(kw1 kw1Var, iwb iwbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        p68 p68Var = new p68(this, (byte) 9);
        t63 t63Var = t63.h;
        this.I = new nn0(0, p68Var, t63Var, 380L, false);
        this.J = new nn0(0, new p68(this, (byte) 9), t63Var, 380L, false);
        this.d = kw1Var;
        this.y = kw1Var.getMessagesController().n4.V.f();
        a00 a00Var = new a00(this, activity, iwbVar, (byte) 1);
        this.a = a00Var;
        a00Var.setAllowTextEntitiesIntersection(true);
        lxb.X(a00Var, nwb.G6, iwbVar);
        lxb.G(a00Var, nwb.Xc, iwbVar);
        lxb.D(a00Var, nwb.H6, iwbVar);
        a00Var.setHint(kh6.M0(2131746849, null));
        a00Var.setTextSize(1, 15.0f);
        a00Var.setMaxLines(Integer.MAX_VALUE);
        a00Var.setBackground(null);
        a00Var.setImeOptions(268435462);
        a00Var.setInputType(a00Var.getInputType() | 16384);
        a00Var.addTextChangedListener(new sl6(this, (byte) 9));
        ep4 ep4Var = new ep4(activity);
        this.b = ep4Var;
        int i = nwb.Ki;
        pg0 f0 = nwb.f0(nwb.w0(i, iwbVar), 1, -1);
        hxb M = lxb.M(i);
        ep4Var.setBackground(f0);
        lxb.j(ep4Var, f0, null, M, iwbVar);
        w7f.a(ep4Var);
        zo8 zo8Var = new zo8(getContext(), 36);
        this.c = zo8Var;
        pg0 f02 = nwb.f0(nwb.w0(i, iwbVar), 1, -1);
        hxb M2 = lxb.M(i);
        zo8Var.setBackground(f02);
        lxb.j(zo8Var, f02, null, M2, iwbVar);
        zo8Var.setOnClickListener(new ix5(this, kw1Var, (byte) 26));
        w7f.a(zo8Var);
        qua quaVar = new qua(getContext());
        this.f = quaVar;
        quaVar.setTextSize(13);
        quaVar.setGravity(17);
        quaVar.setTranslationY(bm.M(44.0f));
        quaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, k1f.c(-2.0f, -1));
        b6Var2.addView(quaVar, k1f.e(54, 24, 53));
        b6Var2.addView(ep4Var, k1f.e(44, 44, 51));
        b6Var2.addView(zo8Var, k1f.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(a00Var, k1f.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        a00Var.setPadding(bm.M(5.0f), bm.M(11.0f), bm.M(5.0f), bm.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.p7));
    }

    public ap8 getAttachedMedia() {
        return this.h;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.G = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.G;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.G.removeOnPreDrawListener(this);
        }
        this.G = null;
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onPreDraw() {
        be2 be2Var;
        xo8 xo8Var;
        vd2 vd2Var = this.n;
        if (vd2Var != null) {
            int f1 = vd2Var.getMessageObject().f1();
            if (this.n.isAttachedToWindow() && this.r == f1 && (be2Var = this.n.w2) != null && (xo8Var = be2Var.l) != null && be2Var.s) {
                Rect bounds = xo8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                vd2 vd2Var2 = this.n;
                int[] iArr = this.E;
                vd2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(bm.M(0.66f) + rect.top);
                return true;
            }
            so1 so1Var = this.s;
            if (so1Var != null) {
                so1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(vd2 vd2Var) {
        this.n = vd2Var;
        this.r = vd2Var.getMessageObject().f1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            ep4 ep4Var = this.b;
            ((Drawable) ep4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) ep4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            a00 a00Var = this.a;
            a00Var.setCursorColor(i);
            a00Var.setHandlesColor(i);
            a00Var.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        kw1 kw1Var;
        try {
            qua quaVar = this.f;
            if (quaVar != null && (kw1Var = this.d) != null) {
                quaVar.setTextColor(vo2.f(this.J.e, nwb.w0(nwb.A6, kw1Var.getResourceProvider()), nwb.w0(nwb.p7, kw1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
