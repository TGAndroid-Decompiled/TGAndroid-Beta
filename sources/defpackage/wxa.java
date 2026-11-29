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
public final class wxa extends FrameLayout {
    public final RadioButton a;
    public final Drawable b;
    public final Drawable c;
    public final jo d;
    public final jo e;
    public final TextView f;
    public final SpannableString h;
    public final SpannableString n;
    public TL_stars.TL_starsGiveawayOption r;
    public int s;
    public final mn w;

    public wxa(Context context, wqb wqbVar) {
        super(context);
        this.w = new mn(this, 0L, 500L, r53.h);
        Drawable e = b10.e(context, 2131232777);
        this.b = e;
        asb.x(this, e, brb.h5, wqbVar, PorterDuff.Mode.SRC_IN);
        this.c = b10.e(context, 2131232776);
        setWillNotDraw(false);
        jo joVar = new jo(context, false, false, false);
        this.d = joVar;
        asb.U(joVar, brb.G6, wqbVar);
        joVar.setTypeface(hm.o());
        joVar.setTextSize(hm.L(16.0f));
        addView(joVar, dve.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new xc6(hm.L(90.0f), joVar), 0, 1, 33);
        jo joVar2 = new jo(context, false, true, true);
        this.e = joVar2;
        int i = brb.z6;
        asb.U(joVar2, i, wqbVar);
        joVar2.setTextSize(hm.L(13.0f));
        addView(joVar2, dve.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new xc6(hm.L(70.0f), joVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        asb.X(textView, i, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(hm.L(20.0f));
        asb.O(radioButton, brb.j7, brb.E5, wqbVar);
        addView(radioButton, dve.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.w.e(false, this.s);
        float L = hm.L(24.0f);
        float L2 = hm.L(24.0f);
        float L3 = hm.L(2.5f);
        float L4 = hm.L(64.0f);
        float L5 = hm.L(8.0f);
        for (int ceil = ((int) Math.ceil(e)) - 1; ceil >= 0; ceil--) {
            float i = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f = (((ceil - 1) - (1.0f - i)) * L3 * 1.0f) + L4;
            int i2 = (int) f;
            int i3 = (int) L5;
            int i4 = (int) (f + L);
            int i5 = (int) (L5 + L2);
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
        this.d.setTranslationX((L3 * e) + hm.L(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
    }
}
