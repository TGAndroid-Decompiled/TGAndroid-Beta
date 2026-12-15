package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class w9b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final x9b e;

    public w9b(x9b x9bVar, int i, int i2, int i3, int i4) {
        this.e = x9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        x9b x9bVar = this.e;
        x9bVar.r = f;
        x9bVar.s = hp2.f(1.0f, this.c, this.d);
        x9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{x9bVar.r, x9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        x9bVar.invalidate();
    }
}
