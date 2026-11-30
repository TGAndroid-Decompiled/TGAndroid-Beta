package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
public final class x4c extends ShapeDrawable.ShaderFactory {
    public final nm5 a;

    public x4c(nm5 nm5Var) {
        this.a = nm5Var;
    }

    @Override
    public final Shader resize(int i, int i2) {
        nm5 nm5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, nm5Var.a, nm5Var.b, Shader.TileMode.CLAMP);
    }
}
