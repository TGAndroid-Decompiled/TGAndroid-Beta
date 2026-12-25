package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class x83 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final d17 b;
    public final int c;
    public final int d;
    public final b93 e;

    public x83(b93 b93Var, d17 d17Var, int i, int i2, byte b) {
        this.a = b;
        this.e = b93Var;
        this.b = d17Var;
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
        d17 d17Var = this.b;
        b93 b93Var = this.e;
        int i = this.d;
        int i2 = this.c;
        switch (b) {
            case 0:
                b93Var.l(false);
                CropAreaView cropAreaView = b93Var.a;
                if (d17Var != null) {
                    float f5 = d17Var.v;
                    if (f5 > 1.0E-4f) {
                        cropAreaView.setLockedAspectRatio(f5);
                        a93 a93Var = b93Var.Q;
                        if (a93Var != null) {
                            a93Var.E0(true);
                        }
                    }
                    b93Var.setFreeform(d17Var.u);
                    float aspectRatio = cropAreaView.getAspectRatio();
                    int i3 = d17Var.k;
                    if (i3 != 90 && i3 != 270) {
                        z83 z83Var = b93Var.P;
                        f = z83Var.a;
                        f2 = z83Var.b;
                    } else {
                        aspectRatio = 1.0f / aspectRatio;
                        z83 z83Var2 = b93Var.P;
                        f = z83Var2.b;
                        f2 = z83Var2.a;
                        i2 = i;
                        i = i2;
                    }
                    if (b93Var.y && cropAreaView.getLockAspectRatio() > 0.0f) {
                        cropAreaView.setLockedAspectRatio(1.0f / cropAreaView.getLockAspectRatio());
                        cropAreaView.setActualRect(cropAreaView.getLockAspectRatio());
                    } else {
                        int currentWidth = b93Var.getCurrentWidth();
                        int currentHeight = b93Var.getCurrentHeight();
                        if ((i3 + b93Var.P.g) % 180.0f != 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cropAreaView.e(currentWidth, currentHeight, z, b93Var.y);
                    }
                    b93Var.P.d(i3);
                    cropAreaView.setActualRect((aspectRatio * d17Var.e) / d17Var.f);
                    z83 z83Var3 = b93Var.P;
                    z83Var3.j = d17Var.l;
                    z83Var3.e(d17Var.d);
                    z83 z83Var4 = b93Var.P;
                    float f6 = d17Var.a * i;
                    float f7 = z83Var4.f;
                    z83Var4.g(f6 * f7, d17Var.b * i2 * f7);
                    float max = Math.max(cropAreaView.getCropWidth() / f, cropAreaView.getCropHeight() / f2);
                    z83 z83Var5 = b93Var.P;
                    z83Var5.f(d17Var.c * (max / z83Var5.f), 0.0f, 0.0f);
                    b93Var.r(false);
                    a93 a93Var2 = b93Var.Q;
                    if (a93Var2 != null) {
                        a93Var2.T0(false);
                    }
                }
                cropAreaView.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            default:
                b93Var.l(false);
                CropAreaView cropAreaView2 = b93Var.a;
                if (d17Var != null) {
                    float f8 = d17Var.v;
                    if (f8 > 1.0E-4f) {
                        cropAreaView2.setLockedAspectRatio(f8);
                        a93 a93Var3 = b93Var.Q;
                        if (a93Var3 != null) {
                            a93Var3.E0(true);
                        }
                    }
                    b93Var.setFreeform(d17Var.u);
                    float aspectRatio2 = cropAreaView2.getAspectRatio();
                    int i4 = d17Var.k;
                    if (i4 != 90 && i4 != 270) {
                        z83 z83Var6 = b93Var.P;
                        f3 = z83Var6.a;
                        f4 = z83Var6.b;
                    } else {
                        aspectRatio2 = 1.0f / aspectRatio2;
                        z83 z83Var7 = b93Var.P;
                        f3 = z83Var7.b;
                        f4 = z83Var7.a;
                        i2 = i;
                        i = i2;
                    }
                    if (b93Var.y && cropAreaView2.getLockAspectRatio() > 0.0f) {
                        cropAreaView2.setLockedAspectRatio(1.0f / cropAreaView2.getLockAspectRatio());
                        cropAreaView2.setActualRect(cropAreaView2.getLockAspectRatio());
                    } else {
                        int currentWidth2 = b93Var.getCurrentWidth();
                        int currentHeight2 = b93Var.getCurrentHeight();
                        if ((i4 + b93Var.P.g) % 180.0f != 0.0f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        cropAreaView2.e(currentWidth2, currentHeight2, z2, b93Var.y);
                    }
                    b93Var.P.d(i4);
                    cropAreaView2.setActualRect((aspectRatio2 * d17Var.e) / d17Var.f);
                    z83 z83Var8 = b93Var.P;
                    z83Var8.j = d17Var.l;
                    z83Var8.e(d17Var.d);
                    z83 z83Var9 = b93Var.P;
                    float f9 = d17Var.a * i;
                    float f10 = z83Var9.f;
                    z83Var9.g(f9 * f10, d17Var.b * i2 * f10);
                    float max2 = Math.max(cropAreaView2.getCropWidth() / f3, cropAreaView2.getCropHeight() / f4);
                    z83 z83Var10 = b93Var.P;
                    z83Var10.f(d17Var.c * (max2 / z83Var10.f), 0.0f, 0.0f);
                    b93Var.r(false);
                    a93 a93Var4 = b93Var.Q;
                    if (a93Var4 != null) {
                        a93Var4.T0(false);
                    }
                }
                cropAreaView2.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
        }
    }
}
