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
public final class xza extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final hn d;
    public final hn e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final lm w;

    public xza(Context context, vsb vsbVar) {
        super(context);
        this.w = new lm(this, 0L, 500L, q53.h);
        Drawable e = m00.e(context, 2131232779);
        this.b = e;
        xtb.x(this, e, zsb.h5, vsbVar, PorterDuff.Mode.SRC_IN);
        this.c = m00.e(context, 2131232778);
        setWillNotDraw(false);
        hn hnVar = new hn(context, false, false, false);
        this.d = hnVar;
        xtb.U(hnVar, zsb.G6, vsbVar);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(16.0f));
        addView(hnVar, rxe.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new de6(gl.M(90.0f), hnVar), 0, 1, 33);
        hn hnVar2 = new hn(context, false, true, true);
        this.e = hnVar2;
        int i = zsb.z6;
        xtb.U(hnVar2, i, vsbVar);
        hnVar2.setTextSize(gl.M(13.0f));
        addView(hnVar2, rxe.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new de6(gl.M(70.0f), hnVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        xtb.X(textView, i, vsbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, rxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(gl.M(20.0f));
        xtb.O(radioButton, zsb.j7, zsb.E5, vsbVar);
        addView(radioButton, rxe.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.w.e(false, this.s);
        float M = gl.M(24.0f);
        float M2 = gl.M(24.0f);
        float M3 = gl.M(2.5f);
        float M4 = gl.M(64.0f);
        float M5 = gl.M(8.0f);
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
        this.d.setTranslationX((M3 * e) + gl.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
    }
}
