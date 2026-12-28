package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.ui.ActionBar.e;
public final class wq6 extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final zne N;
    public final xq6 O;
    public int a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView h;
    public xzb n;
    public int r;
    public final Paint s;
    public final Paint w;
    public final RectF x;
    public final ImageView y;

    public wq6(xq6 xq6Var, Context context) {
        super(context);
        this.O = xq6Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new RectF();
        this.I = 1.0f;
        this.N = new zne();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-1, -2.0f, 16, 64.0f, 0.0f, 30.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        int i = aje.A6;
        cke.X(textView, i, null);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = aje.s6;
        cke.X(textView2, i2, null);
        linearLayout.addView(textView2, nqh.k(0.0f, 4.33f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        this.y = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231253));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.Di, null, PorterDuff.Mode.SRC_ATOP);
        imageView.setOnClickListener(new hq6(this, (byte) 1));
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.v0(null, i3, false), 1, -1);
        yje M = cke.M(i3);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, null);
        addView(imageView, nqh.d(48, 48.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        cke.h(aje.X5, null, this);
        setWillNotDraw(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 16.0f);
        cke.X(textView3, i, null);
        textView3.setLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setTypeface(nm.o());
        textView3.setGravity(5);
        linearLayout2.addView(textView3, nqh.r(-1, -2, 5));
        TextView textView4 = new TextView(context);
        this.h = textView4;
        textView4.setTextSize(1, 13.0f);
        cke.X(textView4, i2, null);
        textView4.setGravity(5);
        linearLayout2.addView(textView4, nqh.t(-1, -2, 5, 0, 1, 0, 0));
        addView(linearLayout2, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        linearLayout2.setVisibility(8);
    }

    public final int a(float f, int i) {
        xzb xzbVar = this.n;
        if (xzbVar != null && xzbVar.subscription_pricing != null) {
            return aje.v0(null, aje.dk, false);
        }
        if (i == 3) {
            return aje.v0(null, aje.ea, false);
        }
        if (i == 1) {
            if (f > 0.5f) {
                return ro2.f(1.0f - ((f - 0.5f) / 0.5f), aje.v0(null, aje.ha, false), aje.v0(null, aje.ia, false));
            }
            return ro2.f(1.0f - (f / 0.5f), aje.v0(null, aje.ia, false), aje.v0(null, aje.ea, false));
        } else if (i == 2) {
            return aje.v0(null, aje.ia, false);
        } else {
            if (i == 4) {
                return aje.v0(null, aje.P8, false);
            }
            return aje.v0(null, aje.xi, false);
        }
    }

    public final void b(xzb xzbVar, int i) {
        int i2;
        String str;
        int i3;
        int i4;
        int i5;
        this.M = false;
        xzb xzbVar2 = this.n;
        if (xzbVar2 == null || xzbVar == null || !xzbVar2.link.equals(xzbVar.link)) {
            this.a = -1;
            this.I = 1.0f;
        }
        this.n = xzbVar;
        this.r = i;
        if (xzbVar == null) {
            return;
        }
        int M = nm.M(30.0f);
        rqc rqcVar = xzbVar.subscription_pricing;
        ImageView imageView = this.y;
        LinearLayout linearLayout = this.e;
        if (rqcVar != null) {
            linearLayout.setVisibility(0);
            imageView.setVisibility(8);
            SpannableStringBuilder j1 = s7b.j1(false, "⭐️ ".concat(ki6.E(xzbVar.subscription_pricing.amount, ',')), 0.75f, null);
            TextView textView = this.f;
            textView.setText(j1);
            int i6 = xzbVar.subscription_pricing.period;
            TextView textView2 = this.h;
            if (i6 == 2592000) {
                textView2.setText(ki6.M0(2131744509, null));
            } else if (i6 == 300) {
                textView2.setText("per 5 minutes");
            } else if (i6 == 60) {
                textView2.setText("each minute");
            }
            M = nm.M(28.0f) + ((int) Math.max(ym5.h(textView.getText(), textView.getPaint()), ym5.h(textView2.getText(), textView2.getPaint())));
        } else {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
        }
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = M;
        boolean isEmpty = TextUtils.isEmpty(xzbVar.title);
        xq6 xq6Var = this.O;
        TextView textView3 = this.c;
        if (!isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xzbVar.title);
            nz3.l(spannableStringBuilder, textView3.getPaint().getFontMetricsInt(), false);
            textView3.setText(spannableStringBuilder);
        } else if (xzbVar.link.startsWith("https://t.me/+")) {
            StringBuilder sb = new StringBuilder();
            i2 = ((e) xq6Var).currentAccount;
            sb.append(gj7.w1(i2).S2);
            sb.append("/");
            sb.append(xzbVar.link.substring(14));
            textView3.setText(sb.toString());
        } else {
            boolean startsWith = xzbVar.link.startsWith("https://t.me/joinchat/");
            String str2 = xzbVar.link;
            if (startsWith) {
                textView3.setText(str2.substring(22));
            } else {
                boolean startsWith2 = str2.startsWith("https://");
                String str3 = xzbVar.link;
                if (startsWith2) {
                    textView3.setText(str3.substring(8));
                } else {
                    textView3.setText(str3);
                }
            }
        }
        int i7 = xzbVar.usage;
        int i8 = 2131747756;
        if (i7 == 0 && xzbVar.usage_limit == 0 && xzbVar.requested == 0) {
            if (xzbVar.subscription_pricing != null) {
                i5 = 2131747754;
            } else {
                i5 = 2131747756;
            }
            str = ki6.M0(i5, null);
        } else {
            int i9 = xzbVar.usage_limit;
            if (i9 > 0 && i7 == 0 && !xzbVar.expired && !xzbVar.revoked) {
                str = ki6.G(i9, "CanJoin", new Object[0]);
            } else if (i9 > 0 && xzbVar.expired && xzbVar.revoked) {
                str = ki6.G(i7, "PeopleJoined", new Object[0]) + ", " + ki6.G(xzbVar.usage_limit - xzbVar.usage, "PeopleJoinedRemaining", new Object[0]);
            } else {
                if (i7 > 0) {
                    str = ki6.G(i7, "PeopleJoined", new Object[0]);
                } else {
                    str = "";
                }
                if (xzbVar.requested > 0) {
                    if (xzbVar.usage > 0) {
                        str = str.concat(", ");
                    }
                    str = str.concat(ki6.G(xzbVar.requested, "JoinRequests", new Object[0]));
                }
            }
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
        if (xzbVar.permanent && !xzbVar.revoked) {
            ct3 ct3Var = new ct3();
            ct3Var.b = nm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(ct3Var, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131746886, null));
        } else if (!xzbVar.expired && !xzbVar.revoked) {
            if (xzbVar.expire_date > 0) {
                ct3 ct3Var2 = new ct3();
                ct3Var2.b = nm.M(1.5f);
                spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(ct3Var2, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                long currentTimeMillis = (xzbVar.expire_date * 1000) - ((xq6Var.r0 * 1000) + System.currentTimeMillis());
                if (currentTimeMillis < 0) {
                    currentTimeMillis = 0;
                }
                if (currentTimeMillis > 86400000) {
                    spannableStringBuilder2.append((CharSequence) ki6.G((int) (currentTimeMillis / 86400000), "DaysLeft", new Object[0]));
                } else {
                    long j = currentTimeMillis / 1000;
                    int i10 = (int) (j % 60);
                    long j2 = j / 60;
                    Locale locale = Locale.ENGLISH;
                    spannableStringBuilder2.append((CharSequence) String.format(locale, "%02d", Integer.valueOf((int) (j2 / 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf((int) (j2 % 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf(i10)));
                    this.M = true;
                }
            }
        } else {
            if (xzbVar.revoked && xzbVar.usage == 0) {
                if (xzbVar.subscription_pricing != null) {
                    i8 = 2131747754;
                }
                String M0 = ki6.M0(i8, null);
                spannableStringBuilder2.clear();
                spannableStringBuilder2.append((CharSequence) M0);
            }
            ct3 ct3Var3 = new ct3();
            ct3Var3.b = nm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(ct3Var3, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            boolean z = xzbVar.revoked;
            if (!z && (i4 = xzbVar.usage_limit) > 0 && xzbVar.usage >= i4) {
                spannableStringBuilder2.append((CharSequence) ki6.M0(2131748539, null));
            } else {
                if (z) {
                    i3 = 2131745576;
                } else {
                    i3 = 2131750799;
                }
                spannableStringBuilder2.append((CharSequence) ki6.M0(i3, null));
            }
        }
        if (xzbVar.request_needed) {
            ct3 ct3Var4 = new ct3();
            ct3Var4.b = nm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(ct3Var4, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) ki6.M0(2131754162, null));
        }
        this.d.setText(spannableStringBuilder2);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq6.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), 1073741824));
        this.w.setStrokeWidth(nm.M(2.0f));
    }
}
