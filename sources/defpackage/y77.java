package defpackage;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
public final class y77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final e87 c;

    public y77(e87 e87Var, HashMap hashMap, HashMap hashMap2) {
        this.c = e87Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        ya8 ya8Var;
        int i;
        l97 l97Var;
        e87 e87Var = this.c;
        e87Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = e87Var.b0;
        if (hashSet != null && e87Var.c0 != null) {
            int size = hashSet.size() - e87Var.c0.size();
            boolean z = true;
            u77 u77Var = new u77(e87Var, (byte) 1);
            int firstVisiblePosition = e87Var.Y.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = e87Var.Y.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = e87Var.Y.getChildAt(i2);
                l97 l97Var2 = (l97) e87Var.Z.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(l97Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (e87Var.i0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = e87Var.b0;
                if (hashSet2 != null && hashSet2.contains(l97Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    l97Var = l97Var2;
                    alphaAnimation.setDuration(e87Var.C0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    l97Var = l97Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(e87Var.B0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(e87Var.E0);
                if (!z2) {
                    animationSet.setAnimationListener(u77Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                l97 l97Var3 = l97Var;
                hashMap.remove(l97Var3);
                hashMap2.remove(l97Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                l97 l97Var4 = (l97) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(l97Var4);
                if (e87Var.c0.contains(l97Var4)) {
                    ya8Var = new ya8(bitmapDrawable, rect2);
                    ya8Var.h = 0.0f;
                    ya8Var.e = e87Var.D0;
                    ya8Var.d = e87Var.E0;
                } else {
                    ya8 ya8Var2 = new ya8(bitmapDrawable, rect2);
                    ya8Var2.g = e87Var.i0 * size;
                    ya8Var2.e = e87Var.B0;
                    ya8Var2.d = e87Var.E0;
                    ya8Var2.l = new ti4(e87Var, l97Var4, false, (byte) 12);
                    e87Var.d0.add(l97Var4);
                    ya8Var = ya8Var2;
                }
                e87Var.Y.a.add(ya8Var);
            }
        }
    }
}
