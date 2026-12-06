package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xy1 extends dq0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public xy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new n79((byte) 3);
        xu xuVar = new xu((byte) 1, context, this);
        this.c = xuVar;
        xuVar.setOverScrollMode(2);
        xuVar.setClipToPadding(false);
        xuVar.setClipToOutline(true);
        xuVar.j(new y(this, (byte) 7));
        addView(xuVar);
        paint.setColor(svb.x0(null, svb.xj, false));
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        invalidate();
        setClipChildren(false);
        this.s = false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.s) {
            this.s = true;
            this.w.s2();
        }
    }
}
