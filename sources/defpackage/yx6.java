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
public final class yx6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final ey6 c;

    public yx6(ey6 ey6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = ey6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        qy7 qy7Var;
        int i;
        mz6 mz6Var;
        ey6 ey6Var = this.c;
        ey6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = ey6Var.Y;
        if (hashSet != null && ey6Var.Z != null) {
            int size = hashSet.size() - ey6Var.Z.size();
            boolean z = true;
            ux6 ux6Var = new ux6(ey6Var, (byte) 1);
            int firstVisiblePosition = ey6Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = ey6Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = ey6Var.V.getChildAt(i2);
                mz6 mz6Var2 = (mz6) ey6Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(mz6Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (ey6Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = ey6Var.Y;
                if (hashSet2 != null && hashSet2.contains(mz6Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    mz6Var = mz6Var2;
                    alphaAnimation.setDuration(ey6Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    mz6Var = mz6Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(ey6Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(ey6Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(ux6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                mz6 mz6Var3 = mz6Var;
                hashMap.remove(mz6Var3);
                hashMap2.remove(mz6Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                mz6 mz6Var4 = (mz6) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(mz6Var4);
                if (ey6Var.Z.contains(mz6Var4)) {
                    qy7Var = new qy7(bitmapDrawable, rect2);
                    qy7Var.h = 0.0f;
                    qy7Var.e = ey6Var.A0;
                    qy7Var.d = ey6Var.B0;
                } else {
                    qy7 qy7Var2 = new qy7(bitmapDrawable, rect2);
                    qy7Var2.g = ey6Var.f0 * size;
                    qy7Var2.e = ey6Var.y0;
                    qy7Var2.d = ey6Var.B0;
                    qy7Var2.l = new zo4(ey6Var, mz6Var4, false, (byte) 9);
                    ey6Var.a0.add(mz6Var4);
                    qy7Var = qy7Var2;
                }
                ey6Var.V.a.add(qy7Var);
            }
        }
    }
}
