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

    public w30(pwf pwfVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = pwfVar;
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
                bwa titleTextView = aVar.getTitleTextView();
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
                sy2 sy2Var = (sy2) obj;
                sy2 sy2Var2 = (sy2) obj2;
                sy2Var2.l0 = f;
                sy2Var2.invalidate();
                return;
            case 3:
                cl4 cl4Var = (cl4) obj2;
                cl4Var.B0 = f;
                int i = cl4Var.c0;
                ule uleVar = cl4Var.a;
                cl4Var.b0.setColor(so2.f(f, yle.u0(i, uleVar), yle.u0(cl4Var.h0, uleVar)));
                ov ovVar = cl4Var.J;
                ovVar.n1();
                ovVar.invalidate();
                ((cl4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                li8 li8Var = ((PhotoViewer) obj2).G1;
                if (li8Var != null) {
                    li8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                pwf pwfVar = (pwf) obj;
                pwf pwfVar2 = (pwf) obj2;
                pwfVar2.H = f;
                pwfVar2.invalidate();
                return;
            default:
                e5g e5gVar = (e5g) obj;
                e5g e5gVar2 = (e5g) obj2;
                e5gVar2.I = f;
                d5g d5gVar = e5gVar2.P;
                if (d5gVar != null) {
                    d5gVar.b(f);
                }
                e5gVar2.invalidate();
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
                sy2 sy2Var = (sy2) obj;
                return Float.valueOf(((sy2) obj2).l0);
            case 3:
                cl4 cl4Var = (cl4) obj;
                return Float.valueOf(((cl4) obj2).B0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                pwf pwfVar = (pwf) obj;
                return Float.valueOf(((pwf) obj2).H);
            default:
                e5g e5gVar = (e5g) obj;
                return Float.valueOf(((e5g) obj2).I);
        }
    }

    public w30(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public w30(e5g e5gVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = e5gVar;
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
