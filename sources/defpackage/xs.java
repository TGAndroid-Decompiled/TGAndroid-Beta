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
public final class xs extends FrameLayout implements ov7 {
    public final int a;
    public final gd6 b;
    public final Runnable c;

    public xs(Context context, int i, ayb aybVar, Runnable runnable, xf3 xf3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        by2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = bm.M(80.0f);
        int i3 = eyb.E7;
        ShapeDrawable H = eyb.H(M, eyb.u0(i3, aybVar));
        czb M2 = gzb.M(i3);
        imageView.setBackground(H);
        gzb.j(imageView, H, M2, null, aybVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (xf3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, j3f.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        gzb.X(textView, eyb.d5, aybVar);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setText(ii6.M0(2131754152, null));
        linearLayout.addView(textView, j3f.t(-1, -2, 1, 32, 0, 32, 9));
        gd6 gd6Var = new gd6(context, null);
        this.b = gd6Var;
        gd6Var.setTextSize(1, 14.0f);
        gzb.X(gd6Var, eyb.t6, aybVar);
        gd6Var.setGravity(1);
        b();
        linearLayout.addView(gd6Var, j3f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232062, ii6.N0("ArchiveHintSection1"), ii6.N0("ArchiveHintSection1Info"), aybVar), j3f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, ii6.N0("ArchiveHintSection2"), ii6.N0("ArchiveHintSection2Info"), aybVar), j3f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232065, ii6.N0("ArchiveHintSection3"), ii6.N0("ArchiveHintSection3Info"), aybVar), j3f.t(-1, -2, 7, 32, 0, 32, 16));
        if (xf3Var != null) {
            o61 i4 = l4c.i(24, aybVar, context, true);
            i4.i(ii6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(xf3Var, (byte) 10));
            linearLayout.addView(i4, j3f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, ayb aybVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = eyb.d5;
        gzb.s(imageView, i2, aybVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, j3f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        gzb.X(textView, i2, aybVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(0, bm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, j3f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        gzb.X(textView2, eyb.t6, aybVar);
        textView2.setTextSize(0, bm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, j3f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, j3f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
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
        String N0 = ii6.N0(str);
        int i = eyb.Rc;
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
        if (i == sv7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.a).b(this, sv7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.a).n(this, sv7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
