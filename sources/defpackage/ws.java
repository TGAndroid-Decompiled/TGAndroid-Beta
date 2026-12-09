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
public final class ws extends FrameLayout implements zu7 {
    public final int a;
    public final ic6 b;
    public final Runnable c;

    public ws(Context context, int i, iwb iwbVar, Runnable runnable, ed3 ed3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        sx2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = bm.M(80.0f);
        int i3 = nwb.K7;
        ShapeDrawable K = nwb.K(M, nwb.w0(i3, iwbVar));
        hxb M2 = lxb.M(i3);
        imageView.setBackground(K);
        lxb.j(imageView, K, M2, null, iwbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (ed3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, k1f.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        lxb.X(textView, nwb.j5, iwbVar);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setText(kh6.M0(2131754152, null));
        linearLayout.addView(textView, k1f.t(-1, -2, 1, 32, 0, 32, 9));
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        ic6Var.setGravity(1);
        b();
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232062, kh6.N0("ArchiveHintSection1"), kh6.N0("ArchiveHintSection1Info"), iwbVar), k1f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, kh6.N0("ArchiveHintSection2"), kh6.N0("ArchiveHintSection2Info"), iwbVar), k1f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232065, kh6.N0("ArchiveHintSection3"), kh6.N0("ArchiveHintSection3Info"), iwbVar), k1f.t(-1, -2, 7, 32, 0, 32, 16));
        if (ed3Var != null) {
            l61 i4 = kwb.i(24, iwbVar, context, true);
            i4.i(kh6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(ed3Var, (byte) 10));
            linearLayout.addView(i4, k1f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, iwb iwbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = nwb.j5;
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, k1f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        lxb.X(textView, i2, iwbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(0, bm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, k1f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        lxb.X(textView2, nwb.z6, iwbVar);
        textView2.setTextSize(0, bm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, k1f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, k1f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = sx2.r(this.a).Y;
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
        String N0 = kh6.N0(str);
        int i = nwb.Xc;
        SpannableStringBuilder Q2 = bm.Q2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232069).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        wo2 wo2Var = new wo2(0, mutate);
        wo2Var.a(i);
        wo2Var.c(bm.M(18.0f));
        wo2Var.F = bm.M(11.0f);
        wo2Var.r = -bm.M(5.0f);
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        this.b.setText(bm.J2(Q2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
