package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class y58 extends FrameLayout implements hqb {
    public final TextView a;
    public enb b;
    public final tl c;
    public final z58 d;

    public y58(z58 z58Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = z58Var;
        int i3 = pqb.d6;
        g68 g68Var = z58Var.q0;
        nrb.h(i3, g68Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        nrb.X(textView, pqb.G6, g68Var.getResourceProvider());
        boolean z = z58Var.n0;
        boolean z2 = g68Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752270;
            } else {
                i2 = 2131743377;
            }
            textView.setText(sc6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752283;
            } else {
                i = 2131743380;
            }
            textView.setText(sc6.M0(i, null));
        }
        addView(textView, que.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new tl(gl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        td7 td7Var;
        sd7 d;
        int i2;
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        kqb kqbVar4;
        z58 z58Var = this.d;
        g68 g68Var = z58Var.q0;
        int i3 = z58Var.h;
        if (i3 < 0) {
            int i4 = pqb.s8;
            if (gl.B(g68Var.getThemedColor(i4)) > 0.8f) {
                int i5 = pqb.n6;
                kqbVar4 = ((e) g68Var).resourceProvider;
                return pqb.v0(i5, kqbVar4);
            } else if (gl.B(g68Var.getThemedColor(i4)) < 0.2f) {
                int i6 = pqb.A8;
                kqbVar3 = ((e) g68Var).resourceProvider;
                return pqb.p1(0.5f, pqb.v0(i6, kqbVar3));
            } else {
                int i7 = pqb.d6;
                kqbVar = ((e) g68Var).resourceProvider;
                int v0 = pqb.v0(i7, kqbVar);
                kqbVar2 = ((e) g68Var).resourceProvider;
                return pqb.v(v0, pqb.p1(0.7f, g68.y0(pqb.v0(i4, kqbVar2))));
            }
        } else if (i3 < 7) {
            return g68Var.getThemedColor(pqb.r8[i3]);
        } else {
            if (z58Var.n0) {
                i2 = ((e) g68Var).currentAccount;
                td7Var = ce7.s1(i2).F3;
            } else {
                i = ((e) g68Var).currentAccount;
                td7Var = ce7.s1(i).G3;
            }
            if (td7Var != null && (d = td7Var.d(z58Var.h)) != null) {
                return d.f();
            }
            return g68Var.getThemedColor(pqb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        z58 z58Var = this.d;
        long j = z58Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.c;
        if (i2 != 0) {
            tlVar.j(j, z);
            this.b = null;
            return;
        }
        tlVar.g(null, z);
        if (this.b == null) {
            if (z58Var.q0.a) {
                i = 2131752269;
            } else {
                i = 2131743376;
            }
            this.b = new enb(sc6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = sc6.a0;
        tl tlVar = this.c;
        if (z) {
            width = gl.M(21.0f);
        } else {
            width = (getWidth() - tlVar.s) - gl.M(21.0f);
        }
        int height = getHeight();
        int i = tlVar.s;
        int i2 = tlVar.s;
        int i3 = (height - i) / 2;
        if (sc6.a0) {
            width2 = gl.M(21.0f) + i2;
        } else {
            width2 = getWidth() - gl.M(21.0f);
        }
        tlVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        tl tlVar = this.c;
        tlVar.k(valueOf);
        enb enbVar = this.b;
        if (enbVar != null) {
            enbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(pqb.q6), canvas);
        } else {
            tlVar.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        g68 g68Var = this.d.q0;
        setBackgroundColor(g68Var.getThemedColor(pqb.d6));
        this.a.setTextColor(g68Var.getThemedColor(pqb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
