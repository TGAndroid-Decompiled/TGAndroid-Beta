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
public final class ys extends FrameLayout implements kp7 {
    public final int a;
    public final n86 b;
    public final Runnable c;

    public ys(Context context, int i, wqb wqbVar, Runnable runnable, ke3 ke3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        rw2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int L = hm.L(80.0f);
        int i3 = brb.K7;
        ShapeDrawable K = brb.K(L, brb.v0(i3, wqbVar));
        wrb M = asb.M(i3);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, wqbVar);
        imageView.setImageResource(2131231606);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (ke3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, dve.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        asb.X(textView, brb.j5, wqbVar);
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        textView.setText(nd6.M0(2131754128, null));
        linearLayout.addView(textView, dve.t(-1, -2, 1, 32, 0, 32, 9));
        n86 n86Var = new n86(context, null);
        this.b = n86Var;
        n86Var.setTextSize(1, 14.0f);
        asb.X(n86Var, brb.z6, wqbVar);
        n86Var.setGravity(1);
        b();
        linearLayout.addView(n86Var, dve.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232058, nd6.N0("ArchiveHintSection1"), nd6.N0("ArchiveHintSection1Info"), wqbVar), dve.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232059, nd6.N0("ArchiveHintSection2"), nd6.N0("ArchiveHintSection2Info"), wqbVar), dve.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232061, nd6.N0("ArchiveHintSection3"), nd6.N0("ArchiveHintSection3Info"), wqbVar), dve.t(-1, -2, 7, 32, 0, 32, 16));
        if (ke3Var != null) {
            c61 i4 = yqb.i(24, wqbVar, context, true);
            i4.i(nd6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(ke3Var, (byte) 10));
            linearLayout.addView(i4, dve.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, wqb wqbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = brb.j5;
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, dve.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        asb.X(textView, i2, wqbVar);
        textView.setTypeface(hm.o());
        textView.setTextSize(0, hm.L(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, dve.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        asb.X(textView2, brb.z6, wqbVar);
        textView2.setTextSize(0, hm.L(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, dve.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, dve.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = rw2.r(this.a).Y;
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
        String N0 = nd6.N0(str);
        int i = brb.Xc;
        SpannableStringBuilder N2 = hm.N2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232065).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        do2 do2Var = new do2(0, mutate);
        do2Var.a(i);
        do2Var.c(hm.L(18.0f));
        do2Var.F = hm.L(11.0f);
        do2Var.r = -hm.L(5.0f);
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        this.b.setText(hm.G2(N2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.k0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.k0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.k0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
