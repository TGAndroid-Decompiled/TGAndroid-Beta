package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
public class zq4 extends CharacterStyle implements UpdateAppearance {
    public int a;
    public int b;
    public float c;
    public final rtb d;

    public zq4(int i, rtb rtbVar) {
        this.c = 1.0f;
        this.b = i;
        this.d = rtbVar;
    }

    @Override
    public void updateDrawState(TextPaint textPaint) {
        this.a = wtb.p1(this.c, wtb.v0(this.b, this.d));
        int color = textPaint.getColor();
        int i = this.a;
        if (color != i) {
            textPaint.setColor(i);
        }
    }

    public zq4(int i) {
        this(i, null);
    }
}
