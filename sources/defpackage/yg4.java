package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class yg4 extends FrameLayout {
    public final float[] H;
    public final xc I;
    public final FrameLayout a;
    public final kpa b;
    public final kpa c;
    public final ImageView d;
    public final sg4 e;
    public final ac f;
    public final ac h;
    public final TextView n;
    public final e r;
    public String s;
    public float w;
    public ValueAnimator x;
    public o8 y;

    public yg4(xc xcVar, Activity activity, e eVar) {
        super(activity);
        this.I = xcVar;
        this.H = new float[2];
        this.r = eVar;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        int M = pm.M(8.0f);
        int i = ave.Y6;
        int v0 = ave.v0(null, i, false);
        int v02 = ave.v0(null, i, false);
        int i2 = ave.c6;
        int s = ave.s(v02, ave.v0(null, i2, false));
        Drawable h0 = ave.h0(M, M, M, M, v0, s, s);
        xve M2 = bwe.M(i);
        xve p = bwe.p(i, i2);
        frameLayout.setBackground(h0);
        bwe.j(frameLayout, h0, M2, p, null);
        frameLayout.setOnClickListener(new pg4(this, (byte) 0));
        addView(frameLayout, g2i.d(-1, 48.0f, 55, 22.0f, 9.0f, 22.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        this.b = kpaVar;
        kpaVar.setTextSize(16);
        int i3 = ave.A6;
        bwe.W(kpaVar, i3, null);
        SpannableString spannableString = new SpannableString("t.me/folder/N3k/dImA/bIo");
        ?? obj = new Object();
        obj.a |= 256;
        spannableString.setSpan(new rte(obj, 0), 0, spannableString.length(), 33);
        kpaVar.l(spannableString, false);
        kpaVar.setAlpha(1.0f);
        frameLayout.addView(kpaVar, g2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 40.0f, 0.0f));
        kpa kpaVar2 = new kpa(activity);
        this.c = kpaVar2;
        kpaVar2.setTextSize(16);
        bwe.W(kpaVar2, i3, null);
        kpaVar2.l(spannableString, false);
        kpaVar2.setAlpha(0.0f);
        frameLayout.addView(kpaVar2, g2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.d = imageView;
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231253));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.l5, null, PorterDuff.Mode.SRC_IN);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(8);
        imageView.setContentDescription(rf6.M0(2131754834, null));
        imageView.setOnClickListener(new pg4(this, (byte) 1));
        frameLayout.addView(imageView, g2i.d(40, 40.0f, 21, 4.0f, 4.0f, 4.0f, 4.0f));
        sg4 sg4Var = new sg4(activity);
        this.e = sg4Var;
        addView(sg4Var, g2i.d(-1, 42.0f, 55, 22.0f, 69.0f, 22.0f, 0.0f));
        ac acVar = new ac(activity, (byte) 23);
        this.f = acVar;
        acVar.setGravity(17);
        int i4 = ave.Bi;
        bwe.X(acVar, i4, null);
        acVar.setBackground(ave.W(822083583, 8, 8));
        acVar.setTypeface(pm.o());
        acVar.setTextSize(14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new fn2(0, activity.getDrawable(2131232119)), 0, 1, 0);
        spannableStringBuilder.setSpan(new fh3(pm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131748562, null));
        spannableStringBuilder.append((CharSequence) ".").setSpan(new fh3(pm.M(5.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        acVar.setText(spannableStringBuilder);
        acVar.setOnClickListener(new pg4(this, (byte) 2));
        acVar.setAlpha(0.0f);
        acVar.setVisibility(8);
        sg4Var.addView(acVar, g2i.e(-1, -1, 3));
        ac acVar2 = new ac(activity, (byte) 24);
        this.h = acVar2;
        acVar2.setGravity(17);
        bwe.X(acVar2, i4, null);
        acVar2.setBackground(ave.W(822083583, 8, 8));
        acVar2.setTypeface(pm.o());
        acVar2.setTextSize(14.0f);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new fn2(0, activity.getDrawable(2131232379)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new fh3(pm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131748561, null));
        spannableStringBuilder2.append((CharSequence) ".").setSpan(new fh3(pm.M(5.0f)), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 0);
        acVar2.setText(spannableStringBuilder2);
        acVar2.setOnClickListener(new pg4(this, (byte) 3));
        acVar2.setAlpha(0.0f);
        acVar2.setVisibility(8);
        sg4Var.addView(acVar2, g2i.e(-1, -1, 5));
        TextView textView = new TextView(activity);
        this.n = textView;
        textView.setGravity(17);
        bwe.X(textView, i4, null);
        textView.setBackground(ave.W(822083583, 8, 8));
        textView.setTypeface(pm.o());
        textView.setTextSize(14.0f);
        textView.setText("Generate Invite Link");
        textView.setOnClickListener(new u20(this, (byte) 6));
        textView.setAlpha(1.0f);
        textView.setVisibility(0);
        sg4Var.addView(textView, g2i.c(-1.0f, -1));
    }

    public static void a(FrameLayout frameLayout, FrameLayout frameLayout2, float[] fArr) {
        float f = 0.0f;
        float f2 = 0.0f;
        FrameLayout frameLayout3 = frameLayout;
        while (frameLayout3 != frameLayout2) {
            float y = frameLayout3.getY() + f;
            f2 += frameLayout3.getX();
            if (frameLayout3 instanceof ScrollView) {
                y -= frameLayout3.getScrollY();
            }
            f = y;
            if (!(frameLayout3.getParent() instanceof View)) {
                break;
            }
            ?? r3 = (View) frameLayout3.getParent();
            boolean z = r3 instanceof ViewGroup;
            frameLayout3 = r3;
            if (!z) {
                return;
            }
        }
        fArr[0] = f2 - frameLayout2.getPaddingLeft();
        fArr[1] = f - frameLayout2.getPaddingTop();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(127.0f), 1073741824));
    }
}
