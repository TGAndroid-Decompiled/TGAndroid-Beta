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
public final class xs extends FrameLayout implements tw7 {
    public final int a;
    public final ud6 b;
    public final Runnable c;

    public xs(Context context, int i, k0c k0cVar, Runnable runnable, uf3 uf3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        yx2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, o6f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = bm.M(80.0f);
        int i3 = p0c.E7;
        ShapeDrawable I = p0c.I(M, p0c.u0(i3, k0cVar));
        n1c M2 = r1c.M(i3);
        imageView.setBackground(I);
        r1c.j(imageView, I, M2, null, k0cVar);
        imageView.setImageResource(2131231610);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (uf3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, o6f.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        r1c.X(textView, p0c.d5, k0cVar);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setText(wi6.M0(2131754152, null));
        linearLayout.addView(textView, o6f.t(-1, -2, 1, 32, 0, 32, 9));
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, p0c.t6, k0cVar);
        ud6Var.setGravity(1);
        b();
        linearLayout.addView(ud6Var, o6f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232066, wi6.N0("ArchiveHintSection1"), wi6.N0("ArchiveHintSection1Info"), k0cVar), o6f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232067, wi6.N0("ArchiveHintSection2"), wi6.N0("ArchiveHintSection2Info"), k0cVar), o6f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232069, wi6.N0("ArchiveHintSection3"), wi6.N0("ArchiveHintSection3Info"), k0cVar), o6f.t(-1, -2, 7, 32, 0, 32, 16));
        if (uf3Var != null) {
            l61 i4 = m0c.i(24, k0cVar, context, true);
            i4.i(wi6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(uf3Var, (byte) 10));
            linearLayout.addView(i4, o6f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, k0c k0cVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = p0c.d5;
        r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, o6f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        r1c.X(textView, i2, k0cVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(0, bm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, o6f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        r1c.X(textView2, p0c.t6, k0cVar);
        textView2.setTextSize(0, bm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, o6f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, o6f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = yx2.r(this.a).Y;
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
        String N0 = wi6.N0(str);
        int i = p0c.Rc;
        SpannableStringBuilder R2 = bm.R2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232073).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        gp2 gp2Var = new gp2(0, mutate);
        gp2Var.a(i);
        gp2Var.c(bm.M(18.0f));
        gp2Var.F = bm.M(11.0f);
        gp2Var.r = -bm.M(5.0f);
        spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
        this.b.setText(bm.K2(R2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.m0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.m0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.m0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
