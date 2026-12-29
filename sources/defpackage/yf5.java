package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class yf5 extends bwa {
    public LinearGradient R0;
    public int S0;
    public final Matrix T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public long Z0;
    public final og5 a1;

    public yf5(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a1 = og5Var;
        this.T0 = new Matrix();
        this.U0 = -1.0f;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        int textWidth = getTextWidth();
        if (textWidth != this.S0) {
            float f = textWidth;
            this.Y0 = 1.3f * f;
            float f2 = f * 2.0f;
            int v0 = yle.v0(null, yle.Rh, false);
            int v02 = yle.v0(null, yle.Th, false);
            int i2 = yle.Sh;
            this.R0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{v0, v02, yle.v0(null, i2, false), yle.v0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.R0);
            this.S0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf5.onDraw(android.graphics.Canvas):void");
    }
}
