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
public class PollVotesAlert$UserCell extends LinearLayout implements fwb {
    public ArrayList E;
    public final wq8 F;
    public final lf0 a;
    public final qua b;
    public final TextView c;
    public final TextView d;
    public final zc0 e;
    public final nab f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(wq8 wq8Var, Context context) {
        super(context);
        this.F = wq8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.e = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(18.0f));
        addView(lf0Var, k1f.t(34, 34, 16, 0, 0, 11, 0));
        qua quaVar = new qua(context);
        this.b = quaVar;
        int i = nwb.j5;
        lxb.W(quaVar, i, null);
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(16);
        quaVar.setGravity((kh6.a0 ? 5 : 3) | 16);
        addView(quaVar, k1f.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        lxb.X(textView, nwb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, k1f.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        lxb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, k1f.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new nab(20, quaVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z9));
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
        wq8 wq8Var = this.F;
        RectF rectF = wq8Var.C1;
        Paint paint = wq8Var.w1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            lf0 lf0Var = this.a;
            canvas.drawCircle((lf0Var.getMeasuredWidth() / 2) + lf0Var.getLeft(), (lf0Var.getMeasuredHeight() / 2) + lf0Var.getTop(), lf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = bm.M(65.0f);
                M2 = bm.M(48.0f);
            } else {
                M = bm.M(65.0f);
                M2 = bm.M(60.0f);
            }
            if (kh6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - bm.M(4.0f), M + M2, bm.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = bm.M(119.0f);
                M4 = bm.M(60.0f);
            } else {
                M3 = bm.M(131.0f);
                M4 = bm.M(80.0f);
            }
            if (kh6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - bm.M(4.0f), M3 + M4, bm.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        }
        if (this.s) {
            if (!kh6.a0) {
                f = bm.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        nab nabVar = this.f;
        if (nabVar != null) {
            try {
                om omVar = nabVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && omVar.G != null) {
                    int i = nwb.z9;
                    wq8 wq8Var = this.F;
                    pn pnVar = wq8.H1;
                    omVar.k(Integer.valueOf(nwb.w0(i, wq8Var.H0)));
                    qua quaVar = this.b;
                    if (quaVar != null) {
                        quaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
