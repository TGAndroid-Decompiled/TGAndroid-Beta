package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class x99 extends FrameLayout implements tue {
    public final wf0 a;
    public final rw b;
    public final Paint c;
    public iqb d;
    public final nd0 e;

    public x99(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new nd0((wue) null);
        wf0 wf0Var = new wf0(getContext());
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(30.0f));
        rw rwVar = new rw(context);
        Paint paint2 = new Paint(1);
        rwVar.b = paint2;
        rwVar.c = rwVar.getContext().getDrawable(2131231945);
        int i = ave.b5;
        paint2.setColor(ave.v0(null, i, false));
        this.b = rwVar;
        rwVar.setAlpha(0.0f);
        addView(wf0Var, g2i.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(rwVar, g2i.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(ave.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - pm.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(ave.v0(null, ave.b5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
