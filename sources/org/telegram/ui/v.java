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
public final class v implements ViewTreeObserver.OnPreDrawListener {
    public final ClippingImageView[] a;
    public final ViewGroup.LayoutParams b;
    public final float c;
    public final yl8 d;
    public final float e;
    public final xl8 f;
    public final List h;
    public final Integer n;
    public final PhotoViewer r;

    public v(PhotoViewer photoViewer, ClippingImageView[] clippingImageViewArr, ViewGroup.LayoutParams layoutParams, float f, yl8 yl8Var, float f2, xl8 xl8Var, List list, Integer num) {
        this.r = photoViewer;
        this.a = clippingImageViewArr;
        this.b = layoutParams;
        this.c = f;
        this.d = yl8Var;
        this.e = f2;
        this.f = xl8Var;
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
        ?? r10;
        int i4;
        float f3;
        int i5;
        int i6;
        PhotoViewer photoViewer = this.r;
        Rect rect = photoViewer.t2;
        PhotoViewer.BackgroundDrawable backgroundDrawable = photoViewer.M0;
        float[][] fArr = photoViewer.j4;
        ClippingImageView[] clippingImageViewArr = this.a;
        if (clippingImageViewArr.length > 1) {
            clippingImageViewArr[1].setAlpha(1.0f);
            ClippingImageView clippingImageView = clippingImageViewArr[1];
            Drawable[] drawableArr = PhotoViewer.f9;
            clippingImageView.setAdditionalTranslationX(-rect.left);
        }
        ClippingImageView clippingImageView2 = clippingImageViewArr[0];
        float translationX = clippingImageView2.getTranslationX();
        Drawable[] drawableArr2 = PhotoViewer.f9;
        clippingImageView2.setTranslationX(translationX + rect.left);
        photoViewer.h0.getViewTreeObserver().removeOnPreDrawListener(this);
        int i7 = photoViewer.d2;
        ViewGroup.LayoutParams layoutParams = this.b;
        if (i7 == 1) {
            if (!photoViewer.s) {
                i5 = bm.m;
            } else {
                i5 = 0;
            }
            float f4 = i5;
            float measuredHeight = (photoViewer.D1.getMeasuredHeight() - bm.M(64.0f)) - f4;
            float min = Math.min(photoViewer.D1.getMeasuredWidth(), measuredHeight) - (bm.M(16.0f) << 1);
            float measuredWidth = photoViewer.D1.getMeasuredWidth() / 2.0f;
            float f5 = (measuredHeight / 2.0f) + f4;
            float f6 = min / 2.0f;
            float f7 = f5 - f6;
            float f8 = (f5 + f6) - f7;
            f = Math.max(((measuredWidth + f6) - (measuredWidth - f6)) / layoutParams.width, f8 / layoutParams.height);
            c = ((f8 - (layoutParams.height * f)) / 2.0f) + f7;
            int measuredWidth2 = photoViewer.h0.getMeasuredWidth();
            f2 = o40.c(layoutParams.width, f, (measuredWidth2 - i6) - rect.right, 2.0f) + rect.left;
        } else {
            float measuredWidth3 = photoViewer.h0.getMeasuredWidth() / layoutParams.width;
            Point point = bm.q;
            int i8 = point.y;
            if (!photoViewer.s) {
                i = bm.m;
            } else {
                i = 0;
            }
            float min2 = Math.min(measuredWidth3, (i8 + i) / layoutParams.height);
            if (photoViewer.d2 == 11) {
                min2 = photoViewer.z1(true) * min2;
            }
            int i9 = point.y;
            if (!photoViewer.s) {
                i2 = bm.m;
            } else {
                i2 = 0;
            }
            c = o40.c(layoutParams.height, min2, i9 + i2, 2.0f);
            float c2 = o40.c(layoutParams.width, min2, photoViewer.h0.getMeasuredWidth(), 2.0f);
            photoViewer.a6 = 0.0f;
            photoViewer.e6 = 0.0f;
            f = min2;
            f2 = c2;
        }
        yl8 yl8Var = this.d;
        int abs = (int) Math.abs(this.c - yl8Var.a.L0);
        float f9 = yl8Var.a.M0;
        float f10 = this.e;
        int abs2 = (int) Math.abs(f10 - f9);
        if (yl8Var.a.S0) {
            abs = 0;
        }
        int[] iArr = new int[2];
        int i10 = 2;
        yl8Var.d.getLocationInWindow(iArr);
        float f11 = yl8Var.c + f10;
        int i11 = (int) ((iArr[1] - f11) + yl8Var.j);
        if (i11 < 0) {
            i11 = 0;
        }
        int height = (int) (((f11 + layoutParams.height) - (yl8Var.d.getHeight() + i3)) + yl8Var.i);
        if (height < 0) {
            height = 0;
        }
        int max = Math.max(i11, abs2);
        int max2 = Math.max(height, abs2);
        fArr[0][0] = photoViewer.i0.getScaleX();
        fArr[0][1] = photoViewer.i0.getScaleY();
        fArr[0][2] = photoViewer.i0.getTranslationX();
        fArr[0][3] = photoViewer.i0.getTranslationY();
        float[] fArr2 = fArr[0];
        float f12 = abs;
        float f13 = yl8Var.k;
        int i12 = 3;
        fArr2[4] = f12 * f13;
        fArr2[5] = max * f13;
        char c3 = 6;
        fArr2[6] = max2 * f13;
        int[] radius = photoViewer.i0.getRadius();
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
        float f14 = yl8Var.k;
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
        photoViewer.f0.setAlpha(0.0f);
        photoViewer.k0.setAlpha(0.0f);
        b98 b98Var = new b98(this, clippingImageViewArr, this.h, this.n, this.f, (byte) 6);
        photoViewer.o4 = b98Var;
        if (!photoViewer.m2) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (photoViewer.d2 != 1) {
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
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(clippingImageViewArr[i15], to.f, fArr6);
                if (i15 == 0) {
                    ofFloat.addUpdateListener(new sf6(this, (byte) 17));
                }
                arrayList.add(ofFloat);
                i15++;
                i10 = 2;
            }
            if (clippingImageViewArr.length > 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.i0, View.ALPHA, 0.0f, 1.0f));
            }
            arrayList.add(ObjectAnimator.ofInt(backgroundDrawable, to.d, 0, 255));
            tl8 tl8Var = photoViewer.f0;
            Property property = View.ALPHA;
            arrayList.add(ObjectAnimator.ofFloat(tl8Var, property, 0.0f, 1.0f));
            arrayList.add(ObjectAnimator.ofFloat(photoViewer.k0, property, 0.0f, 1.0f));
            if (photoViewer.d2 == 1) {
                arrayList.add(ObjectAnimator.ofFloat(photoViewer.D1, property, 0.0f, 1.0f));
            }
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new b48(this, (byte) 18));
            photoViewer.f0.setLayerType(2, null);
            photoViewer.H1(false);
            photoViewer.n4 = System.currentTimeMillis();
            bm.f3(new el8(this, animatorSet, (byte) 0));
            r10 = 1;
        } else {
            b98Var.run();
            photoViewer.o4 = null;
            photoViewer.f0.setAlpha(1.0f);
            backgroundDrawable.setAlpha(255);
            for (ClippingImageView clippingImageView4 : clippingImageViewArr) {
                clippingImageView4.setAnimationProgress(1.0f);
            }
            r10 = 1;
            r10 = 1;
            if (photoViewer.d2 == 1) {
                photoViewer.D1.setAlpha(1.0f);
            }
        }
        backgroundDrawable.d = new el8(this, yl8Var, (byte) r10);
        gw1 gw1Var = photoViewer.k4;
        if (gw1Var != null && gw1Var.getFragmentView() != null) {
            gw1 gw1Var2 = photoViewer.k4;
            gw1Var2.h6();
            UndoView undoView = gw1Var2.N3;
            if (undoView != 0) {
                undoView.d(r10, false);
            }
            photoViewer.k4.getFragmentView().invalidate();
        }
        return r10;
    }
}
