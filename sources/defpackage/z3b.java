package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
public final class z3b {
    public final wl4 a;
    public m66 b;
    public final int c;
    public final a4b d;

    public z3b(a4b a4bVar, int i) {
        this.d = a4bVar;
        this.c = i;
        ?? view = new View(a4bVar.getContext());
        view.c = true;
        TextPaint textPaint = new TextPaint(1);
        view.e = textPaint;
        view.f = new Paint(1);
        Paint paint = new Paint(1);
        view.h = paint;
        Paint paint2 = new Paint(1);
        view.n = paint2;
        view.x = hm.L(35.0f);
        view.y = hm.L(22.0f);
        view.E = hm.L(8.0f);
        view.F = hm.L(3.5f);
        view.G = new RectF();
        view.H = 0.0f;
        textPaint.setTextSize(hm.L(14.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        paint.setStrokeWidth(hm.N(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(hm.L(2.0f));
        this.a = view;
        view.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        a4bVar.h.addView(view);
        a4bVar.n.add(this);
    }
}
