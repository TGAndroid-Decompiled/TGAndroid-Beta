package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class yb7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final wie c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final long n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final Runnable y;

    public yb7(Context context, int i, xa7 xa7Var, Runnable runnable, wie wieVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        hfc hfcVar;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i6 = xa7Var.K1;
        this.a = i6;
        this.c = wieVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = xa7Var.k;
        this.H = currentTime - message.date;
        this.n = xa7.E0(message);
        this.r = xa7Var.j1();
        TLRPC.Message message2 = xa7Var.k;
        if (message2 == null) {
            i2 = 0;
        } else {
            i2 = message2.date;
        }
        this.s = i2;
        if (message2 == null) {
            i3 = 0;
        } else {
            i3 = message2.edit_date;
        }
        this.w = i3;
        if (message2 != null && (hfcVar = message2.fwd_from) != null) {
            i4 = hfcVar.date;
        } else {
            i4 = 0;
        }
        this.x = i4;
        ImageView imageView = new ImageView(context);
        addView(imageView, nqh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (gj7.w1(i6).r4.l0.f) {
                i5 = 2131232518;
            } else {
                i5 = 2131231805;
            }
        } else if (i == 2) {
            i5 = 2131231839;
        } else if (xa7.e5(xa7Var.k)) {
            i5 = 2131232313;
        } else {
            i5 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        cke.x(this, mutate, aje.z8, wieVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new th6(textView, nm.M(96.0f), nm.M(2.0f), wieVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = aje.d5;
        cke.Y(textView, cke.K(0.7f, i7), wieVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, nqh.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, nqh.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        cke.X(textView2, i7, wieVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = g59.l(linearLayout, textView2, nqh.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = nm.M(20.0f);
        int i8 = aje.X6;
        ShapeDrawable Z = aje.Z(M, aje.q1(0.75f, aje.u0(i8, wieVar)));
        yje K = cke.K(0.75f, i8);
        l.setBackground(Z);
        cke.j(l, Z, K, null, wieVar);
        cke.X(l, i7, wieVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(nm.M(5.33f), nm.M(2.0f), nm.M(5.33f), nm.M(2.33f));
        linearLayout.addView(l, nqh.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, wie wieVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        i81 i81Var = new i81(1, wieVar, context, false);
        i81Var.E(aje.u0(aje.b5, wieVar));
        boolean T3 = gj7.w1(i).T3();
        LinearLayout j2 = g59.j(context, 1);
        j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z) {
            i2 = 2131624095;
        } else {
            i2 = 2131624097;
        }
        imageView.f(i2, 70, 70, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(80.0f);
        int i9 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i9, wieVar));
        yje M2 = cke.M(i9);
        imageView.setBackground(I);
        cke.j(imageView, I, M2, null, wieVar);
        j2.addView((View) imageView, nqh.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        int i10 = aje.d5;
        cke.X(textView, i10, wieVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746611;
        } else {
            i3 = 2131746521;
        }
        textView.setText(ki6.M0(i3, null));
        j2.addView(textView, nqh.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        cke.X(textView2, i10, wieVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = n6f.k(gj7.w1(i).b2(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (T3) {
                i4 = 2131746607;
            } else {
                i4 = 2131746608;
            }
        } else if (T3) {
            i4 = 2131746517;
        } else {
            i4 = 2131746518;
        }
        g59.q(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, nqh.t(-1, -2, 1, 32, 9, 32, 19));
        v61 h = emb.h(24, wieVar, context, true);
        if (z) {
            i5 = 2131746613;
        } else {
            i5 = 2131746523;
        }
        h.i(ki6.M0(i5, null), false, true);
        j2.addView(h, nqh.r(-1, 48, 1));
        h.setOnClickListener(new iq3(h, z, i, i81Var, runnable2, context, wieVar));
        if (!T3) {
            xb7 xb7Var = new xb7(context, wieVar);
            xb7Var.setGravity(17);
            xb7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            cke.W(xb7Var, aje.t6, wieVar);
            xb7Var.l(" " + ki6.M0(2131746595, null) + " ", false);
            xb7Var.setTextSize(14);
            j2.addView(xb7Var, nqh.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(nm.o());
            textView3.setGravity(17);
            cke.X(textView3, i10, wieVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746610;
            } else {
                i6 = 2131746520;
            }
            textView3.setText(ki6.M0(i6, null));
            j2.addView(textView3, nqh.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            cke.X(textView4, i10, wieVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746606;
            } else {
                i7 = 2131746516;
            }
            g59.q(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, nqh.t(-1, -2, 1, 32, 9, 32, 19));
            ct8 ct8Var = new ct8(wieVar, context, true);
            ct8Var.setOnClickListener(new dy2(z, i81Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746612;
            } else {
                i8 = 2131746522;
            }
            ct8Var.c(ki6.M0(i8, null), false, false);
            j2.addView(ct8Var, nqh.t(-1, 48, 1, 0, 0, 0, 4));
        }
        i81Var.Q = j2;
        i81Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (gj7.w1(this.a).r4.l0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = ki6.a0(null, null, 2131746754, ki6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = ki6.a0(null, null, 2131746753, ki6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = ki6.a0(null, null, 2131746755, ki6.D0().p0().format(new Date(j)), ki6.D0().o0().format(new Date(j)));
                    } else {
                        str = ki6.a0(null, null, 2131746755, ki6.D0().B0().format(new Date(j)), ki6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            } else {
                str = ki6.L(this.w);
            }
            textView.setText(str);
        } else if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView2 = this.e;
            long j2 = this.x * 1000;
            try {
                Calendar calendar2 = Calendar.getInstance();
                int i5 = calendar2.get(6);
                int i6 = calendar2.get(1);
                calendar2.setTimeInMillis(j2);
                int i7 = calendar2.get(6);
                int i8 = calendar2.get(1);
                if (i7 == i5 && i6 == i8) {
                    str = ki6.a0(null, null, 2131746763, ki6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = ki6.a0(null, null, 2131746762, ki6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = ki6.a0(null, null, 2131746764, ki6.D0().p0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
                } else {
                    str = ki6.a0(null, null, 2131746764, ki6.D0().B0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gj7.w1(this.a).n1(this.n);
            tLMethod.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new wj5(this, (byte) 7));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        s31 s31Var;
        super.onDetachedFromWindow();
        n41 n41Var = n41.x;
        if (n41Var != null && (s31Var = n41Var.e) != null && s31Var.getParent() != null && (n41Var.e.getParent().getParent() instanceof g31)) {
            n41Var.b();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.J < 0.0f) {
            this.J = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (!z) {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.J, nm.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(ki6.M0(2131746757, null)) + nm.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(ki6.M0(2131746761, null) + this.f.getPaint().measureText(ki6.M0(2131746759, null))) + nm.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(ki6.a0(null, null, 2131746758, ki6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) nm.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(ki6.a0(null, null, 2131746756, ki6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(ki6.a0(null, null, 2131746760, ki6.D0().p0().format(new Date(currentTimeMillis)), ki6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(ki6.a0(null, null, 2131746760, ki6.D0().B0().format(new Date(currentTimeMillis)), ki6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(f));
                }
            } else {
                this.J = textView.getPaint().measureText(textView.getText().toString()) + nm.M(48.0f);
            }
        }
        int i4 = 1073741824;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = this.J;
        if (size >= f2 && mode != Integer.MIN_VALUE) {
            i4 = mode;
        } else {
            size = (int) f2;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
