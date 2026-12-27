package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;
public final class z98 extends d01 {
    public static final int[] y1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public final TL_stars.TL_starGiftUnique k1;
    public final long l1;
    public final mab m1;
    public final String n1;
    public final long o1;
    public final long p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final pj6 s1;
    public final TextView t1;
    public final z71 u1;
    public long v1;
    public int w1;
    public int x1;

    public z98(int i, long j, mab mabVar, krd krdVar, Context context, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(1, krdVar, context, true);
        this.w1 = 172800;
        this.a = i;
        this.k1 = tL_starGiftUnique;
        this.l1 = j;
        this.m1 = mabVar;
        this.n1 = u98.j(tL_starGiftUnique);
        HashMap hashMap = b98.a;
        long j2 = tL_starGiftUnique.offer_min_amount;
        this.o1 = j2 <= 0 ? 1000000000L : j2;
        this.p1 = 1000000000000000L;
        this.R0 = true;
        this.y = true;
        int i2 = ord.U6;
        q0(i2);
        G(i2);
        this.d0 = i2;
        LinearLayout j3 = de9.j(context, 1);
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131749534, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(8388627);
        int i3 = ord.A6;
        qsd.X(textView, i3, krdVar);
        j3.addView(textView, tzg.k(22.0f, 0.0f, 22.0f, 4.0f, -1, 52));
        LinearLayout z0 = z0(context, this.K0);
        j3.addView(z0, tzg.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(context);
        textView2.setText(qo6.M0(2131749453, null));
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(an.o());
        qsd.X(textView2, ord.F6, krdVar);
        z0.addView(textView2, tzg.k(18.0f, 15.0f, 18.0f, 0.0f, -1, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        z0.addView(frameLayout, tzg.k(0.0f, 2.0f, 0.0f, 4.0f, -1, 52));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231971);
        frameLayout.addView(imageView, tzg.d(22, 22.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.q1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(22.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 20.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setInputType(8194);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
        int i4 = ord.i6;
        editTextBoldCursor.setCursorColor(ord.u0(i4, krdVar));
        editTextBoldCursor.setHintText("0");
        editTextBoldCursor.setHintColor(ord.u0(ord.B6, krdVar));
        frameLayout.addView(editTextBoldCursor, tzg.d(-1, -1.0f, 119, 50.0f, 0.0f, 120.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.r1 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setGravity(21);
        textView3.setSingleLine(true);
        int i5 = ord.s6;
        qsd.X(textView3, i5, krdVar);
        frameLayout.addView(textView3, tzg.d(-2, -1.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        pj6 pj6Var = new pj6(context, krdVar);
        this.s1 = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setLinkTextColor(ord.u0(i4, krdVar));
        j3.addView(pj6Var, tzg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        LinearLayout z02 = z0(context, this.K0);
        z02.setOrientation(0);
        z02.setGravity(16);
        j3.addView(z02, tzg.k(12.0f, 20.0f, 12.0f, 0.0f, -1, 50));
        TextView textView4 = new TextView(context);
        kl4.u(16.0f, 2131749578, 1, textView4, null);
        qsd.X(textView4, i3, krdVar);
        TextView l = de9.l(z02, textView4, tzg.q(0, -2, 1.0f, 16, 18, 0, 8, 0), context);
        this.t1 = l;
        l.setTextSize(1, 16.0f);
        l.setGravity(16);
        l.setCompoundDrawablePadding(an.M(4.0f));
        qsd.X(l, i4, krdVar);
        z02.addView(l, tzg.t(-2, -1, 16, 0, 0, 14, 0));
        z02.setOnClickListener(new w98(this, (byte) 0));
        TextView textView5 = new TextView(context);
        kl4.u(14.0f, 2131749462, 1, textView5, null);
        qsd.X(textView5, i5, krdVar);
        j3.addView(textView5, tzg.k(24.0f, 9.0f, 24.0f, 0.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        this.u1 = g;
        g.setOnClickListener(new w98(this, (byte) 1));
        j3.addView(g, tzg.k(12.0f, 22.0f, 12.0f, 12.0f, -1, 48));
        this.Q = j3;
        ah0 ah0Var = new ah0(context, i, il.b, krdVar);
        ah0Var.a();
        m6h.a(ah0Var);
        ah0Var.setOnClickListener(new o30((byte) 11));
        this.c.addView(ah0Var, tzg.d(-2, -2.0f, 49, 0.0f, (an.m / an.p) + 8.0f, 0.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new y98(this));
        B0(172800);
        A0(0L);
    }

    public static LinearLayout z0(Context context, krd krdVar) {
        LinearLayout j = de9.j(context, 1);
        int M = an.M(16.0f);
        int i = ord.X5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        j.setBackground(Z);
        qsd.j(j, Z, M2, null, krdVar);
        return j;
    }

    public final void A0(long j) {
        int i;
        int i2;
        int i3;
        this.v1 = j;
        boolean z = false;
        this.x1 = 0;
        int i4 = (j > this.p1 ? 1 : (j == this.p1 ? 0 : -1));
        if (i4 > 0) {
            this.x1 = 2;
            i = 2;
        } else {
            i = 0;
        }
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 > 0 && j < this.o1) {
            this.x1 = i | 1;
        }
        if (i5 > 0 && i4 <= 0 && c.F(this.a).C() < j) {
            this.x1 |= 4;
        }
        EditTextBoldCursor editTextBoldCursor = this.q1;
        if (this.x1 == 0) {
            i2 = ord.A6;
        } else {
            i2 = ord.k7;
        }
        qsd.X(editTextBoldCursor, i2, this.K0);
        TextView textView = this.r1;
        vk0.h();
        textView.setText(vk0.f("USD", 2, (long) ((j / 1.0E9d) * kq7.w1(this.a).r4.k.i * 100.0d), false));
        il ilVar = il.b;
        String str = this.n1;
        pj6 pj6Var = this.s1;
        pj6Var.setOnClickListener(null);
        int i6 = this.x1;
        float f = 1.0f;
        if ((i6 & 2) != 0) {
            pj6Var.setText(an.X2(qo6.a0(null, null, 2131749456, hl.j(this.p1, ilVar).o(2).d(), str)));
        } else if ((i6 & 1) != 0) {
            pj6Var.setText(an.X2(qo6.a0(null, null, 2131749454, hl.j(this.o1, ilVar).p().d(), str)));
        } else if ((i6 & 4) != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.J2(qo6.M0(2131749450, null), true, an.M(2.6666667f), an.M(1.0f)));
            int indexOf = spannableStringBuilder.toString().indexOf(46) + 1;
            if (indexOf > 0 && indexOf < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ord.u0(ord.i6, this.K0)), indexOf, spannableStringBuilder.length(), 33);
            }
            pj6Var.setText(spannableStringBuilder);
            pj6Var.setOnClickListener(new w98(this, (byte) 2));
        } else {
            pj6Var.setText(an.X2(qo6.a0(null, null, 2131749455, str)));
        }
        if (this.x1 == 0) {
            i3 = ord.s6;
        } else {
            i3 = ord.k7;
        }
        qsd.X(pj6Var, i3, this.K0);
        this.u1.i(qo6.a0(null, null, 2131749470, hl.j(j, ilVar).b()), true, true);
        if (i5 > 0 && this.x1 == 0) {
            z = true;
        }
        this.u1.setEnabled(z);
        this.u1.setClickable(z);
        ViewPropertyAnimator animate = this.u1.animate();
        if (!z) {
            f = 0.6f;
        }
        g19.t(animate, f, 180L);
    }

    public final void B0(int i) {
        this.w1 = i;
        String G = qo6.G(i / 3600, "GiftOfferHours", new Object[0]);
        TextView textView = this.t1;
        textView.setText(G);
        Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.i6, this.K0), PorterDuff.Mode.SRC_IN));
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
    }

    @Override
    public final void show() {
        super.show();
        an.i3(new x98(this, (byte) 0), 50L);
    }
}
