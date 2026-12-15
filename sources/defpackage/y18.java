package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y18 extends vy0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final o61 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public y18(int i, rxb rxbVar, qmc qmcVar, Context context) {
        super(1, rxbVar, context, true);
        this.a = i;
        gs gsVar = ij7.s1(i).n4;
        this.h1 = Math.max(gsVar.q.f(), 10000000L);
        long f = gsVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = vxb.U6;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout i3 = ms9.i(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(fi6.M0(2131749444, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(8388627);
        xyb.X(textView, vxb.A6, rxbVar);
        i3.addView(textView, x2f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = x18.y0(context, rxbVar);
        i3.addView(y0, x2f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(fi6.M0(2131749450, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        xyb.X(textView2, vxb.F6, rxbVar);
        y0.addView(textView2, x2f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, x2f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231966);
        frameLayout.addView(imageView, x2f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(vxb.u0(vxb.i6, rxbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(vxb.u0(vxb.B6, rxbVar));
        frameLayout.addView(editTextBoldCursor, x2f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        xyb.X(textView3, vxb.s6, rxbVar);
        TextView l = zs8.l(frameLayout, textView3, x2f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        i3.addView(l, x2f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o61 i4 = c4c.i(24, rxbVar, context, true);
        this.m1 = i4;
        i4.setOnClickListener(new cy5(this, qmcVar, (byte) 17));
        i3.addView(i4, x2f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        rf0 rf0Var = new rf0(context, i, jk.b, rxbVar);
        rf0Var.a();
        h9f.a(rf0Var);
        rf0Var.setOnClickListener(new f20((byte) 11));
        this.c.addView(rf0Var, x2f.d(-2, -2.0f, 49, 0.0f, (bm.m / bm.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new nm6(this, (byte) 6));
        y0(0L);
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new z97(this, (byte) 28), 50L);
    }

    public final void y0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        jk jkVar = jk.b;
        this.o1 = j;
        boolean z = false;
        this.p1 = 0;
        if (j > this.i1) {
            this.p1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i6 > 0 && j < this.h1) {
            i |= 1;
            this.p1 = i;
        }
        EditTextBoldCursor editTextBoldCursor = this.j1;
        if (i == 0) {
            i2 = vxb.A6;
        } else {
            i2 = vxb.k7;
        }
        xyb.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.k1;
        mj0.h();
        textView.setText(mj0.f("USD", 2, (long) ((j / 1.0E9d) * ij7.s1(this.a).n4.k.i * 100.0d), false));
        int i7 = this.p1;
        int i8 = i7 & 2;
        TextView textView2 = this.l1;
        if (i8 != 0) {
            ms9.q(null, null, 2131749449, new Object[]{ik.j(this.i1, jkVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            ms9.q(null, null, 2131749448, new Object[]{ik.j(this.h1, jkVar).d()}, textView2);
        } else {
            if (!this.q1 && !this.t1) {
                i3 = 2131749455;
            } else {
                i3 = 2131749454;
            }
            textView2.setText(fi6.M0(i3, null));
        }
        TextView textView3 = this.l1;
        if (this.p1 == 0) {
            i4 = vxb.s6;
        } else {
            i4 = vxb.k7;
        }
        xyb.X(textView3, i4, this.H0);
        o61 o61Var = this.m1;
        if (this.q1) {
            i5 = 2131749585;
        } else {
            i5 = 2131749451;
        }
        o61Var.i(fi6.a0(null, null, i5, ik.j(j, jkVar).b()), true, true);
        if (i6 > 0 && this.p1 == 0 && (!this.q1 || j != this.r1)) {
            z = true;
        }
        this.m1.setEnabled(z);
        this.m1.setClickable(z);
        ViewPropertyAnimator animate = this.m1.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        zs8.t(animate, f, 180L);
    }
}
