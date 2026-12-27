package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class wla extends FrameLayout {
    public final LinearLayout a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final RectF e;
    public float f;
    public float h;
    public final RectF n;
    public float r;
    public boolean s;
    public final js9 w;
    public ValueAnimator x;
    public final ema y;

    public wla(ema emaVar, Context context) {
        super(context);
        this.y = emaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = new RectF();
        this.n = new RectF();
        this.r = 1.0f;
        int i = ord.c6;
        ua3 ua3Var = emaVar.s;
        paint.setColor(ord.u0(i, ua3Var));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setText(qo6.M0(2131754239, null));
        int i2 = ord.d5;
        qsd.X(textView, i2, ua3Var);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setText(qo6.M0(2131751703, null));
        qsd.X(textView2, i2, ua3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        linearLayout.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        linearLayout.addView(textView, tzg.t(-2, -2, 0, 13, 0, 0, 0));
        linearLayout.addView(textView2, tzg.t(-2, -2, 0, 0, 0, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.a = linearLayout2;
        linearLayout2.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        ShapeDrawable Z = ord.Z(an.M(26.0f), ord.u0(i, ua3Var));
        msd M = qsd.M(i);
        linearLayout2.setBackground(Z);
        qsd.j(linearLayout2, Z, M, null, ua3Var);
        linearLayout2.setOrientation(0);
        js9 js9Var = new js9(getContext());
        this.w = js9Var;
        js9Var.r = true;
        js9Var.a(2131231931, false);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(js9Var);
        imageView.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        linearLayout2.addView(imageView, tzg.o(26, 26));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(2131230875);
        linearLayout2.addView(imageView2, tzg.o(16, 26));
        addView(linearLayout, tzg.c(-2.0f, -2));
        addView(linearLayout2, tzg.d(-2, -2.0f, 5, 13.0f, 6.0f, 13.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final wla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wla wlaVar = this.b;
                switch (b) {
                    case 0:
                        ema emaVar2 = wlaVar.y;
                        sla slaVar = emaVar2.S;
                        if (slaVar.b) {
                            slaVar.b = false;
                            emaVar2.g(true);
                            emaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        ema emaVar3 = wlaVar.y;
                        sla slaVar2 = emaVar3.S;
                        if (!slaVar2.b) {
                            slaVar2.b = true;
                            emaVar3.g(true);
                            emaVar3.e();
                            return;
                        }
                        return;
                    default:
                        ema emaVar4 = wlaVar.y;
                        vla vlaVar = new vla(wlaVar, wlaVar.getContext(), emaVar4.s);
                        emaVar4.f = vlaVar;
                        LinearLayout linearLayout3 = wlaVar.a;
                        vlaVar.a = true;
                        ((o8) vlaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - an.M(8.0f));
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final wla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wla wlaVar = this.b;
                switch (b) {
                    case 0:
                        ema emaVar2 = wlaVar.y;
                        sla slaVar = emaVar2.S;
                        if (slaVar.b) {
                            slaVar.b = false;
                            emaVar2.g(true);
                            emaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        ema emaVar3 = wlaVar.y;
                        sla slaVar2 = emaVar3.S;
                        if (!slaVar2.b) {
                            slaVar2.b = true;
                            emaVar3.g(true);
                            emaVar3.e();
                            return;
                        }
                        return;
                    default:
                        ema emaVar4 = wlaVar.y;
                        vla vlaVar = new vla(wlaVar, wlaVar.getContext(), emaVar4.s);
                        emaVar4.f = vlaVar;
                        LinearLayout linearLayout3 = wlaVar.a;
                        vlaVar.a = true;
                        ((o8) vlaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - an.M(8.0f));
                        return;
                }
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final wla b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wla wlaVar = this.b;
                switch (b) {
                    case 0:
                        ema emaVar2 = wlaVar.y;
                        sla slaVar = emaVar2.S;
                        if (slaVar.b) {
                            slaVar.b = false;
                            emaVar2.g(true);
                            emaVar2.e();
                            return;
                        }
                        return;
                    case 1:
                        ema emaVar3 = wlaVar.y;
                        sla slaVar2 = emaVar3.S;
                        if (!slaVar2.b) {
                            slaVar2.b = true;
                            emaVar3.g(true);
                            emaVar3.e();
                            return;
                        }
                        return;
                    default:
                        ema emaVar4 = wlaVar.y;
                        vla vlaVar = new vla(wlaVar, wlaVar.getContext(), emaVar4.s);
                        emaVar4.f = vlaVar;
                        LinearLayout linearLayout3 = wlaVar.a;
                        vlaVar.a = true;
                        ((o8) vlaVar.b).showAsDropDown(linearLayout3, 0, (-linearLayout3.getMeasuredHeight()) - an.M(8.0f));
                        return;
                }
            }
        });
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Rect rect;
        float f;
        if (this.y.a0) {
            boolean z = this.s;
            TextView textView = this.d;
            float f2 = 0.5f;
            TextView textView2 = this.c;
            if (!z) {
                rect = an.Q;
                textView2.getHitRect(rect);
                f = 0.5f;
                f2 = 1.0f;
            } else {
                rect = an.Q;
                textView.getHitRect(rect);
                f = 1.0f;
            }
            RectF rectF = this.n;
            rectF.set(rect);
            float f3 = this.r;
            if (f3 != 1.0f) {
                f2 = an.V1(this.f, f2, f3);
                f = an.V1(this.h, f, this.r);
                an.Z1(this.r, this.e, rectF, rectF);
            }
            textView2.setAlpha(f2);
            textView.setAlpha(f);
            float height = rectF.height() / 2.0f;
            canvas.drawRoundRect(rectF, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }
}
