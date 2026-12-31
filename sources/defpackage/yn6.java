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
public final class yn6 extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final xze N;
    public final zn6 O;
    public int a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView h;
    public kxb n;
    public int r;
    public final Paint s;
    public final Paint w;
    public final RectF x;
    public final ImageView y;

    public yn6(zn6 zn6Var, Context context) {
        super(context);
        this.O = zn6Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new RectF();
        this.I = 1.0f;
        this.N = new xze();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.d(-1, -2.0f, 16, 64.0f, 0.0f, 30.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        int i = ave.A6;
        bwe.X(textView, i, null);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = ave.s6;
        bwe.X(textView2, i2, null);
        linearLayout.addView(textView2, g2i.k(0.0f, 4.33f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        this.y = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231253));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.Di, null, PorterDuff.Mode.SRC_ATOP);
        imageView.setOnClickListener(new ln6(this, (byte) 1));
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
        xve M = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        addView(imageView, g2i.d(48, 48.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        bwe.h(ave.X5, null, this);
        setWillNotDraw(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 16.0f);
        bwe.X(textView3, i, null);
        textView3.setLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setTypeface(pm.o());
        textView3.setGravity(5);
        linearLayout2.addView(textView3, g2i.r(-1, -2, 5));
        TextView textView4 = new TextView(context);
        this.h = textView4;
        textView4.setTextSize(1, 13.0f);
        bwe.X(textView4, i2, null);
        textView4.setGravity(5);
        linearLayout2.addView(textView4, g2i.t(-1, -2, 5, 0, 1, 0, 0));
        addView(linearLayout2, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        linearLayout2.setVisibility(8);
    }

    public final int a(float f, int i) {
        kxb kxbVar = this.n;
        if (kxbVar != null && kxbVar.subscription_pricing != null) {
            return ave.v0(null, ave.dk, false);
        }
        if (i == 3) {
            return ave.v0(null, ave.ea, false);
        }
        if (i == 1) {
            if (f > 0.5f) {
                return en2.f(1.0f - ((f - 0.5f) / 0.5f), ave.v0(null, ave.ha, false), ave.v0(null, ave.ia, false));
            }
            return en2.f(1.0f - (f / 0.5f), ave.v0(null, ave.ia, false), ave.v0(null, ave.ea, false));
        } else if (i == 2) {
            return ave.v0(null, ave.ia, false);
        } else {
            if (i == 4) {
                return ave.v0(null, ave.P8, false);
            }
            return ave.v0(null, ave.xi, false);
        }
    }

    public final void b(kxb kxbVar, int i) {
        String str;
        int i2;
        int i3;
        int i4;
        this.M = false;
        kxb kxbVar2 = this.n;
        if (kxbVar2 == null || kxbVar == null || !kxbVar2.link.equals(kxbVar.link)) {
            this.a = -1;
            this.I = 1.0f;
        }
        this.n = kxbVar;
        this.r = i;
        if (kxbVar == null) {
            return;
        }
        int M = pm.M(30.0f);
        gyc gycVar = kxbVar.subscription_pricing;
        ImageView imageView = this.y;
        LinearLayout linearLayout = this.e;
        if (gycVar != null) {
            linearLayout.setVisibility(0);
            imageView.setVisibility(8);
            SpannableStringBuilder j1 = n2b.j1(false, "⭐️ ".concat(rf6.E(kxbVar.subscription_pricing.amount, ',')), 0.75f, null);
            TextView textView = this.f;
            textView.setText(j1);
            int i5 = kxbVar.subscription_pricing.period;
            TextView textView2 = this.h;
            if (i5 == 2592000) {
                textView2.setText(rf6.M0(2131744474, null));
            } else if (i5 == 300) {
                textView2.setText("per 5 minutes");
            } else if (i5 == 60) {
                textView2.setText("each minute");
            }
            M = pm.M(28.0f) + ((int) Math.max(wj5.h(textView.getText(), textView.getPaint()), wj5.h(textView2.getText(), textView2.getPaint())));
        } else {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
        }
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = M;
        boolean isEmpty = TextUtils.isEmpty(kxbVar.title);
        zn6 zn6Var = this.O;
        TextView textView3 = this.c;
        if (!isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kxbVar.title);
            wx3.l(spannableStringBuilder, textView3.getPaint().getFontMetricsInt(), false);
            textView3.setText(spannableStringBuilder);
        } else if (kxbVar.link.startsWith("https://t.me/+")) {
            textView3.setText(gg7.w1(zn6.j0(zn6Var)).S2 + "/" + kxbVar.link.substring(14));
        } else {
            boolean startsWith = kxbVar.link.startsWith("https://t.me/joinchat/");
            String str2 = kxbVar.link;
            if (startsWith) {
                textView3.setText(str2.substring(22));
            } else {
                boolean startsWith2 = str2.startsWith("https://");
                String str3 = kxbVar.link;
                if (startsWith2) {
                    textView3.setText(str3.substring(8));
                } else {
                    textView3.setText(str3);
                }
            }
        }
        int i6 = kxbVar.usage;
        int i7 = 2131747723;
        if (i6 == 0 && kxbVar.usage_limit == 0 && kxbVar.requested == 0) {
            if (kxbVar.subscription_pricing != null) {
                i4 = 2131747721;
            } else {
                i4 = 2131747723;
            }
            str = rf6.M0(i4, null);
        } else {
            int i8 = kxbVar.usage_limit;
            if (i8 > 0 && i6 == 0 && !kxbVar.expired && !kxbVar.revoked) {
                str = rf6.G(i8, "CanJoin", new Object[0]);
            } else if (i8 > 0 && kxbVar.expired && kxbVar.revoked) {
                str = rf6.G(i6, "PeopleJoined", new Object[0]) + ", " + rf6.G(kxbVar.usage_limit - kxbVar.usage, "PeopleJoinedRemaining", new Object[0]);
            } else {
                if (i6 > 0) {
                    str = rf6.G(i6, "PeopleJoined", new Object[0]);
                } else {
                    str = "";
                }
                if (kxbVar.requested > 0) {
                    if (kxbVar.usage > 0) {
                        str = str.concat(", ");
                    }
                    str = str.concat(rf6.G(kxbVar.requested, "JoinRequests", new Object[0]));
                }
            }
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
        if (kxbVar.permanent && !kxbVar.revoked) {
            nr3 nr3Var = new nr3();
            nr3Var.b = pm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131746853, null));
        } else if (!kxbVar.expired && !kxbVar.revoked) {
            if (kxbVar.expire_date > 0) {
                nr3 nr3Var2 = new nr3();
                nr3Var2.b = pm.M(1.5f);
                spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var2, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                long currentTimeMillis = (kxbVar.expire_date * 1000) - ((zn6Var.r0 * 1000) + System.currentTimeMillis());
                if (currentTimeMillis < 0) {
                    currentTimeMillis = 0;
                }
                if (currentTimeMillis > 86400000) {
                    spannableStringBuilder2.append((CharSequence) rf6.G((int) (currentTimeMillis / 86400000), "DaysLeft", new Object[0]));
                } else {
                    long j = currentTimeMillis / 1000;
                    int i9 = (int) (j % 60);
                    long j2 = j / 60;
                    Locale locale = Locale.ENGLISH;
                    spannableStringBuilder2.append((CharSequence) String.format(locale, "%02d", Integer.valueOf((int) (j2 / 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf((int) (j2 % 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf(i9)));
                    this.M = true;
                }
            }
        } else {
            if (kxbVar.revoked && kxbVar.usage == 0) {
                if (kxbVar.subscription_pricing != null) {
                    i7 = 2131747721;
                }
                String M0 = rf6.M0(i7, null);
                spannableStringBuilder2.clear();
                spannableStringBuilder2.append((CharSequence) M0);
            }
            nr3 nr3Var3 = new nr3();
            nr3Var3.b = pm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var3, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            boolean z = kxbVar.revoked;
            if (!z && (i3 = kxbVar.usage_limit) > 0 && kxbVar.usage >= i3) {
                spannableStringBuilder2.append((CharSequence) rf6.M0(2131748536, null));
            } else {
                if (z) {
                    i2 = 2131745543;
                } else {
                    i2 = 2131750799;
                }
                spannableStringBuilder2.append((CharSequence) rf6.M0(i2, null));
            }
        }
        if (kxbVar.request_needed) {
            nr3 nr3Var4 = new nr3();
            nr3Var4.b = pm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(nr3Var4, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131754162, null));
        }
        this.d.setText(spannableStringBuilder2);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn6.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), 1073741824));
        this.w.setStrokeWidth(pm.M(2.0f));
    }
}
