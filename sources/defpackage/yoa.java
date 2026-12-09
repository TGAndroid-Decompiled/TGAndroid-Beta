package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class yoa extends bo4 {
    public final loa V;
    public final kra W;

    public yoa(kra kraVar, Context context, iwb iwbVar, loa loaVar) {
        super(context, iwbVar);
        this.W = kraVar;
        this.V = loaVar;
    }

    @Override
    public final int getColumnsCount() {
        return this.W.p1[kra.m0(this.V.F) ? 1 : 0];
    }

    @Override
    public final int getViewType() {
        setIsSingleCell(false);
        int i = this.V.F;
        if (i == 0 || i == 5) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i != 2 && i != 4) {
            if (i == 3) {
                return 5;
            }
            if (i != 7) {
                if (i == 6) {
                    if (this.W.L0.getTabsCount() == 1) {
                        setIsSingleCell(true);
                        return 1;
                    }
                } else if (kra.m0(i)) {
                    return 27;
                }
                return 1;
            }
        }
        return 6;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        kra kraVar = this.W;
        Paint paint = kraVar.W0;
        if (kraVar.e2 == null) {
            paint.setColor(kraVar.e0(nwb.d6));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }
}
