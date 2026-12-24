package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class z83 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final s17 b;
    public final int c;
    public final int d;
    public final d93 e;

    public z83(d93 d93Var, s17 s17Var, int i, int i2, byte b) {
        this.a = b;
        this.e = d93Var;
        this.b = s17Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final boolean onPreDraw() {
        float f;
        float f2;
        boolean z;
        float f3;
        float f4;
        boolean z2;
        byte b = this.a;
        s17 s17Var = this.b;
        d93 d93Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                d93Var.l(false);
                CropAreaView cropAreaView = d93Var.a;
                if (s17Var != null) {
                    float f5 = s17Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        c93 c93Var = d93Var.Q;
                        if (c93Var != null) {
                            c93Var.F0(true);
                        }
                    }
                    d93Var.setFreeform(s17Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = s17Var.k;
                    if (i3 != 90 && i3 != 270) {
                        b93 b93Var = d93Var.P;
                        f = b93Var.a;
                        f2 = b93Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        b93 b93Var2 = d93Var.P;
                        f = b93Var2.b;
                        f2 = b93Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (d93Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = d93Var.getCurrentWidth();
                        int currentHeight = d93Var.getCurrentHeight();
                        if ((i3 + d93Var.P.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, d93Var.y);
                    }
                    d93Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * s17Var.e) / s17Var.f);
                    b93 b93Var3 = d93Var.P;
                    b93Var3.j = s17Var.l;
                    b93Var3.e(s17Var.d);
                    b93 b93Var4 = d93Var.P;
                    float f6 = s17Var.a * i;
                    float f7 = b93Var4.f;
                    b93Var4.g(f6 * f7, s17Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    b93 b93Var5 = d93Var.P;
                    b93Var5.f(s17Var.c * (max / b93Var5.f), 0.0f, 0.0f);
                    d93Var.r(false);
                    c93 c93Var2 = d93Var.Q;
                    if (c93Var2 != null) {
                        c93Var2.U0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                d93Var.l(false);
                CropAreaView cropAreaView2 = d93Var.a;
                if (s17Var != null) {
                    float f8 = s17Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        c93 c93Var3 = d93Var.Q;
                        if (c93Var3 != null) {
                            c93Var3.F0(true);
                        }
                    }
                    d93Var.setFreeform(s17Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = s17Var.k;
                    if (i4 != 90 && i4 != 270) {
                        b93 b93Var6 = d93Var.P;
                        f3 = b93Var6.a;
                        f4 = b93Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        b93 b93Var7 = d93Var.P;
                        f3 = b93Var7.b;
                        f4 = b93Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (d93Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = d93Var.getCurrentWidth();
                        int currentHeight2 = d93Var.getCurrentHeight();
                        if ((i4 + d93Var.P.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, d93Var.y);
                    }
                    d93Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * s17Var.e) / s17Var.f);
                    b93 b93Var8 = d93Var.P;
                    b93Var8.j = s17Var.l;
                    b93Var8.e(s17Var.d);
                    b93 b93Var9 = d93Var.P;
                    float f9 = s17Var.a * i;
                    float f10 = b93Var9.f;
                    b93Var9.g(f9 * f10, s17Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    b93 b93Var10 = d93Var.P;
                    b93Var10.f(s17Var.c * (max2 / b93Var10.f), 0.0f, 0.0f);
                    d93Var.r(false);
                    c93 c93Var4 = d93Var.Q;
                    if (c93Var4 != null) {
                        c93Var4.U0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
