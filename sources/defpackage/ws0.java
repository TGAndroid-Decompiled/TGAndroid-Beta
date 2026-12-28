package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class ws0 extends kp4 {
    public final byte b0 = 0;
    public final Object c0;
    public final FrameLayout d0;

    public ws0(bt0 bt0Var, Context context) {
        super(context, null);
        this.d0 = bt0Var;
        this.c0 = new Paint();
    }

    @Override
    public final int getColumnsCount() {
        byte b = this.b0;
        FrameLayout frameLayout = this.d0;
        switch (b) {
            case 0:
                return ((bt0) frameLayout).b;
            default:
                return ((uqa) frameLayout).f1[uqa.n0(((ooa) this.c0).y) ? 1 : 0];
        }
    }

    @Override
    public final int getViewType() {
        switch (this.b0) {
            case 0:
                setIsSingleCell(false);
                return 27;
            default:
                setIsSingleCell(false);
                int i = ((ooa) this.c0).y;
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
                            if (((uqa) this.d0).z0.getTabsCount() == 1) {
                                setIsSingleCell(true);
                            }
                        } else if (uqa.n0(i)) {
                            return 27;
                        }
                        return 1;
                    }
                }
                return 6;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.b0;
        FrameLayout frameLayout = this.d0;
        switch (b) {
            case 0:
                Paint paint = (Paint) this.c0;
                paint.setColor(aje.u0(aje.X5, ((bt0) frameLayout).J.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
                super.onDraw(canvas);
                return;
            default:
                uqa uqaVar = (uqa) frameLayout;
                Paint paint2 = uqaVar.K0;
                paint2.setColor(uqaVar.e0(aje.X5));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
                super.onDraw(canvas);
                return;
        }
    }

    public ws0(uqa uqaVar, Context context, wie wieVar, ooa ooaVar) {
        super(context, wieVar);
        this.d0 = uqaVar;
        this.c0 = ooaVar;
    }
}
