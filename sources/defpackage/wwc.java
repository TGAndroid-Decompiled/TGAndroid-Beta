package defpackage;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class wwc extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public nw2 f;
    public boolean h;
    public boolean n;
    public ValueAnimator r;

    public wwc(Context context, String str) {
        super(context);
        float f;
        char c;
        ActivityManager activityManager;
        addView(new owc(context, str), tye.e(-1, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackground(xtb.b0(ol.M(20.0f), -1));
        frameLayout.setCameraDistance(ol.M(8000.0f));
        addView(frameLayout, tye.d(212, 244.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout.addView(frameLayout2, tye.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, tye.d(164, 164.0f, 49, 0.0f, 24.0f, 0.0f, 0.0f));
        a49 c2 = b49.c("ton://transfer/".concat(str), 768, t64.H, 1.0f, new ColorDrawable(0));
        frameLayout3.addView(new oo4(context, c2), tye.c(-1.0f, -1));
        if (c2 == null) {
            f = 0.0f;
        } else {
            f = c2.k / c2.b;
        }
        if (f > 0.0f) {
            if (mka.o() != 0 && !gc6.f() && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                int round = Math.round(f * 164.0f * 1.35f);
                frameLayout3.addView(new pzc(context), tye.e(round, round, 17));
            } else {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setImageResource(2131231964);
                int round2 = Math.round(f * 164.0f);
                frameLayout3.addView(imageView, tye.e(round2, round2, 17));
            }
        }
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setText(pf6.M0(2131742789, null));
        textView.setTextColor(-15556886);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(ol.M(4.0f));
        textView.setTypeface(ol.o1("fonts/rmedium.ttf"));
        textView.setPadding(ol.M(10.0f), 0, ol.M(12.0f), 0);
        int M = ol.M(18.0f);
        textView.setBackground(xtb.i0(M, M, M, M, -984578, -1903620, -1903620));
        Drawable e = z00.e(context, 2131232842);
        e.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        e.setBounds(0, 0, ol.M(14.0f), ol.M(14.0f));
        textView.setCompoundDrawables(e, null, null, null);
        e5f.a(textView);
        frameLayout2.addView(textView, tye.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.e = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout4.setRotationY(180.0f);
        frameLayout.addView(frameLayout4, tye.c(-1.0f, -1));
        TextView textView2 = new TextView(context);
        String replace = str.replace(" ", "");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < replace.length()) {
            if (i2 > 0) {
                if (i2 % 3 == 0) {
                    c = '\n';
                } else {
                    c = ' ';
                }
                spannableStringBuilder.append(c);
            }
            int length = spannableStringBuilder.length();
            int i3 = i + 4;
            spannableStringBuilder.append((CharSequence) replace, i, Math.min(i3, replace.length()));
            if ((i2 & 1) != 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-7434605), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i3;
        }
        textView2.setText(spannableStringBuilder);
        textView2.setTextColor(-16777216);
        textView2.setTextSize(1, 18.0f);
        textView2.setTypeface(ywc.s0(context));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(4);
        textView2.setLineSpacing(0.0f, 1.0f);
        TextView l = op8.l(this.e, textView2, tye.d(-1, 112.0f, 55, 8.0f, 32.0f, 8.0f, 0.0f), context);
        l.setText(pf6.M0(2131742837, null));
        l.setTextColor(-15556886);
        l.setTextSize(1, 14.0f);
        l.setTypeface(ol.o1("fonts/rmedium.ttf"));
        l.setGravity(17);
        l.setCompoundDrawablePadding(ol.M(3.0f));
        Drawable mutate = context.getResources().getDrawable(2131232406).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, ol.M(16.0f), ol.M(16.0f));
        l.setCompoundDrawables(mutate, null, null, null);
        TextView l2 = op8.l(this.e, l, tye.d(-2, 28.0f, 49, 0.0f, 149.0f, 0.0f, 0.0f), context);
        this.b = l2;
        l2.setText(pf6.M0(2131742630, null));
        l2.setTextColor(-15556886);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(ol.o1("fonts/rmedium.ttf"));
        l2.setGravity(17);
        l2.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        int M2 = ol.M(18.0f);
        l2.setBackground(xtb.i0(M2, M2, M2, M2, -984578, -1903620, -1903620));
        e5f.a(l2);
        this.e.addView(l2, tye.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final wwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wwc wwcVar = this.b;
                switch (b) {
                    case 0:
                        if (!wwcVar.h && !wwcVar.n) {
                            nw2 nw2Var = wwcVar.f;
                            if (nw2Var != null) {
                                nw2Var.run();
                            }
                            wwcVar.a(true);
                            return;
                        }
                        return;
                    default:
                        wwcVar.a(false);
                        return;
                }
            }
        };
        frameLayout3.setOnClickListener(onClickListener);
        this.a.setOnClickListener(onClickListener);
        l2.setOnClickListener(new View.OnClickListener(this) {
            public final wwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wwc wwcVar = this.b;
                switch (b) {
                    case 0:
                        if (!wwcVar.h && !wwcVar.n) {
                            nw2 nw2Var = wwcVar.f;
                            if (nw2Var != null) {
                                nw2Var.run();
                            }
                            wwcVar.a(true);
                            return;
                        }
                        return;
                    default:
                        wwcVar.a(false);
                        return;
                }
            }
        });
    }

    public final void a(boolean z) {
        float f;
        if (this.h != z && !this.n) {
            this.n = true;
            this.h = z;
            FrameLayout frameLayout = this.c;
            frameLayout.setLayerType(2, null);
            float rotationY = frameLayout.getRotationY();
            if (z) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(rotationY, f);
            this.r = ofFloat;
            ofFloat.setDuration(420L);
            this.r.setInterpolator(j63.h);
            this.r.addUpdateListener(new t2c(this, (byte) 15));
            this.r.addListener(new kfb(this, (byte) 28));
            this.r.start();
        }
    }
}
