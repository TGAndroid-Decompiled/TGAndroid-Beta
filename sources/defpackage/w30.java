package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class w30 extends ep {
    public final byte b;
    public final Object c;

    public w30(vsf vsfVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = vsfVar;
    }

    @Override
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                j40 j40Var = (j40) obj2;
                j40Var.J2 = f;
                hua titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(nm.M(-52.0f) * f3);
                backButton.setTranslationX(nm.M(-52.0f) * f3);
                r7 r7Var = j40Var.d2;
                if (r7Var != null && r7Var.getSearchContainer() != null) {
                    r7Var.getSearchContainer().setClipChildren(false);
                    r7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = r7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (nm.S1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, nm.M(f2), 0);
                    FrameLayout searchContainer2 = r7Var.getSearchContainer();
                    if (nm.S1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((nm.M(-52.0f) * f3) + nm.M(f4));
                    if (r7Var.getSearchClearButton() != null) {
                        r7Var.getSearchClearButton().setTranslationX(nm.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(nm.V1(0.6f, 1.0f, f));
                backButton.setScaleY(nm.V1(0.6f, 1.0f, f));
                backButton.setAlpha(nm.V1(0.0f, 1.0f, f));
                j40Var.b.invalidate();
                return;
            case 1:
                yv1.Zd = f;
                yv1 yv1Var = (yv1) obj2;
                ColorMatrix colorMatrix = yv1Var.o7;
                colorMatrix.setSaturation(f);
                yv1Var.n7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                qy2 qy2Var = (qy2) obj;
                qy2 qy2Var2 = (qy2) obj2;
                qy2Var2.l0 = f;
                qy2Var2.invalidate();
                return;
            case 3:
                bl4 bl4Var = (bl4) obj2;
                bl4Var.B0 = f;
                int i = bl4Var.c0;
                wie wieVar = bl4Var.a;
                bl4Var.b0.setColor(ro2.f(f, aje.u0(i, wieVar), aje.u0(bl4Var.h0, wieVar)));
                ov ovVar = bl4Var.J;
                ovVar.n1();
                ovVar.invalidate();
                ((bl4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                sg8 sg8Var = ((PhotoViewer) obj2).G1;
                if (sg8Var != null) {
                    sg8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                vsf vsfVar = (vsf) obj;
                vsf vsfVar2 = (vsf) obj2;
                vsfVar2.H = f;
                vsfVar2.invalidate();
                return;
            default:
                k1g k1gVar = (k1g) obj;
                k1g k1gVar2 = (k1g) obj2;
                k1gVar2.I = f;
                j1g j1gVar = k1gVar2.P;
                if (j1gVar != null) {
                    j1gVar.b(f);
                }
                k1gVar2.invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                return Float.valueOf(((j40) obj2).J2);
            case 1:
                return Float.valueOf(yv1.Zd);
            case 2:
                qy2 qy2Var = (qy2) obj;
                return Float.valueOf(((qy2) obj2).l0);
            case 3:
                bl4 bl4Var = (bl4) obj;
                return Float.valueOf(((bl4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                vsf vsfVar = (vsf) obj;
                return Float.valueOf(((vsf) obj2).H);
            default:
                k1g k1gVar = (k1g) obj;
                return Float.valueOf(((k1g) obj2).I);
        }
    }

    public w30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public w30(k1g k1gVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = k1gVar;
    }

    public w30(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public w30(yv1 yv1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = yv1Var;
    }

    public w30(j40 j40Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = j40Var;
    }
}
