package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class xj9 extends View implements tue {
    public final wue a;
    public final Paint b;
    public hm0 c;

    public xj9(Context context, wue wueVar) {
        super(context);
        this.b = new Paint();
        this.a = wueVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ol));
    }

    public hm0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, pm.M(6.0f), getMeasuredWidth(), pm.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(ave.u0(ave.ol, this.a));
    }
}
