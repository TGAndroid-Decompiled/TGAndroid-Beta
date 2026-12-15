package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class wx0 extends v32 {
    public final byte d0;
    public final Object e0;

    public wx0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((fy0) this.e0).H) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.d0) {
            case 0:
                super.setTranslationY(f);
                fy0 fy0Var = (fy0) this.e0;
                hr0 hr0Var = fy0Var.o0;
                if (hr0Var != null) {
                    hr0Var.setTranslationY(bm.M(24.0f) + f);
                }
                FrameLayout frameLayout = fy0Var.r0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - bm.M(24.0f);
                    int M = bm.M(70.0f) + fy0Var.n.top;
                    frameLayout.setTranslationY(fy0Var.x.getTranslationY() + bm.X1(fy0Var.h0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
