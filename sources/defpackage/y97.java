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
public final class y97 extends FrameLayout {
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

    public y97(Context context, int i, u87 u87Var, Runnable runnable, stb stbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = u87Var.K1;
        this.a = i6;
        this.c = stbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = u87Var.k;
        this.E = currentTime - message.date;
        this.n = u87.B0(message);
        this.r = u87Var.f1();
        TLRPC.Message message2 = u87Var.k;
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
            if (ah7.s1(i6).n4.g0.f) {
                i5 = 2131232507;
            } else {
                i5 = 2131231799;
            }
        } else if (i == 2) {
            i5 = 2131231833;
        } else if (u87.R4(u87Var.k)) {
            i5 = 2131232306;
        } else {
            i5 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        uub.x(this, mutate, wtb.F8, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new ze6(textView, pl.M(96.0f), pl.M(2.0f), stbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = wtb.j5;
        uub.Y(textView, uub.K(0.7f, i7), stbVar);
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
        uub.X(textView2, i7, stbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = op8.m(linearLayout, textView2, sye.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = pl.M(20.0f);
        int i8 = wtb.d7;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.75f, wtb.v0(i8, stbVar)));
        qub K = uub.K(0.75f, i8);
        m.setBackground(b0);
        uub.j(m, b0, K, null, stbVar);
        uub.X(m, i7, stbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(pl.M(5.33f), pl.M(2.0f), pl.M(5.33f), pl.M(2.33f));
        linearLayout.addView(m, sye.t(-2, -2, 19, 4, 0, 0, 0));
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
        p71 p71Var = new p71(1, stbVar, context, false);
        p71Var.H(wtb.v0(wtb.h5, stbVar));
        boolean N3 = ah7.s1(i).N3();
        LinearLayout i9 = ep9.i(context, 1);
        i9.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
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
        int M = pl.M(80.0f);
        int i10 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i10, stbVar));
        qub M2 = uub.M(i10);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, stbVar);
        i9.addView((View) imageView, sye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        int i11 = wtb.j5;
        uub.X(textView, i11, stbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746761;
        } else {
            i3 = 2131746671;
        }
        textView.setText(qf6.M0(i3, null));
        i9.addView(textView, sye.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        uub.X(textView2, i11, stbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = mhc.k(ah7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (N3) {
                i4 = 2131746757;
            } else {
                i4 = 2131746758;
            }
        } else if (N3) {
            i4 = 2131746667;
        } else {
            i4 = 2131746668;
        }
        ep9.q(null, null, i4, new Object[]{str2}, textView2);
        i9.addView(textView2, sye.t(-1, -2, 1, 32, 9, 32, 19));
        b61 i12 = zzb.i(24, stbVar, context, true);
        if (z) {
            i5 = 2131746763;
        } else {
            i5 = 2131746673;
        }
        i12.i(qf6.M0(i5, null), false, true);
        i9.addView(i12, sye.r(-1, 48, 1));
        i12.setOnClickListener(new yo3(i12, z, i, p71Var, runnable2, context, stbVar));
        if (!N3) {
            x97 x97Var = new x97(context, stbVar);
            x97Var.setGravity(17);
            x97Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            uub.W(x97Var, wtb.z6, stbVar);
            x97Var.l(" " + qf6.M0(2131746745, null) + " ", false);
            x97Var.setTextSize(14);
            i9.addView(x97Var, sye.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pl.o());
            textView3.setGravity(17);
            uub.X(textView3, i11, stbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746760;
            } else {
                i6 = 2131746670;
            }
            textView3.setText(qf6.M0(i6, null));
            i9.addView(textView3, sye.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            uub.X(textView4, i11, stbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746756;
            } else {
                i7 = 2131746666;
            }
            ep9.q(null, null, i7, new Object[]{str2}, textView4);
            i9.addView(textView4, sye.t(-1, -2, 1, 32, 9, 32, 19));
            up8 up8Var = new up8(stbVar, context, true);
            up8Var.setOnClickListener(new fy2(z, p71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746762;
            } else {
                i8 = 2131746672;
            }
            up8Var.c(qf6.M0(i8, null), false, false);
            i9.addView(up8Var, sye.t(-1, 48, 1, 0, 0, 0, 4));
        }
        p71Var.N = i9;
        p71Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (ah7.s1(this.a).n4.g0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = qf6.a0(null, null, 2131746904, qf6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = qf6.a0(null, null, 2131746903, qf6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = qf6.a0(null, null, 2131746905, qf6.D0().p0().format(new Date(j)), qf6.D0().o0().format(new Date(j)));
                    } else {
                        str = qf6.a0(null, null, 2131746905, qf6.D0().B0().format(new Date(j)), qf6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                str = qf6.L(this.w);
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
                    str = qf6.a0(null, null, 2131746913, qf6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = qf6.a0(null, null, 2131746912, qf6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = qf6.a0(null, null, 2131746914, qf6.D0().p0().format(new Date(j2)), qf6.D0().o0().format(new Date(j2)));
                } else {
                    str = qf6.a0(null, null, 2131746914, qf6.D0().B0().format(new Date(j2)), qf6.D0().o0().format(new Date(j2)));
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
            tL_messages_getOutboxReadDate.peer = ah7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new h55(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        y21 y21Var;
        super.onDetachedFromWindow();
        u31 u31Var = u31.x;
        if (u31Var != null && (y21Var = u31Var.e) != null && y21Var.getParent() != null && (u31Var.e.getParent().getParent() instanceof m21)) {
            u31Var.b();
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
                float max = Math.max(this.G, pl.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(qf6.M0(2131746907, null)) + pl.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(qf6.M0(2131746911, null) + this.f.getPaint().measureText(qf6.M0(2131746909, null))) + pl.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(qf6.a0(null, null, 2131746908, qf6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) pl.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(qf6.a0(null, null, 2131746906, qf6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(qf6.a0(null, null, 2131746910, qf6.D0().p0().format(new Date(currentTimeMillis)), qf6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(qf6.a0(null, null, 2131746910, qf6.D0().B0().format(new Date(currentTimeMillis)), qf6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + pl.M(48.0f);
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
