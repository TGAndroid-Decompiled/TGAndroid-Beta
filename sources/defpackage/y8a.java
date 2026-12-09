package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class y8a implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public y8a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        z1b z1bVar;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c8a c8aVar = (c8a) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8aVar.r = floatValue;
                View view = c8aVar.e;
                if (view != null) {
                    view.setAlpha(floatValue);
                    return;
                }
                nl3 nl3Var = c8aVar.d;
                if (nl3Var != null) {
                    nl3Var.invalidate();
                    return;
                }
                return;
            case 1:
                i9a i9aVar = (i9a) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i9aVar.M = floatValue2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = i9aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue2);
                bxb bxbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t63.g.getInterpolation(i9aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(i9aVar.M, i, itemsCount, 4.0f);
                    bxbVar.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    bxbVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 2:
                ((zaa) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                pba pbaVar = (pba) obj;
                pbaVar.r = ((Float) pbaVar.x.getAnimatedValue()).floatValue();
                pbaVar.invalidate();
                return;
            case 4:
                eca ecaVar = (eca) obj;
                ecaVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ecaVar.e.setTranslationY(((-ecaVar.d) + ecaVar.getMeasuredHeight()) - ecaVar.w);
                return;
            case 5:
                cga cgaVar = (cga) obj;
                cgaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cgaVar.invalidate();
                return;
            case 6:
                ((tja) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                qla qlaVar = (qla) obj;
                nma nmaVar = qlaVar.b;
                nmaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nmaVar.i1.invalidate();
                qlaVar.invalidate();
                return;
            case 8:
                ((jw3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                kra kraVar = (kra) obj;
                kraVar.X0(kraVar.getTabProgress());
                return;
            case 10:
                ((eqa) obj).h.invalidate();
                return;
            case 11:
                ora oraVar = (ora) obj;
                oraVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oraVar.invalidate();
                return;
            case 12:
                iua iuaVar = (iua) obj;
                iuaVar.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iuaVar.invalidate();
                return;
            case 13:
                mva mvaVar = (mva) obj;
                ColorMatrix colorMatrix = new ColorMatrix();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mvaVar.w = floatValue3;
                colorMatrix.setSaturation(floatValue3);
                if (nwb.I.o()) {
                    bm.h(colorMatrix, (1.0f - mvaVar.w) * (-0.3f));
                }
                mvaVar.d.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
                return;
            case 14:
                h3b h3bVar = (h3b) obj;
                h3bVar.T2.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h3bVar.J1();
                return;
            case 15:
                ((g2b) obj).h.invalidate();
                return;
            case 16:
                a2b a2bVar = (a2b) obj;
                a2bVar.getClass();
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a2bVar.F = floatValue4;
                if (floatValue4 >= 0.8f && (z1bVar = a2bVar.I) != null && (z = z1bVar.l) && z) {
                    z1bVar.l = false;
                    z1bVar.b();
                }
                a2bVar.invalidate();
                return;
            case 17:
                ((o3b) obj).a.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 18:
                v3b v3bVar = (v3b) obj;
                v3bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v3bVar.invalidate();
                return;
            case 19:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pi2 pi2Var = ((l7b) obj).c;
                pi2Var.setScaleX(floatValue5);
                pi2Var.setScaleY(floatValue5);
                return;
            case 20:
                m8b m8bVar = (m8b) obj;
                m8bVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m8bVar.invalidate();
                return;
            case 21:
                r9b r9bVar = (r9b) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9bVar.e.setAlpha(1.0f - floatValue6);
                xg0 xg0Var = r9bVar.b;
                xg0Var.A0.f = floatValue6;
                r9bVar.c.invalidate();
                xg0Var.invalidate();
                return;
            case 22:
                ((ebb) obj).K1(valueAnimator);
                return;
            case 23:
                kbb kbbVar = (kbb) obj;
                kbbVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kbbVar.a();
                return;
            case 24:
                wbb wbbVar = (wbb) obj;
                wbbVar.getClass();
                wbbVar.S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 25:
                pdb pdbVar = (pdb) obj;
                pdbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pdbVar.invalidate();
                return;
            case 26:
                nm9 nm9Var = (nm9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ArrayList arrayList = (ArrayList) nm9Var.d;
                ueb uebVar = (ueb) arrayList.get(nm9Var.c);
                uebVar.n = floatValue7;
                uebVar.invalidate();
                int i2 = nm9Var.b;
                if (i2 != -1) {
                    ueb uebVar2 = (ueb) arrayList.get(i2);
                    uebVar2.n = 1.0f - floatValue7;
                    uebVar2.invalidate();
                    return;
                }
                return;
            case 27:
                tfb tfbVar = (tfb) obj;
                tfbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tfbVar.invalidate();
                tfbVar.requestLayout();
                tfbVar.L.requestLayout();
                return;
            case 28:
                xgb xgbVar = (xgb) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgbVar.E = floatValue8;
                u1 u1Var = xgbVar.c;
                u1Var.setAlpha(floatValue8);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, xgbVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, xgbVar.E));
                xgbVar.b.invalidate();
                return;
            default:
                khb khbVar = (khb) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khbVar.r = floatValue9;
                glc glcVar = khbVar.y;
                if (glcVar != null) {
                    glcVar.a(Float.valueOf(Utilities.i(floatValue9, 1.0f, -1.0f)));
                }
                khbVar.a.invalidate();
                return;
        }
    }
}
