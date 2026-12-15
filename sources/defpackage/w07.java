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
public final class w07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final c17 c;

    public w07(c17 c17Var, HashMap hashMap, HashMap hashMap2) {
        this.c = c17Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        v28 v28Var;
        int i;
        j27 j27Var;
        c17 c17Var = this.c;
        c17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = c17Var.Y;
        if (hashSet != null && c17Var.Z != null) {
            int size = hashSet.size() - c17Var.Z.size();
            boolean z = true;
            s07 s07Var = new s07(c17Var, (byte) 1);
            int firstVisiblePosition = c17Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = c17Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = c17Var.V.getChildAt(i2);
                j27 j27Var2 = (j27) c17Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(j27Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (c17Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = c17Var.Y;
                if (hashSet2 != null && hashSet2.contains(j27Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    j27Var = j27Var2;
                    alphaAnimation.setDuration(c17Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    j27Var = j27Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(c17Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(c17Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(s07Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                j27 j27Var3 = j27Var;
                hashMap.remove(j27Var3);
                hashMap2.remove(j27Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                j27 j27Var4 = (j27) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(j27Var4);
                if (c17Var.Z.contains(j27Var4)) {
                    v28Var = new v28(bitmapDrawable, rect2);
                    v28Var.h = 0.0f;
                    v28Var.e = c17Var.A0;
                    v28Var.d = c17Var.B0;
                } else {
                    v28 v28Var2 = new v28(bitmapDrawable, rect2);
                    v28Var2.g = c17Var.f0 * size;
                    v28Var2.e = c17Var.y0;
                    v28Var2.d = c17Var.B0;
                    v28Var2.l = new vt4(c17Var, j27Var4, false, (byte) 8);
                    c17Var.a0.add(j27Var4);
                    v28Var = v28Var2;
                }
                c17Var.V.a.add(v28Var);
            }
        }
    }
}
