package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public final class zh8 implements glc {
    public final byte a;
    public final PhotoViewer b;

    public zh8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void a(Object obj) {
        Bitmap e;
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        byte b = this.a;
        boolean z5 = true;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                tbb tbbVar = (tbb) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((au6) photoViewer.g7.get(photoViewer.O4)).i);
                    wbb wbbVar = photoViewer.o5;
                    wbbVar.M = true;
                    wbbVar.F = tbbVar;
                    Bitmap n = photoViewer.B4.n();
                    int i3 = photoViewer.B4.V;
                    tbb tbbVar2 = wbbVar.F;
                    if (tbbVar2 == null) {
                        e = wbbVar.J;
                    } else if (!isEmpty && n != null) {
                        e = wbbVar.f(n);
                    } else {
                        e = tbbVar2.e();
                    }
                    photoViewer.B4.f0(e);
                    photoViewer.s5.setUndoCutState(true);
                    photoViewer.k2(true, true);
                    photoViewer.s5.post(new th8(photoViewer, (byte) 6));
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 1:
                Uri uri = (Uri) obj;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                m41.F(photoViewer.f0, true).j();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.M1.L1 = photoViewer.L1.c();
                photoViewer.f0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.M1.N1);
                if ((photoViewer.M1.s0 instanceof gub) && max > 0) {
                    f = ((bm.q.y - max) - bm.M(80.0f)) - photoViewer.M1.getSelectedEntityBottom();
                } else {
                    f = 0.0f;
                }
                ValueAnimator valueAnimator = photoViewer.z7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.z7 = null;
                }
                if (photoViewer.t4 != 3) {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.Y5, f);
                photoViewer.z7 = ofFloat;
                ofFloat.addUpdateListener(new rh8(photoViewer, (byte) 9));
                photoViewer.z7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.z7;
                t63 t63Var = t63.h;
                valueAnimator2.setInterpolator(t63Var);
                photoViewer.z7.start();
                AnimatorSet animatorSet = photoViewer.K1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new rh8(photoViewer, (byte) 6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.K1 = animatorSet2;
                b58 b58Var = photoViewer.M1.L0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(b58Var, property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.M1.C0, property, Math.min(0, bm.M(40.0f) + i));
                h7 h7Var = photoViewer.M1.F0;
                Property property2 = View.ALPHA;
                if (max > bm.M(20.0f)) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(h7Var, property2, f2);
                v28 v28Var = photoViewer.M1.a0;
                if (max > bm.M(20.0f)) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(v28Var, property2, f3);
                a38 a38Var = photoViewer.M1.b0;
                if (max > bm.M(20.0f)) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                animatorSet2.playTogether(ofFloat3, ofFloat4, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(a38Var, property2, f4), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(t63Var);
                animatorSet2.start();
                ek8 ek8Var = photoViewer.M1;
                f38 f38Var = ek8Var.U0;
                if (f38Var != null) {
                    if (ek8Var.L1) {
                        f38Var.a(2131231519);
                    } else if (ek8Var.K1) {
                        f38Var.a(2131231511);
                    } else {
                        f38Var.a(2131232052);
                    }
                }
                TextView textView = ek8Var.Y0;
                if (!ek8Var.L1 && !ek8Var.K1) {
                    z = true;
                    z2 = false;
                } else {
                    z = false;
                    z2 = false;
                }
                bm.R3(1.0f, textView, z, z2);
                ImageView imageView = ek8Var.W0;
                if (!ek8Var.L1 && !ek8Var.K1) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                bm.R3(1.0f, imageView, z3, z2);
                TextView textView2 = ek8Var.a1;
                if (!ek8Var.L1 && !ek8Var.K1) {
                    z4 = z2;
                } else {
                    z4 = true;
                }
                bm.R3(1.0f, textView2, z4, z2);
                TextView textView3 = ek8Var.Z0;
                if (!ek8Var.L1 && !ek8Var.K1) {
                    z5 = z2;
                }
                bm.R3(1.0f, textView3, z5, z2);
                return;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.f9;
                doc docVar = photoViewer.G2;
                if (docVar != null && photoViewer.C2 != null) {
                    if (photoViewer.L3) {
                        photoViewer.G3 = (byte) 2;
                    }
                    docVar.z0(null);
                    photoViewer.G2.z0(photoViewer.C2);
                    photoViewer.C2.setVisibility(0);
                    photoViewer.F3 = false;
                    photoViewer.f0.invalidate();
                    if (photoViewer.G2.c0()) {
                        bm.g3(new th8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.Z8 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    return;
                }
                return;
            case 4:
                hu6 hu6Var = (hu6) obj;
                Drawable[] drawableArr5 = PhotoViewer.f9;
                if (!photoViewer.p5.b.R && (i2 = photoViewer.O4) >= 0 && i2 < photoViewer.g7.size() && (photoViewer.g7.get(photoViewer.O4) instanceof hu6)) {
                    kl8 kl8Var = photoViewer.p5;
                    ux4 ux4Var = kl8Var.h;
                    if (ux4Var != null) {
                        ux4Var.dismiss();
                        kl8Var.h = null;
                    }
                    photoViewer.p5.b.setLoading(true);
                    Utilities.e.b(new g47(photoViewer, hu6Var, (hu6) photoViewer.g7.get(photoViewer.O4), PhotoViewer.x0(), (byte) 21));
                    return;
                }
                return;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.f9;
                Object obj2 = photoViewer.g7.get(photoViewer.O4);
                if (obj2 instanceof hu6) {
                    ((hu6) obj2).x = num.intValue();
                } else if (obj2 instanceof lu6) {
                    ((lu6) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.W1.setTimer(num.intValue());
                return;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.f9;
                FrameLayout frameLayout = photoViewer.Y7;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.Y7.setTranslationY(photoViewer.Q0.getTranslationY() - (photoViewer.V1.getAlpha() * k10.d(46.0f, photoViewer.V1.getEditTextHeight(), 0)));
                }
                photoViewer.f1.setTranslationY(photoViewer.V1.getAlpha() * (-k10.d(46.0f, num2.intValue(), 0)));
                photoViewer.g1.setTranslationY(photoViewer.V1.getAlpha() * (-k10.d(46.0f, num2.intValue(), 0)));
                photoViewer.h1.setTranslationY(photoViewer.V1.getAlpha() * (-k10.d(46.0f, num2.intValue(), 0)));
                wc1 wc1Var = photoViewer.V1.N;
                if (wc1Var != null) {
                    wc1Var.setTranslationY((-num2.intValue()) - bm.M(14.0f));
                    return;
                }
                return;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.f9;
                Object obj3 = photoViewer.g7.get(photoViewer.O4);
                if (obj3 instanceof hu6) {
                    ((hu6) obj3).x = num3.intValue();
                } else if (obj3 instanceof lu6) {
                    ((lu6) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.O4)) {
                    photoViewer.V1();
                }
                photoViewer.V1.setTimer(num3.intValue());
                return;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.f9;
                wc1 wc1Var2 = photoViewer.W1.N;
                if (wc1Var2 != null) {
                    wc1Var2.setTranslationY(num4.intValue());
                    return;
                }
                return;
            case 9:
                Boolean bool = (Boolean) obj;
                Drawable[] drawableArr10 = PhotoViewer.f9;
                photoViewer.w(0, false);
                return;
            default:
                Boolean bool2 = (Boolean) obj;
                Drawable[] drawableArr11 = PhotoViewer.f9;
                photoViewer.w(0, false);
                return;
        }
    }
}
