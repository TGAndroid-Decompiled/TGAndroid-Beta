package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class xs extends FrameLayout implements qv7 {
    public final int a;
    public final id6 b;
    public final Runnable c;

    public xs(Context context, int i, cyb cybVar, Runnable runnable, xf3 xf3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        by2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, l3f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = bm.M(80.0f);
        int i3 = gyb.E7;
        ShapeDrawable H = gyb.H(M, gyb.u0(i3, cybVar));
        ezb M2 = izb.M(i3);
        imageView.setBackground(H);
        izb.j(imageView, H, M2, null, cybVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (xf3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, l3f.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        izb.X(textView, gyb.d5, cybVar);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setText(ki6.M0(2131754152, null));
        linearLayout.addView(textView, l3f.t(-1, -2, 1, 32, 0, 32, 9));
        id6 id6Var = new id6(context, null);
        this.b = id6Var;
        id6Var.setTextSize(1, 14.0f);
        izb.X(id6Var, gyb.t6, cybVar);
        id6Var.setGravity(1);
        b();
        linearLayout.addView(id6Var, l3f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232062, ki6.N0("ArchiveHintSection1"), ki6.N0("ArchiveHintSection1Info"), cybVar), l3f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, ki6.N0("ArchiveHintSection2"), ki6.N0("ArchiveHintSection2Info"), cybVar), l3f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232065, ki6.N0("ArchiveHintSection3"), ki6.N0("ArchiveHintSection3Info"), cybVar), l3f.t(-1, -2, 7, 32, 0, 32, 16));
        if (xf3Var != null) {
            o61 i4 = n4c.i(24, cybVar, context, true);
            i4.i(ki6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(xf3Var, (byte) 10));
            linearLayout.addView(i4, l3f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, cyb cybVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = gyb.d5;
        izb.s(imageView, i2, cybVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, l3f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        izb.X(textView, i2, cybVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(0, bm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, l3f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        izb.X(textView2, gyb.t6, cybVar);
        textView2.setTextSize(0, bm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, l3f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, l3f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = by2.r(this.a).Y;
        if (globalPrivacySettings != null) {
            z = globalPrivacySettings.keep_archived_unmuted;
        } else {
            z = true;
        }
        if (z) {
            str = "ArchiveHintSubtitle";
        } else {
            str = "ArchiveHintSubtitleUnmutedMove";
        }
        String N0 = ki6.N0(str);
        int i = gyb.Rc;
        SpannableStringBuilder Q2 = bm.Q2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232069).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        ip2 ip2Var = new ip2(0, mutate);
        ip2Var.a(i);
        ip2Var.c(bm.M(18.0f));
        ip2Var.F = bm.M(11.0f);
        ip2Var.r = -bm.M(5.0f);
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
        this.b.setText(bm.J2(Q2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.a).b(this, uv7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.a).n(this, uv7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
