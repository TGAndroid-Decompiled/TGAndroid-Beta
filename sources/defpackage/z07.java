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
public final class z07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final f17 c;

    public z07(f17 f17Var, HashMap hashMap, HashMap hashMap2) {
        this.c = f17Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        z28 z28Var;
        int i;
        m27 m27Var;
        f17 f17Var = this.c;
        f17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = f17Var.Y;
        if (hashSet != null && f17Var.Z != null) {
            int size = hashSet.size() - f17Var.Z.size();
            boolean z = true;
            v07 v07Var = new v07(f17Var, (byte) 1);
            int firstVisiblePosition = f17Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = f17Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = f17Var.V.getChildAt(i2);
                m27 m27Var2 = (m27) f17Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(m27Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (f17Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = f17Var.Y;
                if (hashSet2 != null && hashSet2.contains(m27Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    m27Var = m27Var2;
                    alphaAnimation.setDuration(f17Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    m27Var = m27Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(f17Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(f17Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(v07Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                m27 m27Var3 = m27Var;
                hashMap.remove(m27Var3);
                hashMap2.remove(m27Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                m27 m27Var4 = (m27) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(m27Var4);
                if (f17Var.Z.contains(m27Var4)) {
                    z28Var = new z28(bitmapDrawable, rect2);
                    z28Var.h = 0.0f;
                    z28Var.e = f17Var.A0;
                    z28Var.d = f17Var.B0;
                } else {
                    z28 z28Var2 = new z28(bitmapDrawable, rect2);
                    z28Var2.g = f17Var.f0 * size;
                    z28Var2.e = f17Var.y0;
                    z28Var2.d = f17Var.B0;
                    z28Var2.l = new xt4(f17Var, m27Var4, false, (byte) 8);
                    f17Var.a0.add(m27Var4);
                    z28Var = z28Var2;
                }
                f17Var.V.a.add(z28Var);
            }
        }
    }
}
