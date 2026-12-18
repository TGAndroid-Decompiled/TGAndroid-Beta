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
public final class xh7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final f6c c;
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

    public xh7(Context context, int i, ug7 ug7Var, Runnable runnable, f6c f6cVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i6 = ug7Var.K1;
        this.a = i6;
        this.c = f6cVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = ug7Var.k;
        this.H = currentTime - message.date;
        this.n = ug7.B0(message);
        this.r = ug7Var.f1();
        TLRPC.Message message2 = ug7Var.k;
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
        addView(imageView, zdf.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (ep7.s1(i6).q4.i0.f) {
                i5 = 2131232517;
            } else {
                i5 = 2131231804;
            }
        } else if (i == 2) {
            i5 = 2131231838;
        } else if (ug7.W4(ug7Var.k)) {
            i5 = 2131232312;
        } else {
            i5 = 2131232370;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        m7c.x(this, mutate, j6c.z8, f6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new xm6(textView, cm.M(96.0f), cm.M(2.0f), f6cVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = j6c.d5;
        m7c.Y(textView, m7c.K(0.7f, i7), f6cVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, zdf.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, zdf.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        m7c.X(textView2, i7, f6cVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = wz8.m(linearLayout, textView2, zdf.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = cm.M(20.0f);
        int i8 = j6c.X6;
        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.75f, j6c.u0(i8, f6cVar)));
        i7c K = m7c.K(0.75f, i8);
        m.setBackground(Y);
        m7c.j(m, Y, K, null, f6cVar);
        m7c.X(m, i7, f6cVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(cm.M(5.33f), cm.M(2.0f), cm.M(5.33f), cm.M(2.33f));
        linearLayout.addView(m, zdf.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, f6c f6cVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        t81 t81Var = new t81(1, f6cVar, context, false);
        t81Var.E(j6c.u0(j6c.b5, f6cVar));
        boolean N3 = ep7.s1(i).N3();
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z) {
            i2 = 2131624094;
        } else {
            i2 = 2131624096;
        }
        imageView.f(i2, 70, 70, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cm.M(80.0f);
        int i9 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i9, f6cVar));
        i7c M2 = m7c.M(i9);
        imageView.setBackground(H);
        m7c.j(imageView, H, M2, null, f6cVar);
        k.addView((View) imageView, zdf.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        int i10 = j6c.d5;
        m7c.X(textView, i10, f6cVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746653;
        } else {
            i3 = 2131746563;
        }
        textView.setText(on6.M0(i3, null));
        k.addView(textView, zdf.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        m7c.X(textView2, i10, f6cVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = muc.k(ep7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (N3) {
                i4 = 2131746649;
            } else {
                i4 = 2131746650;
            }
        } else if (N3) {
            i4 = 2131746559;
        } else {
            i4 = 2131746560;
        }
        le9.r(null, null, i4, new Object[]{str2}, textView2);
        k.addView(textView2, zdf.t(-1, -2, 1, 32, 9, 32, 19));
        f71 f = cyb.f(24, f6cVar, context, true);
        if (z) {
            i5 = 2131746655;
        } else {
            i5 = 2131746565;
        }
        f.i(on6.M0(i5, null), false, true);
        k.addView(f, zdf.r(-1, 48, 1));
        f.setOnClickListener(new js3(f, z, i, t81Var, runnable2, context, f6cVar));
        if (!N3) {
            wh7 wh7Var = new wh7(context, f6cVar);
            wh7Var.setGravity(17);
            wh7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            m7c.W(wh7Var, j6c.t6, f6cVar);
            wh7Var.l(" " + on6.M0(2131746637, null) + " ", false);
            wh7Var.setTextSize(14);
            k.addView(wh7Var, zdf.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(cm.o());
            textView3.setGravity(17);
            m7c.X(textView3, i10, f6cVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746652;
            } else {
                i6 = 2131746562;
            }
            textView3.setText(on6.M0(i6, null));
            k.addView(textView3, zdf.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            m7c.X(textView4, i10, f6cVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746648;
            } else {
                i7 = 2131746558;
            }
            le9.r(null, null, i7, new Object[]{str2}, textView4);
            k.addView(textView4, zdf.t(-1, -2, 1, 32, 9, 32, 19));
            d09 d09Var = new d09(f6cVar, context, true);
            d09Var.setOnClickListener(new d03(z, t81Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746654;
            } else {
                i8 = 2131746564;
            }
            d09Var.c(on6.M0(i8, null), false, false);
            k.addView(d09Var, zdf.t(-1, 48, 1, 0, 0, 0, 4));
        }
        t81Var.Q = k;
        t81Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (ep7.s1(this.a).q4.i0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = on6.a0(null, null, 2131746796, on6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = on6.a0(null, null, 2131746795, on6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = on6.a0(null, null, 2131746797, on6.D0().p0().format(new Date(j)), on6.D0().o0().format(new Date(j)));
                    } else {
                        str = on6.a0(null, null, 2131746797, on6.D0().B0().format(new Date(j)), on6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else {
                str = on6.L(this.w);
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
                    str = on6.a0(null, null, 2131746805, on6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = on6.a0(null, null, 2131746804, on6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = on6.a0(null, null, 2131746806, on6.D0().p0().format(new Date(j2)), on6.D0().o0().format(new Date(j2)));
                } else {
                    str = on6.a0(null, null, 2131746806, on6.D0().B0().format(new Date(j2)), on6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = ep7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new ic5(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        a41 a41Var;
        super.onDetachedFromWindow();
        w41 w41Var = w41.x;
        if (w41Var != null && (a41Var = w41Var.e) != null && a41Var.getParent() != null && (w41Var.e.getParent().getParent() instanceof o31)) {
            w41Var.b();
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
                float max = Math.max(this.J, cm.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(on6.M0(2131746799, null)) + cm.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(on6.M0(2131746803, null) + this.f.getPaint().measureText(on6.M0(2131746801, null))) + cm.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(on6.a0(null, null, 2131746800, on6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) cm.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(on6.a0(null, null, 2131746798, on6.D0().o0().format(new Date(currentTimeMillis)))) + cm.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(on6.a0(null, null, 2131746802, on6.D0().p0().format(new Date(currentTimeMillis)), on6.D0().o0().format(new Date(currentTimeMillis)))) + cm.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(on6.a0(null, null, 2131746802, on6.D0().B0().format(new Date(currentTimeMillis)), on6.D0().o0().format(new Date(currentTimeMillis)))) + cm.M(f));
                }
            } else {
                this.J = textView.getPaint().measureText(textView.getText().toString()) + cm.M(48.0f);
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
