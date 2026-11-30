package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadioButton;
public final class wya extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final in d;
    public final in e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final mm w;

    public wya(Context context, trb trbVar) {
        super(context);
        this.w = new mm(this, 0L, 500L, v43.h);
        Drawable e = b00.e(context, 2131232779);
        this.b = e;
        vsb.x(this, e, xrb.h5, trbVar, PorterDuff.Mode.SRC_IN);
        this.c = b00.e(context, 2131232778);
        setWillNotDraw(false);
        in inVar = new in(context, false, false, false);
        this.d = inVar;
        vsb.U(inVar, xrb.G6, trbVar);
        inVar.setTypeface(hl.o());
        inVar.setTextSize(hl.M(16.0f));
        addView(inVar, rwe.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new gd6(hl.M(90.0f), inVar), 0, 1, 33);
        in inVar2 = new in(context, false, true, true);
        this.e = inVar2;
        int i = xrb.z6;
        vsb.U(inVar2, i, trbVar);
        inVar2.setTextSize(hl.M(13.0f));
        addView(inVar2, rwe.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new gd6(hl.M(70.0f), inVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        vsb.X(textView, i, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(hl.M(20.0f));
        vsb.O(radioButton, xrb.j7, xrb.E5, trbVar);
        addView(radioButton, rwe.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.w.e(false, this.s);
        float M = hl.M(24.0f);
        float M2 = hl.M(24.0f);
        float M3 = hl.M(2.5f);
        float M4 = hl.M(64.0f);
        float M5 = hl.M(8.0f);
        for (int ceil = ((int) Math.ceil(e)) - 1; ceil >= 0; ceil--) {
            float i = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f = (((ceil - 1) - (1.0f - i)) * M3 * 1.0f) + M4;
            int i2 = (int) f;
            int i3 = (int) M5;
            int i4 = (int) (f + M);
            int i5 = (int) (M5 + M2);
            Drawable drawable = this.b;
            drawable.setBounds(i2, i3, i4, i5);
            int i6 = (int) (i * 255.0f);
            drawable.setAlpha(i6);
            drawable.draw(canvas);
            Drawable drawable2 = this.c;
            drawable2.setBounds(i2, i3, i4, i5);
            drawable2.setAlpha(i6);
            drawable2.draw(canvas);
        }
        this.d.setTranslationX((M3 * e) + hl.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), 1073741824));
    }
}
