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
import org.telegram.tgnet.TLRPC;
public final class w97 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final rtb c;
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

    public w97(Context context, int i, s87 s87Var, Runnable runnable, rtb rtbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = s87Var.K1;
        this.a = i6;
        this.c = rtbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = s87Var.k;
        this.E = currentTime - message.date;
        this.n = s87.B0(message);
        this.r = s87Var.e1();
        TLRPC.Message message2 = s87Var.k;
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
        addView(imageView, sye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (yg7.s1(i6).l4.g0.f) {
                i5 = 2131232507;
            } else {
                i5 = 2131231799;
            }
        } else if (i == 2) {
            i5 = 2131231833;
        } else if (s87.Q4(s87Var.k)) {
            i5 = 2131232306;
        } else {
            i5 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        uub.x(this, mutate, wtb.F8, rtbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new xe6(textView, ol.M(96.0f), ol.M(2.0f), rtbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = wtb.j5;
        uub.Y(textView, uub.K(0.7f, i7), rtbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, sye.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, sye.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        uub.X(textView2, i7, rtbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = np8.m(linearLayout, textView2, sye.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = ol.M(20.0f);
        int i8 = wtb.d7;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.75f, wtb.v0(i8, rtbVar)));
        qub K = uub.K(0.75f, i8);
        m.setBackground(b0);
        uub.j(m, b0, K, null, rtbVar);
        uub.X(m, i7, rtbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(ol.M(5.33f), ol.M(2.0f), ol.M(5.33f), ol.M(2.33f));
        linearLayout.addView(m, sye.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, rtb rtbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        o71 o71Var = new o71(1, rtbVar, context, false);
        o71Var.H(wtb.v0(wtb.h5, rtbVar));
        boolean L3 = yg7.s1(i).L3();
        LinearLayout j2 = cn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z) {
            i2 = 2131624077;
        } else {
            i2 = 2131624079;
        }
        imageView.f(i2, 70, 70, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(80.0f);
        int i9 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i9, rtbVar));
        qub M2 = uub.M(i9);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, rtbVar);
        j2.addView((View) imageView, sye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        int i10 = wtb.j5;
        uub.X(textView, i10, rtbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746761;
        } else {
            i3 = 2131746671;
        }
        textView.setText(of6.M0(i3, null));
        j2.addView(textView, sye.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        uub.X(textView2, i10, rtbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = lhc.k(yg7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (L3) {
                i4 = 2131746757;
            } else {
                i4 = 2131746758;
            }
        } else if (L3) {
            i4 = 2131746667;
        } else {
            i4 = 2131746668;
        }
        cn9.r(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, sye.t(-1, -2, 1, 32, 9, 32, 19));
        a61 i11 = ttb.i(24, rtbVar, context, true);
        if (z) {
            i5 = 2131746763;
        } else {
            i5 = 2131746673;
        }
        i11.i(of6.M0(i5, null), false, true);
        j2.addView(i11, sye.r(-1, 48, 1));
        i11.setOnClickListener(new xo3(i11, z, i, o71Var, runnable2, context, rtbVar));
        if (!L3) {
            v97 v97Var = new v97(context, rtbVar);
            v97Var.setGravity(17);
            v97Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            uub.W(v97Var, wtb.z6, rtbVar);
            v97Var.l(" " + of6.M0(2131746745, null) + " ", false);
            v97Var.setTextSize(14);
            j2.addView(v97Var, sye.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(ol.o());
            textView3.setGravity(17);
            uub.X(textView3, i10, rtbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746760;
            } else {
                i6 = 2131746670;
            }
            textView3.setText(of6.M0(i6, null));
            j2.addView(textView3, sye.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            uub.X(textView4, i10, rtbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746756;
            } else {
                i7 = 2131746666;
            }
            cn9.r(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, sye.t(-1, -2, 1, 32, 9, 32, 19));
            tp8 tp8Var = new tp8(rtbVar, context, true);
            tp8Var.setOnClickListener(new ey2(z, o71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746762;
            } else {
                i8 = 2131746672;
            }
            tp8Var.c(of6.M0(i8, null), false, false);
            j2.addView(tp8Var, sye.t(-1, 48, 1, 0, 0, 0, 4));
        }
        o71Var.N = j2;
        o71Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (yg7.s1(this.a).l4.g0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = of6.a0(null, null, 2131746904, of6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = of6.a0(null, null, 2131746903, of6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = of6.a0(null, null, 2131746905, of6.D0().p0().format(new Date(j)), of6.D0().o0().format(new Date(j)));
                    } else {
                        str = of6.a0(null, null, 2131746905, of6.D0().B0().format(new Date(j)), of6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            } else {
                str = of6.L(this.w);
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
                    str = of6.a0(null, null, 2131746913, of6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = of6.a0(null, null, 2131746912, of6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = of6.a0(null, null, 2131746914, of6.D0().p0().format(new Date(j2)), of6.D0().o0().format(new Date(j2)));
                } else {
                    str = of6.a0(null, null, 2131746914, of6.D0().B0().format(new Date(j2)), of6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = yg7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new f55(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        x21 x21Var;
        super.onDetachedFromWindow();
        t31 t31Var = t31.x;
        if (t31Var != null && (x21Var = t31Var.e) != null && x21Var.getParent() != null && (t31Var.e.getParent().getParent() instanceof l21)) {
            t31Var.b();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.G < 0.0f) {
            this.G = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (!z) {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, ol.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(of6.M0(2131746907, null)) + ol.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(of6.M0(2131746911, null) + this.f.getPaint().measureText(of6.M0(2131746909, null))) + ol.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(of6.a0(null, null, 2131746908, of6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) ol.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(of6.a0(null, null, 2131746906, of6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(of6.a0(null, null, 2131746910, of6.D0().p0().format(new Date(currentTimeMillis)), of6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(of6.a0(null, null, 2131746910, of6.D0().B0().format(new Date(currentTimeMillis)), of6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + ol.M(48.0f);
            }
        }
        int i4 = 1073741824;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = this.G;
        if (size >= f2 && mode != Integer.MIN_VALUE) {
            i4 = mode;
        } else {
            size = (int) f2;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
