package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class y9b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final z9b e;

    public y9b(z9b z9bVar, int i, int i2, int i3, int i4) {
        this.e = z9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = so2.f(1.0f, this.a, this.b);
        z9b z9bVar = this.e;
        z9bVar.r = f;
        z9bVar.s = so2.f(1.0f, this.c, this.d);
        z9bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{z9bVar.r, z9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        z9bVar.invalidate();
    }
}
