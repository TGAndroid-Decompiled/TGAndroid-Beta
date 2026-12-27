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
public class PollVotesAlert$UserCell extends LinearLayout implements hrd {
    public ArrayList H;
    public final sz8 I;
    public final vg0 a;
    public final i5b b;
    public final TextView c;
    public final TextView d;
    public final je0 e;
    public final klb f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(sz8 sz8Var, Context context) {
        super(context);
        this.I = sz8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.e = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        addView(vg0Var, tzg.t(34, 34, 16, 0, 0, 11, 0));
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        int i = ord.d5;
        qsd.W(i5bVar, i, null);
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(16);
        i5bVar.setGravity((qo6.a0 ? 5 : 3) | 16);
        addView(i5bVar, tzg.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        qsd.X(textView, ord.l5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, tzg.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        qsd.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, tzg.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new klb(20, i5bVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t9));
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
        sz8 sz8Var = this.I;
        RectF rectF = sz8Var.F1;
        Paint paint = sz8Var.z1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            vg0 vg0Var = this.a;
            canvas.drawCircle((vg0Var.getMeasuredWidth() / 2) + vg0Var.getLeft(), (vg0Var.getMeasuredHeight() / 2) + vg0Var.getTop(), vg0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = an.M(65.0f);
                M2 = an.M(48.0f);
            } else {
                M = an.M(65.0f);
                M2 = an.M(60.0f);
            }
            if (qo6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - an.M(4.0f), M + M2, an.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = an.M(119.0f);
                M4 = an.M(60.0f);
            } else {
                M3 = an.M(131.0f);
                M4 = an.M(80.0f);
            }
            if (qo6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - an.M(4.0f), M3 + M4, an.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        }
        if (this.s) {
            if (!qo6.a0) {
                f = an.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        klb klbVar = this.f;
        if (klbVar != null) {
            try {
                nn nnVar = klbVar.a;
                if (nnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && nnVar.J != null) {
                    int i = ord.t9;
                    sz8 sz8Var = this.I;
                    po poVar = sz8.K1;
                    nnVar.k(Integer.valueOf(ord.u0(i, sz8Var.K0)));
                    i5b i5bVar = this.b;
                    if (i5bVar != null) {
                        i5bVar.invalidate();
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
