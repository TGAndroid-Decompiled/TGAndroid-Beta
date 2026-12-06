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
public class PollVotesAlert$UserCell extends LinearLayout implements kvb {
    public ArrayList E;
    public final rp8 F;
    public final gf0 a;
    public final tta b;
    public final TextView c;
    public final TextView d;
    public final uc0 e;
    public final r9b f;
    public TLRPC.User h;
    public TLRPC.Chat n;
    public CharSequence r;
    public boolean s;
    public int w;
    public boolean x;
    public float y;

    public PollVotesAlert$UserCell(rp8 rp8Var, Context context) {
        super(context);
        this.F = rp8Var;
        this.y = 1.0f;
        setOrientation(0);
        setLayoutDirection(3);
        setWillNotDraw(false);
        setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(18.0f));
        addView(gf0Var, n0f.t(34, 34, 16, 0, 0, 11, 0));
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        int i = svb.j5;
        qwb.W(ttaVar, i, null);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(16);
        ttaVar.setGravity((fg6.a0 ? 5 : 3) | 16);
        addView(ttaVar, n0f.q(0, 24, 1.0f, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        qwb.X(textView, svb.r5, null);
        textView.setTextSize(1, 13.0f);
        addView(textView, n0f.q(-2, -2, 0.0f, 21, 4, 0, 2, 0));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        qwb.X(textView2, i, null);
        textView2.setTextSize(1, 13.0f);
        addView(textView2, n0f.q(-2, -2, 0.0f, 21, 2, 0, 4, 0));
        this.f = new r9b(20, ttaVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z9));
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
        rp8 rp8Var = this.F;
        RectF rectF = rp8Var.C1;
        Paint paint = rp8Var.w1;
        float f = 0.0f;
        if (this.x || this.y != 0.0f) {
            paint.setAlpha((int) (this.y * 255.0f));
            gf0 gf0Var = this.a;
            canvas.drawCircle((gf0Var.getMeasuredWidth() / 2) + gf0Var.getLeft(), (gf0Var.getMeasuredHeight() / 2) + gf0Var.getTop(), gf0Var.getMeasuredWidth() / 2, paint);
            if (this.w % 2 == 0) {
                M = ul.M(65.0f);
                M2 = ul.M(48.0f);
            } else {
                M = ul.M(65.0f);
                M2 = ul.M(60.0f);
            }
            if (fg6.a0) {
                M = (getMeasuredWidth() - M) - M2;
            }
            rectF.set(M, measuredHeight - ul.M(4.0f), M + M2, ul.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
            if (this.w % 2 == 0) {
                M3 = ul.M(119.0f);
                M4 = ul.M(60.0f);
            } else {
                M3 = ul.M(131.0f);
                M4 = ul.M(80.0f);
            }
            if (fg6.a0) {
                M3 = (getMeasuredWidth() - M3) - M4;
            }
            rectF.set(M3, measuredHeight - ul.M(4.0f), M3 + M4, ul.M(4.0f) + measuredHeight);
            canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
        }
        if (this.s) {
            if (!fg6.a0) {
                f = ul.M(64.0f);
            }
            float f2 = f;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f) + (this.s ? 1 : 0), 1073741824));
    }

    public void setPlaceholderAlpha(float f) {
        this.y = f;
        invalidate();
    }

    @Override
    public final void updateColors() {
        boolean z;
        r9b r9bVar = this.f;
        if (r9bVar != null) {
            try {
                hm hmVar = r9bVar.a;
                if (hmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && hmVar.G != null) {
                    int i = svb.z9;
                    rp8 rp8Var = this.F;
                    in inVar = rp8.H1;
                    hmVar.k(Integer.valueOf(svb.w0(i, rp8Var.H0)));
                    tta ttaVar = this.b;
                    if (ttaVar != null) {
                        ttaVar.invalidate();
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
