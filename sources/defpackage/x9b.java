package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class x9b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final y9b e;

    public x9b(y9b y9bVar, int i, int i2, int i3, int i4) {
        this.e = y9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        y9b y9bVar = this.e;
        y9bVar.r = f;
        y9bVar.s = hp2.f(1.0f, this.c, this.d);
        y9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{y9bVar.r, y9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        y9bVar.invalidate();
    }
}
