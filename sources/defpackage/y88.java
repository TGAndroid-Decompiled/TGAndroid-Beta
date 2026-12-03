package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class y88 extends FrameLayout implements otb {
    public final TextView a;
    public mqb b;
    public final bm c;
    public final z88 d;

    public y88(z88 z88Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = z88Var;
        int i3 = wtb.d6;
        g98 g98Var = z88Var.q0;
        uub.h(i3, g98Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.G6, g98Var.getResourceProvider());
        boolean z = z88Var.n0;
        boolean z2 = g98Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752270;
            } else {
                i2 = 2131743371;
            }
            textView.setText(of6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752283;
            } else {
                i = 2131743374;
            }
            textView.setText(of6.M0(i, null));
        }
        addView(textView, sye.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new bm(ol.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        pg7 pg7Var;
        og7 d;
        int i2;
        rtb rtbVar;
        rtb rtbVar2;
        rtb rtbVar3;
        rtb rtbVar4;
        z88 z88Var = this.d;
        g98 g98Var = z88Var.q0;
        int i3 = z88Var.h;
        if (i3 < 0) {
            int i4 = wtb.s8;
            if (ol.B(g98Var.getThemedColor(i4)) > 0.8f) {
                int i5 = wtb.n6;
                rtbVar4 = ((e) g98Var).resourceProvider;
                return wtb.v0(i5, rtbVar4);
            } else if (ol.B(g98Var.getThemedColor(i4)) < 0.2f) {
                int i6 = wtb.A8;
                rtbVar3 = ((e) g98Var).resourceProvider;
                return wtb.p1(0.5f, wtb.v0(i6, rtbVar3));
            } else {
                int i7 = wtb.d6;
                rtbVar = ((e) g98Var).resourceProvider;
                int v0 = wtb.v0(i7, rtbVar);
                rtbVar2 = ((e) g98Var).resourceProvider;
                return wtb.v(v0, wtb.p1(0.7f, g98.z0(wtb.v0(i4, rtbVar2))));
            }
        } else if (i3 < 7) {
            return g98Var.getThemedColor(wtb.r8[i3]);
        } else {
            if (z88Var.n0) {
                i2 = ((e) g98Var).currentAccount;
                pg7Var = yg7.s1(i2).F3;
            } else {
                i = ((e) g98Var).currentAccount;
                pg7Var = yg7.s1(i).G3;
            }
            if (pg7Var != null && (d = pg7Var.d(z88Var.h)) != null) {
                return d.f();
            }
            return g98Var.getThemedColor(wtb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        z88 z88Var = this.d;
        long j = z88Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        bm bmVar = this.c;
        if (i2 != 0) {
            bmVar.j(j, z);
            this.b = null;
            return;
        }
        bmVar.g(null, z);
        if (this.b == null) {
            if (z88Var.q0.a) {
                i = 2131752269;
            } else {
                i = 2131743370;
            }
            this.b = new mqb(of6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = of6.a0;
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
        if (of6.a0) {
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
        mqb mqbVar = this.b;
        if (mqbVar != null) {
            mqbVar.c((getMeasuredWidth() - this.b.j()) - ol.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(wtb.q6), canvas);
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
        g98 g98Var = this.d.q0;
        setBackgroundColor(g98Var.getThemedColor(wtb.d6));
        this.a.setTextColor(g98Var.getThemedColor(wtb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
