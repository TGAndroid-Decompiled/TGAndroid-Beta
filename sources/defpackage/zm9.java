package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class zm9 extends FrameLayout implements e8c {
    public final yg0 a;
    public final jx b;
    public final Paint c;
    public TLRPC.Chat d;
    public final le0 e;

    public zm9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new le0((h8c) null);
        yg0 yg0Var = new yg0(getContext());
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(30.0f));
        jx jxVar = new jx(context);
        Paint paint2 = new Paint(1);
        jxVar.b = paint2;
        jxVar.c = jxVar.getContext().getDrawable(2131231945);
        int i = l8c.b5;
        paint2.setColor(l8c.v0(null, i, false));
        this.b = jxVar;
        jxVar.setAlpha(0.0f);
        addView(yg0Var, mgf.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(jxVar, mgf.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(l8c.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - cn.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(l8c.v0(null, l8c.b5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
