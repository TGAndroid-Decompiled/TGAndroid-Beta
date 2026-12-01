package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wx7 extends yx0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final o51 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public wx7(int i, ysb ysbVar, shc shcVar, Context context) {
        super(1, ysbVar, context, true);
        this.a = i;
        fr frVar = fg7.s1(i).l4;
        this.h1 = Math.max(frVar.q.f(), 10000000L);
        long f = frVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = ctb.a7;
        p0(i2);
        I(i2);
        this.a0 = i2;
        LinearLayout i3 = mm9.i(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(ve6.M0(2131749469, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(8388627);
        aub.X(textView, ctb.G6, ysbVar);
        i3.addView(textView, uxe.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = vx7.y0(context, ysbVar);
        i3.addView(y0, uxe.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(ve6.M0(2131749475, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        aub.X(textView2, ctb.L6, ysbVar);
        y0.addView(textView2, uxe.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, uxe.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231964);
        frameLayout.addView(imageView, uxe.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(ctb.v0(ctb.o6, ysbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(ctb.v0(ctb.H6, ysbVar));
        frameLayout.addView(editTextBoldCursor, uxe.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        aub.X(textView3, ctb.y6, ysbVar);
        TextView l = yo8.l(frameLayout, textView3, uxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        i3.addView(l, uxe.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        o51 i4 = nsb.i(24, ysbVar, context, true);
        this.m1 = i4;
        i4.setOnClickListener(new xy5(this, shcVar, (byte) 14));
        i3.addView(i4, uxe.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = i3;
        se0 se0Var = new se0(context, i, oj.b, ysbVar);
        se0Var.a();
        f4f.a(se0Var);
        se0Var.setOnClickListener(new i10((byte) 11));
        this.c.addView(se0Var, uxe.d(-2, -2.0f, 49, 0.0f, (gl.m / gl.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new vk6(this, (byte) 4));
        y0(0L);
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new gg7(this, (byte) 17), 50L);
    }

    public final void y0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        oj ojVar = oj.b;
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
            i2 = ctb.G6;
        } else {
            i2 = ctb.q7;
        }
        aub.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.k1;
        ni0.h();
        textView.setText(ni0.f("USD", 2, (long) ((j / 1.0E9d) * fg7.s1(this.a).l4.k.i * 100.0d), false));
        int i7 = this.p1;
        int i8 = i7 & 2;
        TextView textView2 = this.l1;
        if (i8 != 0) {
            mm9.q(null, null, 2131749474, new Object[]{nj.j(this.i1, ojVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            mm9.q(null, null, 2131749473, new Object[]{nj.j(this.h1, ojVar).d()}, textView2);
        } else {
            if (!this.q1 && !this.t1) {
                i3 = 2131749480;
            } else {
                i3 = 2131749479;
            }
            textView2.setText(ve6.M0(i3, null));
        }
        TextView textView3 = this.l1;
        if (this.p1 == 0) {
            i4 = ctb.y6;
        } else {
            i4 = ctb.q7;
        }
        aub.X(textView3, i4, this.H0);
        o51 o51Var = this.m1;
        if (this.q1) {
            i5 = 2131749607;
        } else {
            i5 = 2131749476;
        }
        o51Var.i(ve6.a0(null, null, i5, nj.j(j, ojVar).b()), true, true);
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
        yo8.s(animate, f, 180L);
    }
}
