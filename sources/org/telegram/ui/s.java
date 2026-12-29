package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public final class s implements ViewTreeObserver.OnPreDrawListener {
    public final ClippingImageView[] a;
    public final ViewGroup.LayoutParams b;
    public final float c;
    public final gn8 d;
    public final float e;
    public final fn8 f;
    public final List h;
    public final Integer n;
    public final PhotoViewer r;

    public s(PhotoViewer photoViewer, ClippingImageView[] clippingImageViewArr, ViewGroup.LayoutParams layoutParams, float f, gn8 gn8Var, float f2, fn8 fn8Var, List list, Integer num) {
        this.r = photoViewer;
        this.a = clippingImageViewArr;
        this.b = layoutParams;
        this.c = f;
        this.d = gn8Var;
        this.e = f2;
        this.f = fn8Var;
        this.h = list;
        this.n = num;
    }

    @Override
    public final boolean onPreDraw() {
        int i;
        int i2;
        float c;
        float f;
        float f2;
        int i3;
        boolean z;
        int i4;
        float f3;
        int i5;
        int i6;
        PhotoViewer photoViewer = this.r;
        Rect rect = photoViewer.w2;
        PhotoViewer.BackgroundDrawable backgroundDrawable = photoViewer.P0;
        float[][] fArr = photoViewer.m4;
        ClippingImageView[] clippingImageViewArr = this.a;
        if (clippingImageViewArr.length > 1) {
            clippingImageViewArr[1].setAlpha(1.0f);
            ClippingImageView clippingImageView = clippingImageViewArr[1];
            Drawable[] drawableArr = PhotoViewer.m9;
            clippingImageView.setAdditionalTranslationX(-rect.left);
        }
        ClippingImageView clippingImageView2 = clippingImageViewArr[0];
        float translationX = clippingImageView2.getTranslationX();
        Drawable[] drawableArr2 = PhotoViewer.m9;
        clippingImageView2.setTranslationX(translationX + rect.left);
        photoViewer.k0.getViewTreeObserver().removeOnPreDrawListener(this);
        int i7 = photoViewer.g2;
        ViewGroup.LayoutParams layoutParams = this.b;
        if (i7 == 1) {
            if (!photoViewer.s) {
                i5 = nm.m;
            } else {
                i5 = 0;
            }
            float f4 = i5;
            float measuredHeight = (photoViewer.G1.getMeasuredHeight() - nm.M(64.0f)) - f4;
            float min = Math.min(photoViewer.G1.getMeasuredWidth(), measuredHeight) - (nm.M(16.0f) << 1);
            float measuredWidth = photoViewer.G1.getMeasuredWidth() / 2.0f;
            float f5 = (measuredHeight / 2.0f) + f4;
            float f6 = min / 2.0f;
            float f7 = f5 - f6;
            float f8 = (f5 + f6) - f7;
            f = Math.max(((measuredWidth + f6) - (measuredWidth - f6)) / layoutParams.width, f8 / layoutParams.height);
            c = ((f8 - (layoutParams.height * f)) / 2.0f) + f7;
            int measuredWidth2 = photoViewer.k0.getMeasuredWidth();
            f2 = h50.c(layoutParams.width, f, (measuredWidth2 - i6) - rect.right, 2.0f) + rect.left;
        } else {
            float measuredWidth3 = photoViewer.k0.getMeasuredWidth() / layoutParams.width;
            Point point = nm.q;
            int i8 = point.y;
            if (!photoViewer.s) {
                i = nm.m;
            } else {
                i = 0;
            }
            float min2 = Math.min(measuredWidth3, (i8 + i) / layoutParams.height);
            if (photoViewer.g2 == 11) {
                min2 = photoViewer.A1(true) * min2;
            }
            int i9 = point.y;
            if (!photoViewer.s) {
                i2 = nm.m;
            } else {
                i2 = 0;
            }
            c = h50.c(layoutParams.height, min2, i9 + i2, 2.0f);
            float c2 = h50.c(layoutParams.width, min2, photoViewer.k0.getMeasuredWidth(), 2.0f);
            photoViewer.d6 = 0.0f;
            photoViewer.h6 = 0.0f;
            f = min2;
            f2 = c2;
        }
        gn8 gn8Var = this.d;
        int abs = (int) Math.abs(this.c - gn8Var.a.O0);
        float f9 = gn8Var.a.P0;
        float f10 = this.e;
        int abs2 = (int) Math.abs(f10 - f9);
        if (gn8Var.a.V0) {
            abs = 0;
        }
        int[] iArr = new int[2];
        int i10 = 2;
        gn8Var.d.getLocationInWindow(iArr);
        float f11 = gn8Var.c + f10;
        int i11 = (int) ((iArr[1] - f11) + gn8Var.j);
        if (i11 < 0) {
            i11 = 0;
        }
        int height = (int) (((f11 + layoutParams.height) - (gn8Var.d.getHeight() + i3)) + gn8Var.i);
        if (height < 0) {
            height = 0;
        }
        int max = Math.max(i11, abs2);
        int max2 = Math.max(height, abs2);
        fArr[0][0] = photoViewer.l0.getScaleX();
        fArr[0][1] = photoViewer.l0.getScaleY();
        fArr[0][2] = photoViewer.l0.getTranslationX();
        fArr[0][3] = photoViewer.l0.getTranslationY();
        float[] fArr2 = fArr[0];
        float f12 = abs;
        float f13 = gn8Var.k;
        int i12 = 3;
        fArr2[4] = f12 * f13;
        fArr2[5] = max * f13;
        char c3 = 6;
        fArr2[6] = max2 * f13;
        int[] radius = photoViewer.l0.getRadius();
        int i13 = 0;
        while (i13 < 4) {
            float[] fArr3 = fArr[0];
            int i14 = i13 + 7;
            char c4 = c3;
            if (radius != null) {
                f3 = radius[i13];
            } else {
                f3 = 0.0f;
            }
            fArr3[i14] = f3;
            i13++;
            c3 = c4;
        }
        float[] fArr4 = fArr[0];
        float f14 = gn8Var.k;
        fArr4[11] = abs2 * f14;
        fArr4[12] = f12 * f14;
        float[] fArr5 = fArr[1];
        fArr5[0] = f;
        fArr5[1] = f;
        fArr5[2] = f2;
        fArr5[3] = c;
        fArr5[4] = 0.0f;
        fArr5[5] = 0.0f;
        fArr5[c3] = 0.0f;
        fArr5[7] = 0.0f;
        fArr5[8] = 0.0f;
        fArr5[9] = 0.0f;
        fArr5[10] = 0.0f;
        fArr5[11] = 0.0f;
        fArr5[12] = 0.0f;
        for (ClippingImageView clippingImageView3 : clippingImageViewArr) {
            clippingImageView3.setAnimationProgress(0.0f);
        }
        backgroundDrawable.setAlpha(0);
        photoViewer.i0.setAlpha(0.0f);
        photoViewer.n0.setAlpha(0.0f);
        rm7 rm7Var = new rm7(this, clippingImageViewArr, this.h, this.n, this.f, (byte) 9);
        photoViewer.r4 = rm7Var;
        if (!photoViewer.p2) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (photoViewer.g2 != 1) {
                i12 = 2;
            }
            int length = i12 + clippingImageViewArr.length;
            if (clippingImageViewArr.length > 1) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            ArrayList arrayList = new ArrayList(length + i4);
            int i15 = 0;
            while (i15 < clippingImageViewArr.length) {
                float[] fArr6 = new float[i10];
                
                fArr6[0] = 0.0f;
                fArr6[1] = 1.0f;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(clippingImageViewArr[i15], fp.f, fArr6);
                if (i15 == 0) {
                    ofFloat.addUpdateListener(new na6(this, (byte) 20));
                }
                arrayList.add(ofFloat);
                i15++;
                i10 = 2;
            }
            if (clippingImageViewArr.length > 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.l0, View.ALPHA, 0.0f, 1.0f));
            }
            arrayList.add(ObjectAnimator.ofInt(backgroundDrawable, fp.d, 0, 255));
            bn8 bn8Var = photoViewer.i0;
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(bn8Var, property, 0.0f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(photoViewer.n0, property, 0.0f, 1.0f));
            if (photoViewer.g2 == 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.G1, property, 0.0f, 1.0f));
            }
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new my7(this, (byte) 21));
            photoViewer.i0.setLayerType(2, null);
            photoViewer.I1(false);
            photoViewer.q4 = System.currentTimeMillis();
            nm.h3(new oc8(this, animatorSet, (byte) 17));
        } else {
            rm7Var.run();
            photoViewer.r4 = null;
            photoViewer.i0.setAlpha(1.0f);
            backgroundDrawable.setAlpha(255);
            for (ClippingImageView clippingImageView4 : clippingImageViewArr) {
                clippingImageView4.setAnimationProgress(1.0f);
            }
            if (photoViewer.g2 == 1) {
                photoViewer.G1.setAlpha(1.0f);
            }
        }
        backgroundDrawable.d = new oc8(this, gn8Var, (byte) 18);
        yv1 yv1Var = photoViewer.n4;
        if (yv1Var != null && yv1Var.getFragmentView() != null) {
            yv1 yv1Var2 = photoViewer.n4;
            yv1Var2.o6();
            UndoView undoView = yv1Var2.R3;
            if (undoView != null) {
                z = true;
                undoView.d(1, false);
            } else {
                z = true;
            }
            photoViewer.n4.getFragmentView().invalidate();
            return z;
        }
        return true;
    }
}
