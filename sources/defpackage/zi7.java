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
public final class zi7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final krd c;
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

    public zi7(Context context, int i, vh7 vh7Var, Runnable runnable, krd krdVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i6 = vh7Var.K1;
        this.a = i6;
        this.c = krdVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = vh7Var.k;
        this.H = currentTime - message.date;
        this.n = vh7.E0(message);
        this.r = vh7Var.i1();
        TLRPC.Message message2 = vh7Var.k;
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
        if (message2 != null && (messageFwdHeader = message2.fwd_from) != null) {
            i4 = messageFwdHeader.date;
        } else {
            i4 = 0;
        }
        this.x = i4;
        ImageView imageView = new ImageView(context);
        addView(imageView, tzg.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (kq7.w1(i6).r4.m0.f) {
                i5 = 2131232518;
            } else {
                i5 = 2131231805;
            }
        } else if (i == 2) {
            i5 = 2131231839;
        } else if (vh7.d5(vh7Var.k)) {
            i5 = 2131232313;
        } else {
            i5 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        qsd.x(this, mutate, ord.z8, krdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new zn6(textView, an.M(96.0f), an.M(2.0f), krdVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = ord.d5;
        qsd.Y(textView, qsd.K(0.7f, i7), krdVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, tzg.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, tzg.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        qsd.X(textView2, i7, krdVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = de9.l(linearLayout, textView2, tzg.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = an.M(20.0f);
        int i8 = ord.X6;
        ShapeDrawable Z = ord.Z(M, ord.q1(0.75f, ord.u0(i8, krdVar)));
        msd K = qsd.K(0.75f, i8);
        l.setBackground(Z);
        qsd.j(l, Z, K, null, krdVar);
        qsd.X(l, i7, krdVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(an.M(5.33f), an.M(2.0f), an.M(5.33f), an.M(2.33f));
        linearLayout.addView(l, tzg.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, krd krdVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        n91 n91Var = new n91(1, krdVar, context, false);
        n91Var.E(ord.u0(ord.b5, krdVar));
        boolean T3 = kq7.w1(i).T3();
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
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
        int M = an.M(80.0f);
        int i9 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i9, krdVar));
        msd M2 = qsd.M(i9);
        imageView.setBackground(I);
        qsd.j(imageView, I, M2, null, krdVar);
        j2.addView((View) imageView, tzg.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        int i10 = ord.d5;
        qsd.X(textView, i10, krdVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746611;
        } else {
            i3 = 2131746521;
        }
        textView.setText(qo6.M0(i3, null));
        j2.addView(textView, tzg.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        qsd.X(textView2, i10, krdVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = zfe.k(kq7.w1(i).b2(Long.valueOf(j)), true);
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
        de9.q(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, tzg.t(-1, -2, 1, 32, 9, 32, 19));
        z71 g = ayb.g(24, krdVar, context, true);
        if (z) {
            i5 = 2131746613;
        } else {
            i5 = 2131746523;
        }
        g.i(qo6.M0(i5, null), false, true);
        j2.addView(g, tzg.r(-1, 48, 1));
        g.setOnClickListener(new jt3(g, z, i, n91Var, runnable2, context, krdVar));
        if (!T3) {
            yi7 yi7Var = new yi7(context, krdVar);
            yi7Var.setGravity(17);
            yi7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            qsd.W(yi7Var, ord.t6, krdVar);
            yi7Var.l(" " + qo6.M0(2131746595, null) + " ", false);
            yi7Var.setTextSize(14);
            j2.addView(yi7Var, tzg.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(an.o());
            textView3.setGravity(17);
            qsd.X(textView3, i10, krdVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746610;
            } else {
                i6 = 2131746520;
            }
            textView3.setText(qo6.M0(i6, null));
            j2.addView(textView3, tzg.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            qsd.X(textView4, i10, krdVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746606;
            } else {
                i7 = 2131746516;
            }
            de9.q(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, tzg.t(-1, -2, 1, 32, 9, 32, 19));
            n19 n19Var = new n19(krdVar, context, true);
            n19Var.setOnClickListener(new x03(z, n91Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746612;
            } else {
                i8 = 2131746522;
            }
            n19Var.c(qo6.M0(i8, null), false, false);
            j2.addView(n19Var, tzg.t(-1, 48, 1, 0, 0, 0, 4));
        }
        n91Var.Q = j2;
        n91Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (kq7.w1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = qo6.a0(null, null, 2131746754, qo6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = qo6.a0(null, null, 2131746753, qo6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = qo6.a0(null, null, 2131746755, qo6.D0().p0().format(new Date(j)), qo6.D0().o0().format(new Date(j)));
                    } else {
                        str = qo6.a0(null, null, 2131746755, qo6.D0().B0().format(new Date(j)), qo6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else {
                str = qo6.L(this.w);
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
                    str = qo6.a0(null, null, 2131746763, qo6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = qo6.a0(null, null, 2131746762, qo6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = qo6.a0(null, null, 2131746764, qo6.D0().p0().format(new Date(j2)), qo6.D0().o0().format(new Date(j2)));
                } else {
                    str = qo6.a0(null, null, 2131746764, qo6.D0().B0().format(new Date(j2)), qo6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            ?? tLMethod = new TLMethod();
            tLMethod.peer = kq7.w1(this.a).n1(this.n);
            tLMethod.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new lk5(this, (byte) 8));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        u41 u41Var;
        super.onDetachedFromWindow();
        q51 q51Var = q51.x;
        if (q51Var != null && (u41Var = q51Var.e) != null && u41Var.getParent() != null && (q51Var.e.getParent().getParent() instanceof i41)) {
            q51Var.b();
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
                float max = Math.max(this.J, an.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(qo6.M0(2131746757, null)) + an.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(qo6.M0(2131746761, null) + this.f.getPaint().measureText(qo6.M0(2131746759, null))) + an.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(qo6.a0(null, null, 2131746758, qo6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) an.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(qo6.a0(null, null, 2131746756, qo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(qo6.a0(null, null, 2131746760, qo6.D0().p0().format(new Date(currentTimeMillis)), qo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(qo6.a0(null, null, 2131746760, qo6.D0().B0().format(new Date(currentTimeMillis)), qo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(f));
                }
            } else {
                this.J = textView.getPaint().measureText(textView.getText().toString()) + an.M(48.0f);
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
