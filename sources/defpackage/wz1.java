package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wz1 extends zq0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public wz1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new mg9((byte) 3);
        ev evVar = new ev((byte) 1, context, this);
        this.c = evVar;
        evVar.setOverScrollMode(2);
        evVar.setClipToPadding(false);
        evVar.setClipToOutline(true);
        evVar.l(new x(this, (byte) 7));
        addView(evVar);
        paint.setColor(j6c.v0(null, j6c.rj, false));
        hn0 hn0Var = this.r;
        if (hn0Var != null) {
            hn0Var.updateColors();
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
            float f = ChatActivityEnterView.j9;
            this.w.v2();
        }
    }
}
