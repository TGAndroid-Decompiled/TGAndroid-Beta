package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class zw0 extends d32 {
    public final byte d0;
    public final Object e0;

    public zw0(byte b, Context context, Object obj) {
        super(context);
        this.d0 = b;
        this.e0 = obj;
    }

    @Override
    public final void onMeasure(int r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw0.onMeasure(int, int):void");
    }

    @Override
    public final void requestLayout() {
        switch (this.d0) {
            case 0:
                if (!((ix0) this.e0).H) {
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
                ix0 ix0Var = (ix0) this.e0;
                jq0 jq0Var = ix0Var.o0;
                if (jq0Var != null) {
                    jq0Var.setTranslationY(gl.M(24.0f) + f);
                }
                FrameLayout frameLayout = ix0Var.r0;
                if (frameLayout != null) {
                    int currentActionBarHeight = a.getCurrentActionBarHeight() - gl.M(24.0f);
                    int M = gl.M(70.0f) + ix0Var.n.top;
                    frameLayout.setTranslationY(ix0Var.x.getTranslationY() + gl.V1(ix0Var.h0, currentActionBarHeight, M));
                    return;
                }
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
