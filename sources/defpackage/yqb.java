package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class yqb extends TextView {
    public final zqb a;
    public boolean b;
    public boolean c;

    public yqb(zqb zqbVar, String str) {
        super(zqbVar.getContext());
        this.a = zqbVar;
        nvb nvbVar = zqbVar.a;
        setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        qwb.X(this, svb.G6, nvbVar);
        setTypeface(ul.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        zqb zqbVar = this.a;
        if (!z && !this.c) {
            float f2 = zqbVar.h;
            float f3 = zqbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, zqbVar.d);
            float f4 = zqbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, zqbVar.e);
        } else {
            canvas2 = canvas;
            float M = ul.M(10.0f);
            float[] fArr = zqbVar.c;
            float f5 = zqbVar.h;
            if (this.b) {
                f = M;
            } else {
                f = 0.0f;
            }
            int i = 1;
            fArr[1] = f;
            fArr[0] = f;
            fArr[3] = 0.0f;
            fArr[2] = 0.0f;
            fArr[5] = 0.0f;
            fArr[4] = 0.0f;
            if (!this.c) {
                M = 0.0f;
            }
            fArr[7] = M;
            fArr[6] = M;
            zqb.a(zqbVar).rewind();
            RectF rectF = ul.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            zqb.a(zqbVar).addRoundRect(rectF, zqbVar.c, Path.Direction.CW);
            canvas2.drawPath(zqb.a(zqbVar), zqbVar.d);
            canvas2.drawPath(zqb.a(zqbVar), zqbVar.e);
        }
        super.onDraw(canvas2);
    }
}
