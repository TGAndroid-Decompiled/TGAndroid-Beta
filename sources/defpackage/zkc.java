package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class zkc extends ShapeDrawable.ShaderFactory {
    public final tw5 a;

    public zkc(tw5 tw5Var) {
        this.a = tw5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        tw5 tw5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, tw5Var.a, tw5Var.b, Shader.TileMode.CLAMP);
    }
}
