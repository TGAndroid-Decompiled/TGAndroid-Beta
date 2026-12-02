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
public final class x97 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final stb c;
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

    public x97(Context context, int i, t87 t87Var, Runnable runnable, stb stbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = t87Var.K1;
        this.a = i6;
        this.c = stbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = t87Var.k;
        this.E = currentTime - message.date;
        this.n = t87.B0(message);
        this.r = t87Var.e1();
        TLRPC.Message message2 = t87Var.k;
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
        addView(imageView, tye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (zg7.s1(i6).l4.f0.f) {
                i5 = 2131232507;
            } else {
                i5 = 2131231799;
            }
        } else if (i == 2) {
            i5 = 2131231833;
        } else if (t87.Q4(t87Var.k)) {
            i5 = 2131232306;
        } else {
            i5 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        vub.x(this, mutate, xtb.F8, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new ye6(textView, ol.M(96.0f), ol.M(2.0f), stbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = xtb.j5;
        vub.Y(textView, vub.K(0.7f, i7), stbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, tye.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, tye.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        vub.X(textView2, i7, stbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = op8.m(linearLayout, textView2, tye.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = ol.M(20.0f);
        int i8 = xtb.d7;
        ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.75f, xtb.v0(i8, stbVar)));
        rub K = vub.K(0.75f, i8);
        m.setBackground(b0);
        vub.j(m, b0, K, null, stbVar);
        vub.X(m, i7, stbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(ol.M(5.33f), ol.M(2.0f), ol.M(5.33f), ol.M(2.33f));
        linearLayout.addView(m, tye.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, stb stbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        o71 o71Var = new o71(1, stbVar, context, false);
        o71Var.H(xtb.v0(xtb.h5, stbVar));
        boolean L3 = zg7.s1(i).L3();
        LinearLayout j2 = dn9.j(context, 1);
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
        int i9 = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.v0(i9, stbVar));
        rub M2 = vub.M(i9);
        imageView.setBackground(K);
        vub.j(imageView, K, M2, null, stbVar);
        j2.addView((View) imageView, tye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        int i10 = xtb.j5;
        vub.X(textView, i10, stbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746761;
        } else {
            i3 = 2131746671;
        }
        textView.setText(pf6.M0(i3, null));
        j2.addView(textView, tye.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        vub.X(textView2, i10, stbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = mhc.k(zg7.s1(i).X1(Long.valueOf(j)), true);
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
        dn9.r(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, tye.t(-1, -2, 1, 32, 9, 32, 19));
        a61 i11 = utb.i(24, stbVar, context, true);
        if (z) {
            i5 = 2131746763;
        } else {
            i5 = 2131746673;
        }
        i11.i(pf6.M0(i5, null), false, true);
        j2.addView(i11, tye.r(-1, 48, 1));
        i11.setOnClickListener(new xo3(i11, z, i, o71Var, runnable2, context, stbVar));
        if (!L3) {
            w97 w97Var = new w97(context, stbVar);
            w97Var.setGravity(17);
            w97Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            vub.W(w97Var, xtb.z6, stbVar);
            w97Var.l(" " + pf6.M0(2131746745, null) + " ", false);
            w97Var.setTextSize(14);
            j2.addView(w97Var, tye.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(ol.o());
            textView3.setGravity(17);
            vub.X(textView3, i10, stbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746760;
            } else {
                i6 = 2131746670;
            }
            textView3.setText(pf6.M0(i6, null));
            j2.addView(textView3, tye.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            vub.X(textView4, i10, stbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746756;
            } else {
                i7 = 2131746666;
            }
            dn9.r(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, tye.t(-1, -2, 1, 32, 9, 32, 19));
            up8 up8Var = new up8(stbVar, context, true);
            up8Var.setOnClickListener(new ey2(z, o71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746762;
            } else {
                i8 = 2131746672;
            }
            up8Var.c(pf6.M0(i8, null), false, false);
            j2.addView(up8Var, tye.t(-1, 48, 1, 0, 0, 0, 4));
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
            if (zg7.s1(this.a).l4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = pf6.a0(null, null, 2131746904, pf6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = pf6.a0(null, null, 2131746903, pf6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = pf6.a0(null, null, 2131746905, pf6.D0().p0().format(new Date(j)), pf6.D0().o0().format(new Date(j)));
                    } else {
                        str = pf6.a0(null, null, 2131746905, pf6.D0().B0().format(new Date(j)), pf6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                str = pf6.L(this.w);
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
                    str = pf6.a0(null, null, 2131746913, pf6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = pf6.a0(null, null, 2131746912, pf6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = pf6.a0(null, null, 2131746914, pf6.D0().p0().format(new Date(j2)), pf6.D0().o0().format(new Date(j2)));
                } else {
                    str = pf6.a0(null, null, 2131746914, pf6.D0().B0().format(new Date(j2)), pf6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = zg7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new g55(this, (byte) 10));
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
                float max2 = Math.max(max, textView.getPaint().measureText(pf6.M0(2131746907, null)) + ol.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(pf6.M0(2131746911, null) + this.f.getPaint().measureText(pf6.M0(2131746909, null))) + ol.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(pf6.a0(null, null, 2131746908, pf6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) ol.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(pf6.a0(null, null, 2131746906, pf6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(pf6.a0(null, null, 2131746910, pf6.D0().p0().format(new Date(currentTimeMillis)), pf6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(pf6.a0(null, null, 2131746910, pf6.D0().B0().format(new Date(currentTimeMillis)), pf6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(f));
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
