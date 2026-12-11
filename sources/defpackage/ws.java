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
public final class ws extends FrameLayout implements nu7 {
    public final int a;
    public final hc6 b;
    public final Runnable c;

    public ws(Context context, int i, ewb ewbVar, Runnable runnable, kf3 kf3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        px2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = am.M(80.0f);
        int i3 = jwb.K7;
        ShapeDrawable K = jwb.K(M, jwb.w0(i3, ewbVar));
        dxb M2 = hxb.M(i3);
        imageView.setBackground(K);
        hxb.j(imageView, K, M2, null, ewbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (kf3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, b1f.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setTypeface(am.o());
        textView.setGravity(1);
        textView.setText(jh6.M0(2131754152, null));
        linearLayout.addView(textView, b1f.t(-1, -2, 1, 32, 0, 32, 9));
        hc6 hc6Var = new hc6(context, null);
        this.b = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        hxb.X(hc6Var, jwb.z6, ewbVar);
        hc6Var.setGravity(1);
        b();
        linearLayout.addView(hc6Var, b1f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232062, jh6.N0("ArchiveHintSection1"), jh6.N0("ArchiveHintSection1Info"), ewbVar), b1f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, jh6.N0("ArchiveHintSection2"), jh6.N0("ArchiveHintSection2Info"), ewbVar), b1f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232065, jh6.N0("ArchiveHintSection3"), jh6.N0("ArchiveHintSection3Info"), ewbVar), b1f.t(-1, -2, 7, 32, 0, 32, 16));
        if (kf3Var != null) {
            l61 i4 = gwb.i(24, ewbVar, context, true);
            i4.i(jh6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(kf3Var, (byte) 10));
            linearLayout.addView(i4, b1f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, ewb ewbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = jwb.j5;
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, b1f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        hxb.X(textView, i2, ewbVar);
        textView.setTypeface(am.o());
        textView.setTextSize(0, am.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, b1f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        hxb.X(textView2, jwb.z6, ewbVar);
        textView2.setTextSize(0, am.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, b1f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, b1f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = px2.r(this.a).Y;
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
        String N0 = jh6.N0(str);
        int i = jwb.Xc;
        SpannableStringBuilder Q2 = am.Q2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232069).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        wo2 wo2Var = new wo2(0, mutate);
        wo2Var.a(i);
        wo2Var.c(am.M(18.0f));
        wo2Var.F = am.M(11.0f);
        wo2Var.r = -am.M(5.0f);
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        this.b.setText(am.J2(Q2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.a).b(this, ru7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.a).n(this, ru7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(am.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
