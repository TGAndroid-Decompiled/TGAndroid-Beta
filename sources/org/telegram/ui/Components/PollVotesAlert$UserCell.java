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
public class PollVotesAlert$UserCell extends LinearLayout implements tqb {
    public ArrayList E;
    public final gl8 F;
    public final df0 a;
    public final yoa b;
    public final TextView c;
    public final TextView d;
    public final rc0 e;
    public final w4b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(gl8 gl8Var, Context context) {
        super(context);
        this.F = gl8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        this.e = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(18.0f));
        addView(df0Var, dve.t(34, 34, 16, 0, 0, 11, 0));
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        int i = brb.j5;
        asb.W(yoaVar, i, null);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        yoaVar.setGravity((nd6.a0 ? 5 : 3) | 16);
        addView(yoaVar, dve.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        asb.X(textView, brb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, dve.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        asb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, dve.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new w4b(20, yoaVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z9));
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
        int L;
        int L2;
        int L3;
        int L4;
        int i;
        gl8 gl8Var = this.F;
        RectF rectF = gl8Var.G1;
        Paint paint = gl8Var.A1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            df0 df0Var = this.a;
            canvas.drawCircle((df0Var.getMeasuredWidth() / 2) + df0Var.getLeft(), (df0Var.getMeasuredHeight() / 2) + df0Var.getTop(), df0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                L = hm.L(65.0f);
                L2 = hm.L(48.0f);
            } else {
                L = hm.L(65.0f);
                L2 = hm.L(60.0f);
            }
            if (nd6.a0) {
                L = (getMeasuredWidth() - L) - L2;
            }
            rectF.set(L, measuredHeight - hm.L(4.0f), L + L2, hm.L(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint);
            if (this.w % 2 == 0) {
                L3 = hm.L(119.0f);
                L4 = hm.L(60.0f);
            } else {
                L3 = hm.L(131.0f);
                L4 = hm.L(80.0f);
            }
            if (nd6.a0) {
                L3 = (getMeasuredWidth() - L3) - L4;
            }
            rectF.set(L3, measuredHeight - hm.L(4.0f), L3 + L4, hm.L(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint);
        }
        if (this.s) {
            if (!nd6.a0) {
                f = hm.L(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        w4b w4bVar = this.f;
        if (w4bVar != null) {
            try {
                um umVar = w4bVar.a;
                if (umVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && umVar.G != null) {
                    int i = brb.z9;
                    gl8 gl8Var = this.F;
                    qn qnVar = gl8.L1;
                    umVar.k(Integer.valueOf(brb.v0(i, gl8Var.J0)));
                    yoa yoaVar = this.b;
                    if (yoaVar != null) {
                        yoaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
