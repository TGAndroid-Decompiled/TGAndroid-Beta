package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class wjb {
    public final mt4 a;
    public sh6 b;
    public final int c;
    public final xjb d;

    public wjb(xjb xjbVar, int i) {
        this.d = xjbVar;
        this.c = i;
        ?? view = new View(xjbVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = cn.M(35.0f);
        view.y = cn.M(22.0f);
        view.H = cn.M(8.0f);
        view.I = cn.M(3.5f);
        view.J = new RectF();
        view.K = 0.0f;
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(cn.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(cn.M(2.0f));
        this.a = view;
        view.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        xjbVar.h.addView(view);
        xjbVar.n.add(this);
    }
}
