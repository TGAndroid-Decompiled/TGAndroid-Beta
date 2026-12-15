package defpackage;

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yy1 extends jq0 {
    public boolean s;
    public final ChatActivityEnterView w;

    public yy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new p99((byte) 3);
        cv cvVar = new cv((byte) 1, context, this);
        this.c = cvVar;
        cvVar.setOverScrollMode(2);
        cvVar.setClipToPadding(false);
        cvVar.setClipToOutline(true);
        cvVar.k(new y(this, (byte) 7));
        addView(cvVar);
        paint.setColor(eyb.v0(null, eyb.rj, false));
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.updateColors();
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
