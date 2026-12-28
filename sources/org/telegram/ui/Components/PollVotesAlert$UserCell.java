package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public class PollVotesAlert$UserCell extends LinearLayout implements tie {
    public ArrayList H;
    public final ir8 I;
    public final cg0 a;
    public final hua b;
    public final TextView c;
    public final TextView d;
    public final sd0 e;
    public final dab f;
    public qzc h;
    public tub n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(ir8 ir8Var, Context context) {
        super(context);
        this.I = ir8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.e = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        addView(cg0Var, nqh.t(34, 34, 16, 0, 0, 11, 0));
        hua huaVar = new hua(context);
        this.b = huaVar;
        int i = aje.d5;
        cke.W(huaVar, i, null);
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(16);
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 16);
        addView(huaVar, nqh.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        cke.X(textView, aje.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, nqh.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        cke.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, nqh.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new dab(20, huaVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.t9));
    }

    public float getPlaceholderAlpha() {
        return this.y;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.f.a.b();
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int measuredHeight;
        int M;
        int M2;
        int M3;
        int M4;
        int i;
        ir8 ir8Var = this.I;
        RectF rectF = ir8Var.F1;
        Paint paint = ir8Var.z1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            cg0 cg0Var = this.a;
            canvas.drawCircle((cg0Var.getMeasuredWidth() / 2) + cg0Var.getLeft(), (cg0Var.getMeasuredHeight() / 2) + cg0Var.getTop(), cg0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = nm.M(65.0f);
                M2 = nm.M(48.0f);
            } else {
                M = nm.M(65.0f);
                M2 = nm.M(60.0f);
            }
            if (ki6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - nm.M(4.0f), M + M2, nm.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = nm.M(119.0f);
                M4 = nm.M(60.0f);
            } else {
                M3 = nm.M(131.0f);
                M4 = nm.M(80.0f);
            }
            if (ki6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - nm.M(4.0f), M3 + M4, nm.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        }
        if (this.s) {
            if (!ki6.a0) {
                f = nm.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        dab dabVar = this.f;
        if (dabVar != null) {
            try {
                an anVar = dabVar.a;
                if (anVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && anVar.J != null) {
                    int i = aje.t9;
                    ir8 ir8Var = this.I;
                    bo boVar = ir8.K1;
                    anVar.k(Integer.valueOf(aje.u0(i, ir8Var.K0)));
                    hua huaVar = this.b;
                    if (huaVar != null) {
                        huaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
