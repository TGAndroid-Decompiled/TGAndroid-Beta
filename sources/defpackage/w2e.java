package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class w2e implements e6, wp7, n22, s78, fo9 {
    public final u3e a;

    public w2e(u3e u3eVar) {
        this.a = u3eVar;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        int i = w9fVar.a.f(519).d;
        u3e u3eVar = this.a;
        u3eVar.k1 = i;
        q3e q3eVar = u3eVar.v0;
        if (q3eVar != null) {
            q3eVar.setPadding(0, 0, 0, i);
        }
        y1e y1eVar = u3eVar.n;
        if (y1eVar != null) {
            ((TextView) y1eVar.d).setTranslationY((-u3eVar.k1) - u3eVar.j1);
        }
        u3eVar.h.setTranslationY(((-u3eVar.b1) - u3eVar.k1) - u3eVar.j1);
        u3eVar.K0();
        return w9f.b;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.S0(tL_error);
    }

    @Override
    public final boolean mo9d(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override
    public final void f(boolean z, boolean z2) {
        u3e u3eVar = this.a;
        u3eVar.Y0.j(u3eVar.V0.b(), z, z2);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (pxa.f()) {
            u3e u3eVar = this.a;
            if (u3eVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                u3eVar.m1.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(178);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j(float f) {
    }
}
