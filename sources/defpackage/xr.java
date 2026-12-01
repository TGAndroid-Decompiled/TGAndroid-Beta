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
public final class xr extends FrameLayout implements gr7 {
    public final int a;
    public final t96 b;
    public final Runnable c;

    public xr(Context context, int i, vsb vsbVar, Runnable runnable, ie3 ie3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        pw2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = gl.M(80.0f);
        int i3 = zsb.K7;
        ShapeDrawable K = zsb.K(M, zsb.v0(i3, vsbVar));
        ttb M2 = xtb.M(i3);
        imageView.setBackground(K);
        xtb.j(imageView, K, M2, null, vsbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (ie3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, rxe.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        xtb.X(textView, zsb.j5, vsbVar);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setText(ue6.M0(2131754152, null));
        linearLayout.addView(textView, rxe.t(-1, -2, 1, 32, 0, 32, 9));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setTextSize(1, 14.0f);
        xtb.X(t96Var, zsb.z6, vsbVar);
        t96Var.setGravity(1);
        b();
        linearLayout.addView(t96Var, rxe.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232060, ue6.N0("ArchiveHintSection1"), ue6.N0("ArchiveHintSection1Info"), vsbVar), rxe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232061, ue6.N0("ArchiveHintSection2"), ue6.N0("ArchiveHintSection2Info"), vsbVar), rxe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, ue6.N0("ArchiveHintSection3"), ue6.N0("ArchiveHintSection3Info"), vsbVar), rxe.t(-1, -2, 7, 32, 0, 32, 16));
        if (ie3Var != null) {
            o51 i4 = ksb.i(24, vsbVar, context, true);
            i4.i(ue6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(ie3Var, (byte) 9));
            linearLayout.addView(i4, rxe.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, vsb vsbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = zsb.j5;
        xtb.s(imageView, i2, vsbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, rxe.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        xtb.X(textView, i2, vsbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(0, gl.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, rxe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        xtb.X(textView2, zsb.z6, vsbVar);
        textView2.setTextSize(0, gl.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, rxe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, rxe.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        boolean z;
        String str;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = pw2.r(this.a).Y;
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
        String N0 = ue6.N0(str);
        int i = zsb.Xc;
        SpannableStringBuilder O2 = gl.O2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(2131232067).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        zn2 zn2Var = new zn2(0, mutate);
        zn2Var.a(i);
        zn2Var.c(gl.M(18.0f));
        zn2Var.F = gl.M(11.0f);
        zn2Var.r = -gl.M(5.0f);
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        this.b.setText(gl.H2(O2, spannableString, ">"));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.k0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.f(this.a).b(this, kr7.k0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.a).n(this, kr7.k0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
