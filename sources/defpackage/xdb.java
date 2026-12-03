package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class xdb {
    public final lb8 a;
    public final tm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public xdb(nb8 nb8Var, lb8 lb8Var) {
        float f;
        this.a = lb8Var;
        this.b = new tm(nb8Var, 0L, 360L, j63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(ol.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(ol.M(3.0f), 0.0f, ol.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(of6.M0(2131744120, null), textPaint, ol.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = staticLayout.getLineLeft(0);
        } else {
            f = 0.0f;
        }
        this.e = f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
