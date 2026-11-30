package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class wlb extends TextView {
    public final xlb a;
    public boolean b;
    public boolean c;

    public wlb(xlb xlbVar, String str) {
        super(xlbVar.getContext());
        this.a = xlbVar;
        kqb kqbVar = xlbVar.a;
        setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        nrb.X(this, pqb.G6, kqbVar);
        setTypeface(gl.o());
        setTextSize(1, 14.0f);
        setText(str);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        boolean z = this.b;
        xlb xlbVar = this.a;
        if (!z && !this.c) {
            float f2 = xlbVar.h;
            float f3 = xlbVar.h;
            canvas2 = canvas;
            canvas2.drawRect(f2, f2, getWidth() + f3, getHeight() + f3, xlbVar.d);
            float f4 = xlbVar.h;
            canvas2.drawRect(f4, f4, getWidth() + f3, getHeight() + f3, xlbVar.e);
        } else {
            canvas2 = canvas;
            float M = gl.M(10.0f);
            float[] fArr = xlbVar.c;
            float f5 = xlbVar.h;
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
            xlb.a(xlbVar).rewind();
            RectF rectF = gl.P;
            float width = getWidth() + f5;
            float height = getHeight();
            if (this.c) {
                i = -1;
            }
            rectF.set(f5, f5, width, (i * f5) + height);
            xlb.a(xlbVar).addRoundRect(rectF, xlbVar.c, Path.Direction.CW);
            canvas2.drawPath(xlb.a(xlbVar), xlbVar.d);
            canvas2.drawPath(xlb.a(xlbVar), xlbVar.e);
        }
        super.onDraw(canvas2);
    }
}
