package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
public final class ws0 extends lp4 {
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
                return ((nsa) frameLayout).f1[nsa.n0(((hqa) this.c0).y) ? 1 : 0];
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
                int i = ((hqa) this.c0).y;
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
                            if (((nsa) this.d0).z0.getTabsCount() == 1) {
                                setIsSingleCell(true);
                            }
                        } else if (nsa.n0(i)) {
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
                paint.setColor(yle.u0(yle.X5, ((bt0) frameLayout).J.c));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
                super.onDraw(canvas);
                return;
            default:
                nsa nsaVar = (nsa) frameLayout;
                Paint paint2 = nsaVar.K0;
                paint2.setColor(nsaVar.e0(yle.X5));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
                super.onDraw(canvas);
                return;
        }
    }

    public ws0(nsa nsaVar, Context context, ule uleVar, hqa hqaVar) {
        super(context, uleVar);
        this.d0 = nsaVar;
        this.c0 = hqaVar;
    }
}
