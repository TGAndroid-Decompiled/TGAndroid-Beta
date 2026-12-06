package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.PhotoViewer;
public final class y20 extends ko {
    public final byte b;
    public final Object c;

    public y20(o3d o3dVar) {
        super("progress", (byte) 0);
        this.b = (byte) 5;
        this.c = o3dVar;
    }

    @Override
    public final void b(Object obj, float f) {
        float f2;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                l30 l30Var = (l30) obj2;
                l30Var.G2 = f;
                tta titleTextView = aVar.getTitleTextView();
                ImageView backButton = aVar.getBackButton();
                float f3 = 1.0f - f;
                titleTextView.setTranslationX(ul.M(-52.0f) * f3);
                backButton.setTranslationX(ul.M(-52.0f) * f3);
                t7 t7Var = l30Var.a2;
                if (t7Var != null && t7Var.getSearchContainer() != null) {
                    t7Var.getSearchContainer().setClipChildren(false);
                    t7Var.getSearchContainer().setClipToPadding(false);
                    FrameLayout searchContainer = t7Var.getSearchContainer();
                    float f4 = 66.0f;
                    if (ul.Q1()) {
                        f2 = 74.0f;
                    } else {
                        f2 = 66.0f;
                    }
                    searchContainer.setPadding(0, 0, ul.M(f2), 0);
                    FrameLayout searchContainer2 = t7Var.getSearchContainer();
                    if (ul.Q1()) {
                        f4 = 74.0f;
                    }
                    searchContainer2.setTranslationX((ul.M(-52.0f) * f3) + ul.M(f4));
                    if (t7Var.getSearchClearButton() != null) {
                        t7Var.getSearchClearButton().setTranslationX(ul.M(52.0f) * f3);
                    }
                }
                backButton.setScaleX(ul.T1(0.6f, 1.0f, f));
                backButton.setScaleY(ul.T1(0.6f, 1.0f, f));
                backButton.setAlpha(ul.T1(0.0f, 1.0f, f));
                l30Var.b.invalidate();
                return;
            case 1:
                gw1.Nd = f;
                gw1 gw1Var = (gw1) obj2;
                ColorMatrix colorMatrix = gw1Var.j7;
                colorMatrix.setSaturation(f);
                gw1Var.i7.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 2:
                xy2 xy2Var = (xy2) obj;
                xy2 xy2Var2 = (xy2) obj2;
                xy2Var2.i0 = f;
                xy2Var2.invalidate();
                return;
            case 3:
                nj4 nj4Var = (nj4) obj2;
                nj4Var.y0 = f;
                int i = nj4Var.W;
                nvb nvbVar = nj4Var.a;
                nj4Var.V.setColor(qo2.f(f, svb.w0(i, nvbVar), svb.w0(nj4Var.e0, nvbVar)));
                xu xuVar = nj4Var.G;
                xuVar.m1();
                xuVar.invalidate();
                ((nj4) obj).invalidate();
                return;
            case 4:
                ((View) obj).setAlpha(f);
                ze8 ze8Var = ((PhotoViewer) obj2).D1;
                if (ze8Var != null) {
                    ze8Var.setVideoThumbFlashAlpha(f);
                    return;
                }
                return;
            case 5:
                o3d o3dVar = (o3d) obj;
                o3d o3dVar2 = (o3d) obj2;
                o3dVar2.y = f;
                o3dVar2.invalidate();
                return;
            default:
                dcd dcdVar = (dcd) obj;
                dcd dcdVar2 = (dcd) obj2;
                dcdVar2.F = f;
                ccd ccdVar = dcdVar2.M;
                if (ccdVar != null) {
                    ccdVar.b(f);
                }
                dcdVar2.invalidate();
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
                return Float.valueOf(((l30) obj2).G2);
            case 1:
                return Float.valueOf(gw1.Nd);
            case 2:
                xy2 xy2Var = (xy2) obj;
                return Float.valueOf(((xy2) obj2).i0);
            case 3:
                nj4 nj4Var = (nj4) obj;
                return Float.valueOf(((nj4) obj2).y0);
            case 4:
                return Float.valueOf(((View) obj).getAlpha());
            case 5:
                o3d o3dVar = (o3d) obj;
                return Float.valueOf(((o3d) obj2).y);
            default:
                dcd dcdVar = (dcd) obj;
                return Float.valueOf(((dcd) obj2).F);
        }
    }

    public y20(FrameLayout frameLayout, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        this.c = frameLayout;
    }

    public y20(dcd dcdVar) {
        super("clipProgress", (byte) 0);
        this.b = (byte) 6;
        this.c = dcdVar;
    }

    public y20(PhotoViewer photoViewer) {
        super("flashViewAlpha", (byte) 0);
        this.b = (byte) 4;
        this.c = photoViewer;
    }

    public y20(gw1 gw1Var) {
        super("", (byte) 0);
        this.b = (byte) 1;
        this.c = gw1Var;
    }

    public y20(l30 l30Var) {
        super("actionBarSlide", (byte) 0);
        this.b = (byte) 0;
        this.c = l30Var;
    }
}
