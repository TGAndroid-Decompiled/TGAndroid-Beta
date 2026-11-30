package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class zi8 extends FrameLayout implements ViewTreeObserver.OnPreDrawListener, hqb {
    public final int[] E;
    public final Rect F;
    public ViewTreeObserver G;
    public int H;
    public final fm0 I;
    public final fm0 J;
    public final py a;
    public final sm4 b;
    public final aj8 c;
    public final cv1 d;
    public final FrameLayout.LayoutParams e;
    public final qoa f;
    public bj8 h;
    public ec2 n;
    public int r;
    public in1 s;
    public final b6 w;
    public final b6 x;
    public final int y;

    public zi8(cv1 cv1Var, kqb kqbVar, Activity activity) {
        super(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        this.e = layoutParams;
        this.E = new int[2];
        this.F = new Rect();
        t08 t08Var = new t08(this, (byte) 9);
        t43 t43Var = t43.h;
        this.I = new fm0(0, t08Var, t43Var, 380L, false);
        this.J = new fm0(0, new t08(this, (byte) 9), t43Var, 380L, false);
        this.d = cv1Var;
        this.y = cv1Var.getMessagesController().l4.T.f();
        py pyVar = new py(this, activity, kqbVar, (byte) 1);
        this.a = pyVar;
        pyVar.setAllowTextEntitiesIntersection(true);
        nrb.X(pyVar, pqb.G6, kqbVar);
        nrb.G(pyVar, pqb.Xc, kqbVar);
        nrb.D(pyVar, pqb.H6, kqbVar);
        pyVar.setHint(sc6.M0(2131746902, null));
        pyVar.setTextSize(1, 15.0f);
        pyVar.setMaxLines(Integer.MAX_VALUE);
        pyVar.setBackground(null);
        pyVar.setImeOptions(268435462);
        pyVar.setInputType(pyVar.getInputType() | 16384);
        pyVar.addTextChangedListener(new si6(this, (byte) 7));
        sm4 sm4Var = new sm4(activity);
        this.b = sm4Var;
        int i = pqb.Mi;
        hf0 f0 = pqb.f0(pqb.v0(i, kqbVar), 1, -1);
        jrb M = nrb.M(i);
        sm4Var.setBackground(f0);
        nrb.j(sm4Var, f0, null, M, kqbVar);
        g1f.a(sm4Var);
        aj8 aj8Var = new aj8(getContext(), 36);
        this.c = aj8Var;
        hf0 f02 = pqb.f0(pqb.v0(i, kqbVar), 1, -1);
        jrb M2 = nrb.M(i);
        aj8Var.setBackground(f02);
        nrb.j(aj8Var, f02, null, M2, kqbVar);
        aj8Var.setOnClickListener(new vw5(this, cv1Var, (byte) 23));
        g1f.a(aj8Var);
        qoa qoaVar = new qoa(getContext());
        this.f = qoaVar;
        qoaVar.setTextSize(13);
        qoaVar.setGravity(17);
        qoaVar.setTranslationY(gl.M(44.0f));
        qoaVar.setVisibility(8);
        b6 b6Var = new b6(activity, (byte) 28);
        this.x = b6Var;
        addView(b6Var, layoutParams);
        b6 b6Var2 = new b6(activity, (byte) 27);
        this.w = b6Var2;
        b6Var.addView(b6Var2, que.c(-2.0f, -1));
        b6Var2.addView(qoaVar, que.e(54, 24, 53));
        b6Var2.addView(sm4Var, que.e(44, 44, 51));
        b6Var2.addView(aj8Var, que.d(44, 44.0f, 53, 0.0f, 0.0f, 5.0f, 0.0f));
        b6Var2.addView(pyVar, que.d(-1, -2.0f, 119, 39.0f, 0.0f, 47.0f, 0.0f));
        pyVar.setPadding(gl.M(5.0f), gl.M(11.0f), gl.M(5.0f), gl.M(11.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.p7));
    }

    public bj8 getAttachedMedia() {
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
        kc2 kc2Var;
        yi8 yi8Var;
        ec2 ec2Var = this.n;
        if (ec2Var != null) {
            int e1 = ec2Var.getMessageObject().e1();
            if (this.n.isAttachedToWindow() && this.r == e1 && (kc2Var = this.n.x2) != null && (yi8Var = kc2Var.l) != null && kc2Var.s) {
                Rect bounds = yi8Var.getBounds();
                Rect rect = this.F;
                rect.set(bounds);
                ec2 ec2Var2 = this.n;
                int[] iArr = this.E;
                ec2Var2.getLocationInWindow(iArr);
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
                b6Var.setTranslationY(gl.M(0.66f) + rect.top);
                return true;
            }
            in1 in1Var = this.s;
            if (in1Var != null) {
                in1Var.run();
                this.s = null;
            }
        }
        return true;
    }

    public void setAnimatedVisibility(float f) {
        this.w.setAlpha(f);
    }

    public void setCellToWatch(ec2 ec2Var) {
        this.n = ec2Var;
        this.r = ec2Var.getMessageObject().e1();
    }

    public void setColor(int i) {
        if (this.H != i) {
            this.H = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
            sm4 sm4Var = this.b;
            ((Drawable) sm4Var.c).setColorFilter(porterDuffColorFilter);
            ((Drawable) sm4Var.d).setColorFilter(porterDuffColorFilter);
            this.c.a.setColorFilter(porterDuffColorFilter);
            py pyVar = this.a;
            pyVar.setCursorColor(i);
            pyVar.setHandlesColor(i);
            pyVar.setHintTextColor(i);
        }
    }

    @Override
    public final void updateColors() {
        cv1 cv1Var;
        try {
            qoa qoaVar = this.f;
            if (qoaVar != null && (cv1Var = this.d) != null) {
                qoaVar.setTextColor(en2.f(this.J.e, pqb.v0(pqb.A6, cv1Var.getResourceProvider()), pqb.v0(pqb.p7, cv1Var.getResourceProvider())));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
