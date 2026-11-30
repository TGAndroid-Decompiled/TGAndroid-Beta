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
import org.telegram.tgnet.TLRPC;
public class PollVotesAlert$UserCell extends LinearLayout implements qrb {
    public ArrayList E;
    public final gm8 F;
    public final de0 a;
    public final xpa b;
    public final TextView c;
    public final TextView d;
    public final rb0 e;
    public final w5b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(gm8 gm8Var, Context context) {
        super(context);
        this.F = gm8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        this.e = new rb0((trb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(18.0f));
        addView(de0Var, rwe.t(34, 34, 16, 0, 0, 11, 0));
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        int i = xrb.j5;
        vsb.W(xpaVar, i, null);
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(16);
        xpaVar.setGravity((xd6.a0 ? 5 : 3) | 16);
        addView(xpaVar, rwe.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        vsb.X(textView, xrb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, rwe.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        vsb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, rwe.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new w5b(20, xpaVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z9));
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
        gm8 gm8Var = this.F;
        RectF rectF = gm8Var.G1;
        Paint paint = gm8Var.A1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            de0 de0Var = this.a;
            canvas.drawCircle((de0Var.getMeasuredWidth() / 2) + de0Var.getLeft(), (de0Var.getMeasuredHeight() / 2) + de0Var.getTop(), de0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = hl.M(65.0f);
                M2 = hl.M(48.0f);
            } else {
                M = hl.M(65.0f);
                M2 = hl.M(60.0f);
            }
            if (xd6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - hl.M(4.0f), M + M2, hl.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = hl.M(119.0f);
                M4 = hl.M(60.0f);
            } else {
                M3 = hl.M(131.0f);
                M4 = hl.M(80.0f);
            }
            if (xd6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - hl.M(4.0f), M3 + M4, hl.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
        }
        if (this.s) {
            if (!xd6.a0) {
                f = hl.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        w5b w5bVar = this.f;
        if (w5bVar != null) {
            try {
                ul ulVar = w5bVar.a;
                if (ulVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && ulVar.G != null) {
                    int i = xrb.z9;
                    gm8 gm8Var = this.F;
                    qm qmVar = gm8.L1;
                    ulVar.k(Integer.valueOf(xrb.v0(i, gm8Var.J0)));
                    xpa xpaVar = this.b;
                    if (xpaVar != null) {
                        xpaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
