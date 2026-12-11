package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w08 extends vy0 {
    public final long h1;
    public final long i1;
    public final EditTextBoldCursor j1;
    public final TextView k1;
    public final TextView l1;
    public final l61 m1;
    public final TextView n1;
    public long o1;
    public int p1;
    public boolean q1;
    public long r1;
    public boolean s1;
    public boolean t1;

    public w08(int i, ewb ewbVar, xkc xkcVar, Context context) {
        super(1, ewbVar, context, true);
        this.a = i;
        fs fsVar = li7.s1(i).n4;
        this.h1 = Math.max(fsVar.q.f(), 10000000L);
        long f = fsVar.r.f();
        this.i1 = f;
        this.O0 = true;
        this.y = true;
        int i2 = jwb.a7;
        p0(i2);
        H(i2);
        this.a0 = i2;
        LinearLayout j = gp9.j(context, 1);
        TextView textView = new TextView(context);
        this.n1 = textView;
        textView.setText(jh6.M0(2131749453, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        textView.setGravity(8388627);
        hxb.X(textView, jwb.G6, ewbVar);
        j.addView(textView, b1f.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout y0 = v08.y0(context, ewbVar);
        j.addView(y0, b1f.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(jh6.M0(2131749459, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(am.o());
        hxb.X(textView2, jwb.L6, ewbVar);
        y0.addView(textView2, b1f.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        y0.addView(frameLayout, b1f.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231966);
        frameLayout.addView(imageView, b1f.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.j1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(am.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(f / 1000000000).length() + 3)});
        editTextBoldCursor.setCursorColor(jwb.w0(jwb.o6, ewbVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(jwb.w0(jwb.H6, ewbVar));
        frameLayout.addView(editTextBoldCursor, b1f.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        hxb.X(textView3, jwb.y6, ewbVar);
        TextView l = zr8.l(frameLayout, textView3, b1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f), context);
        this.l1 = l;
        l.setTextSize(1, 14.0f);
        j.addView(l, b1f.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        l61 i3 = gwb.i(24, ewbVar, context, true);
        this.m1 = i3;
        i3.setOnClickListener(new gx5(this, xkcVar, (byte) 17));
        j.addView(i3, b1f.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.N = j;
        qf0 qf0Var = new qf0(context, i, ik.b, ewbVar);
        qf0Var.a();
        n7f.a(qf0Var);
        qf0Var.setOnClickListener(new f20((byte) 11));
        this.c.addView(qf0Var, b1f.d(-2, -2.0f, 49, 0.0f, (am.m / am.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new rl6(this, (byte) 6));
        y0(0L);
    }

    @Override
    public final void show() {
        super.show();
        am.g3(new qa7(this, (byte) 26), 50L);
    }

    public final void y0(long j) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        ik ikVar = ik.b;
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
            i2 = jwb.G6;
        } else {
            i2 = jwb.q7;
        }
        hxb.X(editTextBoldCursor, i2, this.H0);
        TextView textView = this.k1;
        mj0.h();
        textView.setText(mj0.f("USD", 2, (long) ((j / 1.0E9d) * li7.s1(this.a).n4.k.i * 100.0d), false));
        int i7 = this.p1;
        int i8 = i7 & 2;
        TextView textView2 = this.l1;
        if (i8 != 0) {
            gp9.r(null, null, 2131749458, new Object[]{hk.j(this.i1, ikVar).d()}, textView2);
        } else if ((i7 & 1) != 0) {
            gp9.r(null, null, 2131749457, new Object[]{hk.j(this.h1, ikVar).d()}, textView2);
        } else {
            if (!this.q1 && !this.t1) {
                i3 = 2131749464;
            } else {
                i3 = 2131749463;
            }
            textView2.setText(jh6.M0(i3, null));
        }
        TextView textView3 = this.l1;
        if (this.p1 == 0) {
            i4 = jwb.y6;
        } else {
            i4 = jwb.q7;
        }
        hxb.X(textView3, i4, this.H0);
        l61 l61Var = this.m1;
        if (this.q1) {
            i5 = 2131749594;
        } else {
            i5 = 2131749460;
        }
        l61Var.i(jh6.a0(null, null, i5, hk.j(j, ikVar).b()), true, true);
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
        zr8.s(animate, f, 180L);
    }
}
