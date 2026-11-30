package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class z4b {
    public final tl4 a;
    public v66 b;
    public final int c;
    public final a5b d;

    public z4b(a5b a5bVar, int i) {
        this.d = a5bVar;
        this.c = i;
        ?? view = new View(a5bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = hl.M(35.0f);
        view.y = hl.M(22.0f);
        view.E = hl.M(8.0f);
        view.F = hl.M(3.5f);
        view.G = new RectF();
        view.H = 0.0f;
        textPaint.setTextSize(hl.M(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(hl.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(hl.M(2.0f));
        this.a = view;
        view.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        a5bVar.h.addView(view);
        a5bVar.n.add(this);
    }
}
