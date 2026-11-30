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
public final class yr extends FrameLayout implements hq7 {
    public final int a;
    public final v86 b;
    public final Runnable c;

    public yr(Context context, int i, trb trbVar, Runnable runnable, lh3 lh3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        wv2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = hl.M(80.0f);
        int i3 = xrb.K7;
        ShapeDrawable K = xrb.K(M, xrb.v0(i3, trbVar));
        rsb M2 = vsb.M(i3);
        imageView.setBackground(K);
        vsb.j(imageView, K, M2, null, trbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (lh3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, rwe.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        vsb.X(textView, xrb.j5, trbVar);
        textView.setTypeface(hl.o());
        textView.setGravity(1);
        textView.setText(xd6.M0(2131754152, null));
        linearLayout.addView(textView, rwe.t(-1, -2, 1, 32, 0, 32, 9));
        v86 v86Var = new v86(context, null);
        this.b = v86Var;
        v86Var.setTextSize(1, 14.0f);
        vsb.X(v86Var, xrb.z6, trbVar);
        v86Var.setGravity(1);
        b();
        linearLayout.addView(v86Var, rwe.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232060, xd6.N0("ArchiveHintSection1"), xd6.N0("ArchiveHintSection1Info"), trbVar), rwe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232061, xd6.N0("ArchiveHintSection2"), xd6.N0("ArchiveHintSection2Info"), trbVar), rwe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, xd6.N0("ArchiveHintSection3"), xd6.N0("ArchiveHintSection3Info"), trbVar), rwe.t(-1, -2, 7, 32, 0, 32, 16));
        if (lh3Var != null) {
            d51 i4 = irb.i(24, trbVar, context, true);
            i4.i(xd6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(lh3Var, (byte) 9));
            linearLayout.addView(i4, rwe.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, trb trbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = xrb.j5;
        vsb.s(imageView, i2, trbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, rwe.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        vsb.X(textView, i2, trbVar);
        textView.setTypeface(hl.o());
        textView.setTextSize(0, hl.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, rwe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        vsb.X(textView2, xrb.z6, trbVar);
        textView2.setTextSize(0, hl.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, rwe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, rwe.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = wv2.r(this.a).Y;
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
        String N0 = xd6.N0(str);
        int i = xrb.Xc;
        SpannableStringBuilder O2 = hl.O2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232067).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        gn2 gn2Var = new gn2(0, mutate);
        gn2Var.a(i);
        gn2Var.c(hl.M(18.0f));
        gn2Var.F = hl.M(11.0f);
        gn2Var.r = -hl.M(5.0f);
        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
        this.b.setText(hl.H2(O2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.k0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.k0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.k0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
