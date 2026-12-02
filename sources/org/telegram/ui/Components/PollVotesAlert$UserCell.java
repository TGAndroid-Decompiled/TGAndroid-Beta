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
public class PollVotesAlert$UserCell extends LinearLayout implements ptb {
    public ArrayList E;
    public final bo8 F;
    public final af0 a;
    public final ura b;
    public final TextView c;
    public final TextView d;
    public final oc0 e;
    public final v7b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(bo8 bo8Var, Context context) {
        super(context);
        this.F = bo8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        this.e = new oc0((stb) null);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(18.0f));
        addView(af0Var, tye.t(34, 34, 16, 0, 0, 11, 0));
        ura uraVar = new ura(context);
        this.b = uraVar;
        int i = xtb.j5;
        vub.W(uraVar, i, null);
        uraVar.setTypeface(ol.o());
        uraVar.setTextSize(16);
        uraVar.setGravity((pf6.a0 ? 5 : 3) | 16);
        addView(uraVar, tye.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        vub.X(textView, xtb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, tye.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        vub.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, tye.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new v7b(20, uraVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z9));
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
        bo8 bo8Var = this.F;
        RectF rectF = bo8Var.C1;
        Paint paint = bo8Var.w1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            af0 af0Var = this.a;
            canvas.drawCircle((af0Var.getMeasuredWidth() / 2) + af0Var.getLeft(), (af0Var.getMeasuredHeight() / 2) + af0Var.getTop(), af0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = ol.M(65.0f);
                M2 = ol.M(48.0f);
            } else {
                M = ol.M(65.0f);
                M2 = ol.M(60.0f);
            }
            if (pf6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - ol.M(4.0f), M + M2, ol.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = ol.M(119.0f);
                M4 = ol.M(60.0f);
            } else {
                M3 = ol.M(131.0f);
                M4 = ol.M(80.0f);
            }
            if (pf6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - ol.M(4.0f), M3 + M4, ol.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
        }
        if (this.s) {
            if (!pf6.a0) {
                f = ol.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (pf6.a0) {
                i = ol.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, xtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        v7b v7bVar = this.f;
        if (v7bVar != null) {
            try {
                bm bmVar = v7bVar.a;
                if (bmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && bmVar.G != null) {
                    int i = xtb.z9;
                    bo8 bo8Var = this.F;
                    cn cnVar = bo8.H1;
                    bmVar.k(Integer.valueOf(xtb.v0(i, bo8Var.H0)));
                    ura uraVar = this.b;
                    if (uraVar != null) {
                        uraVar.invalidate();
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
