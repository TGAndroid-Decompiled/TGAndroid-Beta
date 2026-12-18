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
public class PollVotesAlert$UserCell extends LinearLayout implements c6c {
    public ArrayList H;
    public final jy8 I;
    public final xf0 a;
    public final t3b b;
    public final TextView c;
    public final TextView d;
    public final ld0 e;
    public final tjb f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(jy8 jy8Var, Context context) {
        super(context);
        this.I = jy8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        this.e = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(18.0f));
        addView(xf0Var, zdf.t(34, 34, 16, 0, 0, 11, 0));
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        int i = j6c.d5;
        m7c.W(t3bVar, i, null);
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(16);
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 16);
        addView(t3bVar, zdf.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        m7c.X(textView, j6c.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, zdf.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        m7c.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, zdf.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new tjb(20, t3bVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t9));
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
        jy8 jy8Var = this.I;
        RectF rectF = jy8Var.F1;
        Paint paint = jy8Var.z1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            xf0 xf0Var = this.a;
            canvas.drawCircle((xf0Var.getMeasuredWidth() / 2) + xf0Var.getLeft(), (xf0Var.getMeasuredHeight() / 2) + xf0Var.getTop(), xf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = cm.M(65.0f);
                M2 = cm.M(48.0f);
            } else {
                M = cm.M(65.0f);
                M2 = cm.M(60.0f);
            }
            if (on6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - cm.M(4.0f), M + M2, cm.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = cm.M(119.0f);
                M4 = cm.M(60.0f);
            } else {
                M3 = cm.M(131.0f);
                M4 = cm.M(80.0f);
            }
            if (on6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - cm.M(4.0f), M3 + M4, cm.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
        }
        if (this.s) {
            if (!on6.a0) {
                f = cm.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        tjb tjbVar = this.f;
        if (tjbVar != null) {
            try {
                pm pmVar = tjbVar.a;
                if (pmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && pmVar.J != null) {
                    int i = j6c.t9;
                    jy8 jy8Var = this.I;
                    qn qnVar = jy8.K1;
                    pmVar.k(Integer.valueOf(j6c.u0(i, jy8Var.K0)));
                    t3b t3bVar = this.b;
                    if (t3bVar != null) {
                        t3bVar.invalidate();
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
