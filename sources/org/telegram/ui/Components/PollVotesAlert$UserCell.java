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
public class PollVotesAlert$UserCell extends LinearLayout implements hqb {
    public ArrayList E;
    public final wk8 F;
    public final de0 a;
    public final qoa b;
    public final TextView c;
    public final TextView d;
    public final rb0 e;
    public final q4b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(wk8 wk8Var, Context context) {
        super(context);
        this.F = wk8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(gl.M(18.0f));
        addView(de0Var, que.t(34, 34, 16, 0, 0, 11, 0));
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        int i = pqb.j5;
        nrb.W(qoaVar, i, null);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(16);
        qoaVar.setGravity((sc6.a0 ? 5 : 3) | 16);
        addView(qoaVar, que.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        nrb.X(textView, pqb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, que.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        nrb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, que.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new q4b(20, qoaVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z9));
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
        wk8 wk8Var = this.F;
        RectF rectF = wk8Var.G1;
        Paint paint = wk8Var.A1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            de0 de0Var = this.a;
            canvas.drawCircle((de0Var.getMeasuredWidth() / 2) + de0Var.getLeft(), (de0Var.getMeasuredHeight() / 2) + de0Var.getTop(), de0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = gl.M(65.0f);
                M2 = gl.M(48.0f);
            } else {
                M = gl.M(65.0f);
                M2 = gl.M(60.0f);
            }
            if (sc6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - gl.M(4.0f), M + M2, gl.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = gl.M(119.0f);
                M4 = gl.M(60.0f);
            } else {
                M3 = gl.M(131.0f);
                M4 = gl.M(80.0f);
            }
            if (sc6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - gl.M(4.0f), M3 + M4, gl.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        }
        if (this.s) {
            if (!sc6.a0) {
                f = gl.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        q4b q4bVar = this.f;
        if (q4bVar != null) {
            try {
                tl tlVar = q4bVar.a;
                if (tlVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && tlVar.G != null) {
                    int i = pqb.z9;
                    wk8 wk8Var = this.F;
                    pm pmVar = wk8.L1;
                    tlVar.k(Integer.valueOf(pqb.v0(i, wk8Var.J0)));
                    qoa qoaVar = this.b;
                    if (qoaVar != null) {
                        qoaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
