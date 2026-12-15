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
public final class w4b extends FrameLayout {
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
    public final gn w;

    public w4b(Context context, yxb yxbVar) {
        super(context);
        this.w = new gn(this, 0L, 500L, f73.h);
        Drawable e = o40.e(context, 2131232787);
        this.b = e;
        ezb.x(this, e, cyb.b5, yxbVar, PorterDuff.Mode.SRC_IN);
        this.c = o40.e(context, 2131232786);
        setWillNotDraw(false);
        jo joVar = new jo(context, false, false, false);
        this.d = joVar;
        ezb.U(joVar, cyb.A6, yxbVar);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(16.0f));
        addView(joVar, h3f.d(-1, 20.0f, 51, 64.0f, 8.0f, 80.0f, 0.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new qh6(bm.M(90.0f), joVar), 0, 1, 33);
        jo joVar2 = new jo(context, false, true, true);
        this.e = joVar2;
        int i = cyb.t6;
        ezb.U(joVar2, i, yxbVar);
        joVar2.setTextSize(bm.M(13.0f));
        addView(joVar2, h3f.d(-1, 14.0f, 51, 64.0f, 31.0f, 80.0f, 0.0f));
        SpannableString spannableString2 = new SpannableString("x");
        this.n = spannableString2;
        spannableString2.setSpan(new qh6(bm.M(70.0f), joVar2), 0, 1, 33);
        TextView textView = new TextView(context);
        this.f = textView;
        ezb.X(textView, i, yxbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        addView(textView, h3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(bm.M(20.0f));
        ezb.O(radioButton, cyb.d7, cyb.y5, yxbVar);
        addView(radioButton, h3f.d(20, 20.0f, 19, 22.0f, 0.0f, 0.0f, 0.0f));
    }

    public TL_stars.TL_starsGiveawayOption getOption() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.w.e(false, this.s);
        float M = bm.M(24.0f);
        float M2 = bm.M(24.0f);
        float M3 = bm.M(2.5f);
        float M4 = bm.M(64.0f);
        float M5 = bm.M(8.0f);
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
        this.d.setTranslationX((M3 * e) + bm.M(22.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
    }
}
