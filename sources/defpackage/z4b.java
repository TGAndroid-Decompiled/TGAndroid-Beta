package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class z4b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final a5b e;

    public z4b(a5b a5bVar, int i, int i2, int i3, int i4) {
        this.e = a5bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = yn2.f(1.0f, this.a, this.b);
        a5b a5bVar = this.e;
        a5bVar.r = f;
        a5bVar.s = yn2.f(1.0f, this.c, this.d);
        a5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{a5bVar.r, a5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        a5bVar.invalidate();
    }
}
