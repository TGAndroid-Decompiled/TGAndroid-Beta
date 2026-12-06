package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class wm9 extends bm9 implements kvb, stb {
    public final nvb n;
    public final Paint r;
    public final Paint s;
    public no9 w;
    public boolean x;

    public wm9(Context context, nvb nvbVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = nvbVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.kl));
        hashSet.add(Integer.valueOf(svb.lg));
    }

    @Override
    public final void e(int i) {
        invalidate();
    }

    public final int g() {
        int i;
        int measuredWidth = getMeasuredWidth();
        if (this.x) {
            i = this.c;
        } else {
            i = 0;
        }
        return measuredWidth - i;
    }

    public ql0 getRow() {
        return this.a;
    }

    @Override
    public final void j(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        arrayList.add(m6f.a((i + g) - ul.M(12.0f), 0, ul.M(12.0f) + (g() - g), ul.M(12.0f)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        ttb textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int g = (g() - i) / 4;
        int i2 = i + g;
        int g2 = g() - g;
        no9 no9Var = this.w;
        if (no9Var != null && (textSelectionHelper = no9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S >= textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - ul.M(12.0f), 0.0f, ul.M(12.0f) + g2, ul.M(12.0f), ul.M(6.0f), ul.M(6.0f), this.s);
                float M = (ul.M(12.0f) - ul.M(1.0f)) / 2.0f;
                RectF rectF = ul.P;
                rectF.set(i2, M, g2, ul.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, ul.M(0.5f), ul.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (ul.M(12.0f) - ul.M(1.0f)) / 2.0f;
        RectF rectF2 = ul.P;
        rectF2.set(i2, M2, g2, ul.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, ul.M(0.5f), ul.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = svb.kl;
        nvb nvbVar = this.n;
        this.r.setColor(svb.w0(i, nvbVar));
        this.s.setColor(svb.w0(svb.lg, nvbVar));
    }
}
