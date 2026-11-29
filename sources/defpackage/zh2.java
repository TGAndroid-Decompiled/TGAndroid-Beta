package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.p;
import org.telegram.ui.LaunchActivity;
public final class zh2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public zh2(Context context, wqb wqbVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                rkb rkbVar = new rkb(context, 70, 0);
                frameLayout.addView(rkbVar, dve.c(-1.0f, -1));
                evc evcVar = new evc(170, context, false);
                this.b = evcVar;
                evcVar.setStarParticlesView(rkbVar);
                frameLayout.addView(evcVar, dve.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                evcVar.setPaused(false);
                addView(frameLayout, dve.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                ht2.t(textView, 1, 20.0f);
                int i = brb.j5;
                asb.X(textView, i, wqbVar);
                textView.setGravity(17);
                addView(textView, dve.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                asb.X(textView2, i, wqbVar);
                textView2.setGravity(17);
                addView(textView2, dve.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new o1b(context, 70, 0), dve.c(-1.0f, -1));
                df0 df0Var = new df0(context);
                this.b = df0Var;
                df0Var.setRoundRadius(hm.L(50.0f));
                frameLayout2.addView(df0Var, dve.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, dve.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                ht2.t(textView3, 1, 20.0f);
                int i2 = brb.j5;
                asb.X(textView3, i2, wqbVar);
                textView3.setGravity(17);
                addView(textView3, dve.t(-2, -2, 1, 0, 2, 0, 0));
                n86 n86Var = new n86(context, wqbVar);
                this.d = n86Var;
                asb.G(n86Var, brb.Xc, wqbVar);
                n86Var.setTextSize(1, 14.0f);
                asb.X(n86Var, i2, wqbVar);
                n86Var.setGravity(17);
                addView(n86Var, dve.t(-2, -2, 1, 0, 9, 0, 18));
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        switch (this.a) {
            case 1:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) this.c;
                p pVar = (p) this.d;
                paint.setColor(brb.v0(brb.i5, pVar.e0));
                int left = pVar.F[0].getLeft() - hm.L(13.0f);
                float L = hm.L(91.0f);
                c7 c7Var = pVar.G;
                if (c7Var.getVisibility() == 0) {
                    f = c7Var.getAlpha() * hm.L(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, hm.L(5.0f), left + ((int) (L + f)), hm.L(37.0f));
                canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), paint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                t49 t49Var = (t49) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int y = b10.y(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), hm.L(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) t49Var.getLayoutParams();
                    if (y < hm.L(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (t49Var.getVisibility() != i3) {
                        t49Var.setVisibility(i3);
                    }
                    int max = Math.max(0, y);
                    layoutParams.height = max;
                    layoutParams.width = max;
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        switch (this.a) {
            case 5:
                ((ImageView) this.b).setOnClickListener(onClickListener);
                return;
            default:
                super.setOnClickListener(onClickListener);
                return;
        }
    }

    public zh2(p pVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = pVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public zh2(Context context, TextView textView, TextView textView2, t49 t49Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = t49Var;
    }

    public zh2(ai2 ai2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = brb.G6;
        wqb wqbVar = ai2Var.b;
        brb.v0(i2, wqbVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            asb.s(imageView, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        jo joVar = new jo(context, false, true, false);
        this.c = joVar;
        joVar.setTextSize(hm.L(13.0f));
        asb.U(joVar, i2, wqbVar);
        joVar.setIncludeFontPadding(false);
        joVar.setTypeface(hm.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230872).mutate();
        asb.x(this, mutate, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (nd6.a0) {
            addView(view, dve.t(16, 16, 16, 11, 0, 3, 0));
            addView(joVar, dve.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, dve.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, dve.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(joVar, dve.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, dve.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = brb.i6;
        Drawable Y = brb.Y(brb.v0(i3, wqbVar), 16, 16);
        wrb M = asb.M(i3);
        setBackground(Y);
        asb.j(this, Y, null, M, wqbVar);
        setClickable(true);
    }

    public zh2(LaunchActivity launchActivity, int i, ot9 ot9Var, om0 om0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(hm.L(17.0f), hm.L(17.0f), hm.L(17.0f), hm.L(17.0f));
        jm0 c = ot9Var.c(imageView, om0Var, false);
        um8.r(c, hm.L(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) brb.h0(hm.L(52.0f), 0, co2.p(-1, 51)), hm.L(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, dve.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, dve.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public zh2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                df0 df0Var = new df0(context);
                this.b = df0Var;
                df0Var.setRoundRadius(hm.L(35.0f));
                addView(df0Var, dve.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(hm.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, dve.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(hm.L(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, dve.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
