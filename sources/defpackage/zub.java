package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zub extends AnimatorListenerAdapter {
    public final byte a;
    public final bvb b;

    public zub(bvb bvbVar, byte b) {
        this.a = b;
        this.b = bvbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bvb bvbVar = this.b;
        switch (b) {
            case 0:
                nvb nvbVar = bvbVar.m0;
                nvbVar.b0 = 0.0f;
                nvbVar.V();
                return;
            default:
                nvb nvbVar2 = bvbVar.m0;
                nvbVar2.a0 = 0.0f;
                nvbVar2.d0 = 0.0f;
                nvbVar2.V();
                return;
        }
    }
}
