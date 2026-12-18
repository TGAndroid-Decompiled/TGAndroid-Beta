package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class xib {
    public final is4 a;
    public lg6 b;
    public final int c;
    public final yib d;

    public xib(yib yibVar, int i) {
        this.d = yibVar;
        this.c = i;
        ?? view = new View(yibVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = cm.M(35.0f);
        view.y = cm.M(22.0f);
        view.H = cm.M(8.0f);
        view.I = cm.M(3.5f);
        view.J = new RectF();
        view.K = 0.0f;
        textPaint.setTextSize(cm.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(cm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(cm.M(2.0f));
        this.a = view;
        view.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        yibVar.h.addView(view);
        yibVar.n.add(this);
    }
}
