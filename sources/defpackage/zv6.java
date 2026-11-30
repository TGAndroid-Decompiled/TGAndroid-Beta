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
public final class zv6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final fw6 c;

    public zv6(fw6 fw6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = fw6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        jw7 jw7Var;
        int i;
        nx6 nx6Var;
        fw6 fw6Var = this.c;
        fw6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = fw6Var.Y;
        if (hashSet != null && fw6Var.Z != null) {
            int size = hashSet.size() - fw6Var.Z.size();
            boolean z = true;
            vv6 vv6Var = new vv6(fw6Var, (byte) 1);
            int firstVisiblePosition = fw6Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = fw6Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = fw6Var.V.getChildAt(i2);
                nx6 nx6Var2 = (nx6) fw6Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(nx6Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (fw6Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = fw6Var.Y;
                if (hashSet2 != null && hashSet2.contains(nx6Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    nx6Var = nx6Var2;
                    alphaAnimation.setDuration(fw6Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    nx6Var = nx6Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(fw6Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(fw6Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(vv6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                nx6 nx6Var3 = nx6Var;
                hashMap.remove(nx6Var3);
                hashMap2.remove(nx6Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                nx6 nx6Var4 = (nx6) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(nx6Var4);
                if (fw6Var.Z.contains(nx6Var4)) {
                    jw7Var = new jw7(bitmapDrawable, rect2);
                    jw7Var.h = 0.0f;
                    jw7Var.e = fw6Var.A0;
                    jw7Var.d = fw6Var.B0;
                } else {
                    jw7 jw7Var2 = new jw7(bitmapDrawable, rect2);
                    jw7Var2.g = fw6Var.f0 * size;
                    jw7Var2.e = fw6Var.y0;
                    jw7Var2.d = fw6Var.B0;
                    jw7Var2.l = new rn4(fw6Var, nx6Var4, false, (byte) 10);
                    fw6Var.a0.add(nx6Var4);
                    jw7Var = jw7Var2;
                }
                fw6Var.V.a.add(jw7Var);
            }
        }
    }
}
