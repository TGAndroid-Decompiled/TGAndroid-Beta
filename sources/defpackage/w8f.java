package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class w8f extends ShapeDrawable.ShaderFactory {
    public final xo5 a;

    public w8f(xo5 xo5Var) {
        this.a = xo5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        xo5 xo5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, xo5Var.a, xo5Var.b, Shader.TileMode.CLAMP);
    }
}
