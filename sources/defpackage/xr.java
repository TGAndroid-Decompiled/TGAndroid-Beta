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
public final class xr extends FrameLayout implements jr7 {
    public final int a;
    public final t96 b;
    public final Runnable c;

    public xr(Context context, int i, ysb ysbVar, Runnable runnable, ie3 ie3Var) {
        super(context);
        int i2;
        this.a = i;
        this.c = runnable;
        pw2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = gl.M(80.0f);
        int i3 = ctb.K7;
        ShapeDrawable K = ctb.K(M, ctb.v0(i3, ysbVar));
        wtb M2 = aub.M(i3);
        imageView.setBackground(K);
        aub.j(imageView, K, M2, null, ysbVar);
        imageView.setImageResource(2131231608);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (ie3Var != null) {
            i2 = 14;
        } else {
            i2 = 0;
        }
        linearLayout.addView(imageView, uxe.t(80, 80, 49, 0, i2, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        aub.X(textView, ctb.j5, ysbVar);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setText(ve6.M0(2131754152, null));
        linearLayout.addView(textView, uxe.t(-1, -2, 1, 32, 0, 32, 9));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setTextSize(1, 14.0f);
        aub.X(t96Var, ctb.z6, ysbVar);
        t96Var.setGravity(1);
        b();
        linearLayout.addView(t96Var, uxe.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(2131232060, ve6.N0("ArchiveHintSection1"), ve6.N0("ArchiveHintSection1Info"), ysbVar), uxe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232061, ve6.N0("ArchiveHintSection2"), ve6.N0("ArchiveHintSection2Info"), ysbVar), uxe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(2131232063, ve6.N0("ArchiveHintSection3"), ve6.N0("ArchiveHintSection3Info"), ysbVar), uxe.t(-1, -2, 7, 32, 0, 32, 16));
        if (ie3Var != null) {
            o51 i4 = nsb.i(24, ysbVar, context, true);
            i4.i(ve6.N0("GotIt"), false, true);
            i4.setOnClickListener(new k1(ie3Var, (byte) 9));
            linearLayout.addView(i4, uxe.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, ysb ysbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = ctb.j5;
        aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, uxe.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        aub.X(textView, i2, ysbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(0, gl.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, uxe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        aub.X(textView2, ctb.z6, ysbVar);
        textView2.setTextSize(0, gl.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, uxe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, uxe.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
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
        String N0 = ve6.N0(str);
        int i = ctb.Xc;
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
        if (i == nr7.k0) {
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.a).b(this, nr7.k0);
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.a).n(this, nr7.k0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(400.0f), View.MeasureSpec.getSize(i)), 1073741824), i2);
    }
}
