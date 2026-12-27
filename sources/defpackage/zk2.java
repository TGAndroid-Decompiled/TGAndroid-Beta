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
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;
public final class zk2 extends LinearLayout {
    public final byte a;
    public Object b;
    public Object c;
    public View d;

    public zk2(Context context, krd krdVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                gld gldVar = new gld(context, 70, 0);
                frameLayout.addView(gldVar, tzg.c(-1.0f, -1));
                vye vyeVar = new vye(170, context, false);
                this.b = vyeVar;
                vyeVar.setStarParticlesView(gldVar);
                frameLayout.addView(vyeVar, tzg.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                vyeVar.setPaused(false);
                addView(frameLayout, tzg.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                sw2.t(textView, 1, 20.0f);
                int i = ord.d5;
                qsd.X(textView, i, krdVar);
                textView.setGravity(17);
                addView(textView, tzg.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                qsd.X(textView2, i, krdVar);
                textView2.setGravity(17);
                addView(textView2, tzg.t(-2, -2, 1, 0, 9, 0, 18));
                return;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new cib(context, 70, 0), tzg.c(-1.0f, -1));
                vg0 vg0Var = new vg0(context);
                this.b = vg0Var;
                vg0Var.setRoundRadius(an.M(50.0f));
                frameLayout2.addView(vg0Var, tzg.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, tzg.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                sw2.t(textView3, 1, 20.0f);
                int i2 = ord.d5;
                qsd.X(textView3, i2, krdVar);
                textView3.setGravity(17);
                addView(textView3, tzg.t(-2, -2, 1, 0, 2, 0, 0));
                pj6 pj6Var = new pj6(context, krdVar);
                this.d = pj6Var;
                qsd.G(pj6Var, ord.Rc, krdVar);
                pj6Var.setTextSize(1, 14.0f);
                qsd.X(pj6Var, i2, krdVar);
                pj6Var.setGravity(17);
                addView(pj6Var, tzg.t(-2, -2, 1, 0, 9, 0, 18));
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
                q qVar = (q) this.d;
                paint.setColor(ord.u0(ord.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - an.M(13.0f);
                float M = an.M(91.0f);
                e7 e7Var = qVar.J;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * an.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, an.M(5.0f), left + ((int) (M + f)), an.M(37.0f));
                canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), paint);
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(32.0f), 1073741824));
                return;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                tj9 tj9Var = (tj9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), Integer.MIN_VALUE);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = w50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), an.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tj9Var.getLayoutParams();
                    if (z < an.M(56.0f)) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    if (tj9Var.getVisibility() != i3) {
                        tj9Var.setVisibility(i3);
                    }
                    int max = Math.max(0, z);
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

    public zk2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    public zk2(al2 al2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = ord.A6;
        krd krdVar = al2Var.b;
        ord.u0(i2, krdVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            qsd.s(imageView, i2, krdVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        ip ipVar = new ip(context, false, true, false);
        this.c = ipVar;
        ipVar.setTextSize(an.M(13.0f));
        qsd.U(ipVar, i2, krdVar);
        ipVar.setIncludeFontPadding(false);
        ipVar.setTypeface(an.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(2131230875).mutate();
        qsd.x(this, mutate, i2, krdVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (qo6.a0) {
            addView(view, tzg.t(16, 16, 16, 11, 0, 3, 0));
            addView(ipVar, tzg.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, tzg.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, tzg.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(ipVar, tzg.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, tzg.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = ord.c6;
        Drawable W = ord.W(ord.u0(i3, krdVar), 16, 16);
        msd M = qsd.M(i3);
        setBackground(W);
        qsd.j(this, W, null, M, krdVar);
        setClickable(true);
    }

    public zk2(Context context, TextView textView, TextView textView2, tj9 tj9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = tj9Var;
    }

    public zk2(LaunchActivity launchActivity, int i, q8a q8aVar, jo0 jo0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(an.M(17.0f), an.M(17.0f), an.M(17.0f), an.M(17.0f));
        eo0 c = q8aVar.c(imageView, jo0Var, false);
        g19.s(c, an.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) ord.g0(an.M(52.0f), 0, gr2.p(-1, 51)), an.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, tzg.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, tzg.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    public zk2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                vg0 vg0Var = new vg0(context);
                this.b = vg0Var;
                vg0Var.setRoundRadius(an.M(35.0f));
                addView(vg0Var, tzg.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(an.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, tzg.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, tzg.o(-1, -2));
                return;
            default:
                return;
        }
    }
}
