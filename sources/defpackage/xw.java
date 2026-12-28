package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.l;
public final class xw extends View {
    public final yw a;

    public xw(yw ywVar, Activity activity) {
        super(activity);
        this.a = ywVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        yw ywVar = this.a;
        if (ywVar.e == null) {
            return;
        }
        int b = ywVar.c.b();
        int M2 = nm.M(4.0f) + g59.x(6.0f, b - 1, nm.M(7.0f) * b);
        float f = ywVar.x + ywVar.w;
        if (M2 < getMeasuredWidth()) {
            M = (getMeasuredWidth() - M2) / 2.0f;
        } else {
            int M3 = nm.M(13.0f);
            int measuredWidth = ((getMeasuredWidth() - nm.M(8.0f)) / 2) / M3;
            M = nm.M(4.0f) - (Utilities.i(f - measuredWidth, Math.max(0, (b - (measuredWidth << 1)) - 1), 0.0f) * M3);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        for (int i = 0; i < ywVar.e.items.size(); i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            float M4 = (nm.M(1.0f) * max) + nm.M(2.0f);
            l.G1.setAlpha((int) ((max * 95.0f) + 160.0f));
            canvas.drawCircle(nm.M(4.0f) + M + (nm.M(13.0f) * i), getMeasuredHeight() / 2.0f, M4, l.G1);
        }
        canvas.restore();
    }
}
