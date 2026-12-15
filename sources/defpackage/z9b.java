package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class z9b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final aab e;

    public z9b(aab aabVar, int i, int i2, int i3, int i4) {
        this.e = aabVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        aab aabVar = this.e;
        aabVar.r = f;
        aabVar.s = hp2.f(1.0f, this.c, this.d);
        aabVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{aabVar.r, aabVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        aabVar.invalidate();
    }
}
