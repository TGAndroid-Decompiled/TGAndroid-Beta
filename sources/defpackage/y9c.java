package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class y9c extends ShapeDrawable.ShaderFactory {
    public final yp5 a;

    public y9c(yp5 yp5Var) {
        this.a = yp5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        yp5 yp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, yp5Var.a, yp5Var.b, Shader.TileMode.CLAMP);
    }
}
