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
public final class zx6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final HashMap a;
    public final HashMap b;
    public final fy6 c;

    public zx6(fy6 fy6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = fy6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        ty7 ty7Var;
        int i;
        nz6 nz6Var;
        fy6 fy6Var = this.c;
        fy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = fy6Var.Y;
        if (hashSet != null && fy6Var.Z != null) {
            int size = hashSet.size() - fy6Var.Z.size();
            boolean z = true;
            vx6 vx6Var = new vx6(fy6Var, (byte) 1);
            int firstVisiblePosition = fy6Var.V.getFirstVisiblePosition();
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                int childCount = fy6Var.V.getChildCount();
                hashMap = this.a;
                hashMap2 = this.b;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = fy6Var.V.getChildAt(i2);
                nz6 nz6Var2 = (nz6) fy6Var.W.getItem(firstVisiblePosition + i2);
                Rect rect = (Rect) hashMap.get(nz6Var2);
                int top = childAt.getTop();
                if (rect != null) {
                    i = rect.top;
                } else {
                    i = (fy6Var.f0 * size) + top;
                }
                AnimationSet animationSet = new AnimationSet(z);
                HashSet hashSet2 = fy6Var.Y;
                if (hashSet2 != null && hashSet2.contains(nz6Var2)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    nz6Var = nz6Var2;
                    alphaAnimation.setDuration(fy6Var.z0);
                    animationSet.addAnimation(alphaAnimation);
                    i = top;
                } else {
                    nz6Var = nz6Var2;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i - top, 0.0f);
                translateAnimation.setDuration(fy6Var.y0);
                animationSet.addAnimation(translateAnimation);
                z = true;
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                animationSet.setInterpolator(fy6Var.B0);
                if (!z2) {
                    animationSet.setAnimationListener(vx6Var);
                    z2 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
                nz6 nz6Var3 = nz6Var;
                hashMap.remove(nz6Var3);
                hashMap2.remove(nz6Var3);
                i2++;
            }
            for (Map.Entry entry : hashMap2.entrySet()) {
                nz6 nz6Var4 = (nz6) entry.getKey();
                BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
                Rect rect2 = (Rect) hashMap.get(nz6Var4);
                if (fy6Var.Z.contains(nz6Var4)) {
                    ty7Var = new ty7(bitmapDrawable, rect2);
                    ty7Var.h = 0.0f;
                    ty7Var.e = fy6Var.A0;
                    ty7Var.d = fy6Var.B0;
                } else {
                    ty7 ty7Var2 = new ty7(bitmapDrawable, rect2);
                    ty7Var2.g = fy6Var.f0 * size;
                    ty7Var2.e = fy6Var.y0;
                    ty7Var2.d = fy6Var.B0;
                    ty7Var2.l = new ap4(fy6Var, nz6Var4, false, (byte) 9);
                    fy6Var.a0.add(nz6Var4);
                    ty7Var = ty7Var2;
                }
                fy6Var.V.a.add(ty7Var);
            }
        }
    }
}
