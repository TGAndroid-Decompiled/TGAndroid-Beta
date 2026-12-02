package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class z88 extends FrameLayout implements ptb {
    public final TextView a;
    public nqb b;
    public final bm c;
    public final a98 d;

    public z88(a98 a98Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = a98Var;
        int i3 = xtb.d6;
        h98 h98Var = a98Var.q0;
        vub.h(i3, h98Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        vub.X(textView, xtb.G6, h98Var.getResourceProvider());
        boolean z = a98Var.n0;
        boolean z2 = h98Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752270;
            } else {
                i2 = 2131743371;
            }
            textView.setText(pf6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752283;
            } else {
                i = 2131743374;
            }
            textView.setText(pf6.M0(i, null));
        }
        addView(textView, tye.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new bm(ol.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        qg7 qg7Var;
        pg7 d;
        int i2;
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        a98 a98Var = this.d;
        h98 h98Var = a98Var.q0;
        int i3 = a98Var.h;
        if (i3 < 0) {
            int i4 = xtb.s8;
            if (ol.B(h98Var.getThemedColor(i4)) > 0.8f) {
                int i5 = xtb.n6;
                stbVar4 = ((e) h98Var).resourceProvider;
                return xtb.v0(i5, stbVar4);
            } else if (ol.B(h98Var.getThemedColor(i4)) < 0.2f) {
                int i6 = xtb.A8;
                stbVar3 = ((e) h98Var).resourceProvider;
                return xtb.p1(0.5f, xtb.v0(i6, stbVar3));
            } else {
                int i7 = xtb.d6;
                stbVar = ((e) h98Var).resourceProvider;
                int v0 = xtb.v0(i7, stbVar);
                stbVar2 = ((e) h98Var).resourceProvider;
                return xtb.v(v0, xtb.p1(0.7f, h98.z0(xtb.v0(i4, stbVar2))));
            }
        } else if (i3 < 7) {
            return h98Var.getThemedColor(xtb.r8[i3]);
        } else {
            if (a98Var.n0) {
                i2 = ((e) h98Var).currentAccount;
                qg7Var = zg7.s1(i2).F3;
            } else {
                i = ((e) h98Var).currentAccount;
                qg7Var = zg7.s1(i).G3;
            }
            if (qg7Var != null && (d = qg7Var.d(a98Var.h)) != null) {
                return d.f();
            }
            return h98Var.getThemedColor(xtb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        a98 a98Var = this.d;
        long j = a98Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bm bmVar = this.c;
        if (i2 != 0) {
            bmVar.j(j, z);
            this.b = null;
            return;
        }
        bmVar.g(null, z);
        if (this.b == null) {
            if (a98Var.q0.a) {
                i = 2131752269;
            } else {
                i = 2131743370;
            }
            this.b = new nqb(pf6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = pf6.a0;
        bm bmVar = this.c;
        if (z) {
            width = ol.M(21.0f);
        } else {
            width = (getWidth() - bmVar.s) - ol.M(21.0f);
        }
        int height = getHeight();
        int i = bmVar.s;
        int i2 = bmVar.s;
        int i3 = (height - i) / 2;
        if (pf6.a0) {
            width2 = ol.M(21.0f) + i2;
        } else {
            width2 = getWidth() - ol.M(21.0f);
        }
        bmVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        bm bmVar = this.c;
        bmVar.k(valueOf);
        nqb nqbVar = this.b;
        if (nqbVar != null) {
            nqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(xtb.q6), canvas);
        } else {
            bmVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        h98 h98Var = this.d.q0;
        setBackgroundColor(h98Var.getThemedColor(xtb.d6));
        this.a.setTextColor(h98Var.getThemedColor(xtb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
