package defpackage;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class zk implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public zk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ksb ksbVar;
        float f = 0.2f;
        int i = 0;
        switch (this.a) {
            case 0:
                d12 d12Var = (d12) this.b;
                Window window = (Window) this.c;
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (d12Var != null) {
                    d12Var.b.d.invalidate();
                }
                try {
                    window.setNavigationBarColor(intValue);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                gf0 gf0Var = (gf0) this.b;
                gf0 gf0Var2 = (gf0) this.c;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gf0Var.setScaleX(floatValue);
                gf0Var.setScaleY(floatValue);
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (animatedFraction > 0.25f && !gf0Var2.getImageReceiver().B()) {
                    gf0Var.setAlpha(1.0f - ((animatedFraction - 0.25f) * 1.3333334f));
                    return;
                }
                return;
            case 2:
                sg0 sg0Var = (sg0) this.b;
                yl1 yl1Var = (yl1) this.c;
                yl1Var.f = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = sg0Var.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    yl1 yl1Var2 = (yl1) obj;
                    if (yl1Var2 != yl1Var) {
                        yl1Var2.f = (int) ((yl1Var2.g / 255.0f) * (255 - yl1Var.f));
                    }
                }
                sg0Var.invalidate();
                return;
            case 3:
                sg0 sg0Var2 = (sg0) this.b;
                tl1 tl1Var = (tl1) this.c;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList2 = sg0Var2.c;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    tl1 tl1Var2 = (tl1) obj2;
                    if (tl1Var2 == tl1Var) {
                        tl1Var.d = (int) (floatValue2 * 255.0f);
                    } else {
                        tl1Var2.d = (int) ((1.0f - floatValue2) * tl1Var2.e);
                    }
                }
                sg0Var2.invalidate();
                return;
            case 4:
                ((yw) this.b).accept(Float.valueOf(((d31) this.c).getTranslationY()));
                return;
            case 5:
                ((o62) this.b).accept(Float.valueOf(((d31) this.c).getTranslationY()));
                return;
            case 6:
                gw1 gw1Var = (gw1) this.b;
                gw1 gw1Var2 = (gw1) this.c;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var2.ta = floatValue3;
                gw1Var2.fragmentView.invalidate();
                gw1Var2.A0.invalidate();
                float f2 = 1.0f - floatValue3;
                float M = ul.M(8.0f) * f2;
                gw1Var.p1.setTranslationY(M);
                gw1Var.p1.getAvatarImageView().setTranslationY(-M);
                float f3 = (-ul.M(8.0f)) * floatValue3;
                gw1Var2.p1.setTranslationY(f3);
                gw1Var2.p1.getAvatarImageView().setTranslationY(-f3);
                float f4 = (floatValue3 * 0.2f) + 0.8f;
                gw1Var.p1.getAvatarImageView().setScaleX(f4);
                gw1Var.p1.getAvatarImageView().setScaleY(f4);
                gw1Var.p1.getAvatarImageView().setAlpha(floatValue3);
                float f5 = (0.2f * f2) + 0.8f;
                gw1Var2.p1.getAvatarImageView().setScaleX(f5);
                gw1Var2.p1.getAvatarImageView().setScaleY(f5);
                gw1Var2.p1.getAvatarImageView().setAlpha(f2);
                c12 c12Var = gw1Var2.b1;
                if (c12Var != null) {
                    c12Var.setAlpha(f2);
                    return;
                }
                return;
            case 7:
                b32 b32Var = (b32) this.b;
                p22 p22Var = (p22) this.c;
                if (b32Var.U3 == valueAnimator) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    b32Var.f3.t = floatValue4;
                    p22Var.setTranslationY(-floatValue4);
                    k22 k22Var = b32Var.d;
                    if (k22Var != null) {
                        k22Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((fw3) this.c).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                b32 b32Var2 = ((y12) this.b).h0;
                b32Var2.l1();
                p22 p22Var2 = b32Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var2.p1;
                if (p22Var2 == chatAttachAlertPhotoLayout) {
                    chatAttachAlertPhotoLayout.u();
                    return;
                }
                return;
            case 9:
                za2 za2Var = (za2) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                za2Var.O.setAlpha(floatValue5);
                float f6 = 1.0f - floatValue5;
                za2Var.O.setTranslationY(((-ksbVar.getHeight()) / 2.0f) * f6);
                za2Var.O.setScaleY((floatValue5 * 0.8f) + 0.2f);
                while (i < arrayList3.size()) {
                    ((View) arrayList3.get(i)).setTranslationY((-za2Var.O.getHeight()) * f6);
                    i++;
                }
                return;
            case 10:
                ((jm1) this.b).c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((km1) this.c).invalidate();
                return;
            case 11:
                h73 h73Var = (h73) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < arrayList4.size()) {
                    h73.g((View) arrayList4.get(i), floatValue6);
                    i++;
                }
                h73Var.m.l0.invalidate();
                return;
            case 12:
                ((ee3) this.b).P((ef9) this.c);
                return;
            case 13:
                si3 si3Var = (si3) this.b;
                tta ttaVar = (tta) this.c;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f7 = 1.0f - floatValue7;
                ttaVar.setAlpha(f7);
                ttaVar.setTranslationY((-ul.M(5.0f)) * floatValue7);
                si3Var.E.setAlpha(floatValue7);
                si3Var.E.setTranslationY(ul.M(5.0f) * f7);
                return;
            case 14:
                ((yj3) this.b).M.a5((wl3) this.c, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                dl4 dl4Var = (dl4) this.b;
                ((fl) this.c).b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                while (i < ((ArrayList) dl4Var.c).size()) {
                    if (!an5.b) {
                        ((View) ((ArrayList) dl4Var.c).get(i)).invalidate();
                    }
                    i++;
                }
                return;
            case 16:
                bd4 bd4Var = (bd4) this.b;
                HashSet hashSet = (HashSet) this.c;
                bd4Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList5 = bd4Var.d;
                int size3 = arrayList5.size();
                while (i < size3) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    wc4 wc4Var = (wc4) obj3;
                    if (!hashSet.contains(wc4Var.getTag())) {
                        wc4Var.setAlpha(Math.min(1.0f, bd4Var.I * 1.3f));
                    }
                }
                bd4Var.requestLayout();
                return;
            case 17:
                bd4 bd4Var2 = (bd4) this.b;
                h24 h24Var = (h24) this.c;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd4Var2.G = floatValue8;
                float B = gu2.B(floatValue8, 0.35f, 0.65f, 0.0f);
                while (i < bd4Var2.getChildCount()) {
                    bd4Var2.getChildAt(i).setAlpha(B);
                    i++;
                }
                bd4Var2.requestLayout();
                if (bd4Var2.G * bd4Var2.F < 1.0f) {
                    h24Var.run();
                    return;
                }
                return;
            case 18:
                sr4 sr4Var = (sr4) this.b;
                int[] iArr = (int[]) this.c;
                sr4Var.getClass();
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Paint paint = new Paint(1);
                LinearGradient linearGradient = new LinearGradient(0.0f, 100.0f, 0.0f, 0.0f, new int[]{qo2.f(floatValue9, iArr[0], sr4Var.h[0]), qo2.f(floatValue9, iArr[1], sr4Var.h[1])}, (float[]) null, Shader.TileMode.CLAMP);
                sr4Var.b = linearGradient;
                linearGradient.setLocalMatrix(sr4Var.c);
                paint.setShader(sr4Var.b);
                sr4Var.a.r.put(0, paint);
                sr4Var.g.setColor(qo2.f(0.1f, qo2.f(floatValue9, iArr[1], sr4Var.h[1]), -1));
                sr4Var.f.setColor(qo2.f(0.1f, qo2.f(floatValue9, iArr[0], sr4Var.h[0]), -16777216));
                sr4Var.invalidateSelf();
                return;
            case 19:
                vf5 vf5Var = (vf5) this.b;
                vf5Var.getClass();
                ((te5) this.c).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vf5Var.invalidate();
                return;
            case 20:
                inc incVar = (inc) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (((MediaController) this.b).Y != 1) {
                    f = 1.0f;
                }
                incVar.A0(((Float) valueAnimator.getAnimatedValue()).floatValue() * f);
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) this.c).invalidateOutline();
                ImageView imageView = photoViewer.x3;
                if (imageView != null) {
                    imageView.invalidateOutline();
                }
                rj8 rj8Var = photoViewer.F2;
                if (rj8Var != null) {
                    rj8Var.invalidateOutline();
                    return;
                }
                return;
            case 22:
                ((nk8) this.c).r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((mk8) this.b).invalidate();
                return;
            case 23:
                ((Drawable) this.c).setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                View view = ((gs8) ((li8) this.b).c).r2;
                if (view instanceof qd2) {
                    ((qd2) view).q2();
                    return;
                } else {
                    view.invalidate();
                    return;
                }
            case 24:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                boolean[] zArr = (boolean[]) this.c;
                int i2 = ProfileStoriesView.t0;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!zArr[0] && floatValue10 > 0.2f) {
                    zArr[0] = true;
                    if (fma.o() > 0) {
                        ul.Y3(profileStoriesView);
                        ul.f3(new dk8(profileStoriesView, (byte) 26), 180L);
                    }
                }
                profileStoriesView.a0 = Math.max(1.0f, floatValue10);
                profileStoriesView.invalidate();
                return;
            case 25:
                ((TextView) this.b).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((TextView) this.c).setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 26:
                ta9 ta9Var = (ta9) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                float floatValue11 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue11 < 0.5f) {
                    float f8 = floatValue11 / 0.5f;
                    ta9Var.setRotationY(90.0f * f8);
                    ta9Var.B0 = ((1.0f - f8) * 0.3f) + 0.7f;
                    ta9Var.invalidate();
                    return;
                }
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ta9Var.t0.b(ta9Var.A0, false);
                }
                float f9 = (floatValue11 - 0.5f) / 0.5f;
                ta9Var.setRotationY((1.0f - f9) * (-90.0f));
                ta9Var.B0 = (f9 * 0.3f) + 0.7f;
                ta9Var.invalidate();
                return;
            case 27:
                cq cqVar = (cq) this.b;
                int[] iArr2 = (int[]) this.c;
                int intValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i3 = intValue2 - cqVar.b;
                ((ce9) cqVar.d).scrollBy(0, i3);
                iArr2[0] = iArr2[0] + i3;
                cqVar.b = intValue2;
                return;
            case 28:
                int intValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((xe1) this.b).a = intValue3;
                ((am9) this.c).i(intValue3);
                return;
            default:
                View view2 = (View) this.c;
                ((cs9) this.b).a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
        }
    }
}
