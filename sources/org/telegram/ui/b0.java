package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class b0 extends sb9 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 1 || i == 8) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.h;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            PremiumPreviewFragment premiumPreviewFragment = this.c;
            if (i < premiumPreviewFragment.n || i >= premiumPreviewFragment.r) {
                if (i >= premiumPreviewFragment.w && i < premiumPreviewFragment.x) {
                    return 1;
                }
                if (i == 0) {
                    return 4;
                }
                if (i != premiumPreviewFragment.y && i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
                    if (i == premiumPreviewFragment.G) {
                        return 6;
                    }
                    if (i != premiumPreviewFragment.s && i != premiumPreviewFragment.H) {
                        if (i == premiumPreviewFragment.showAdsRow) {
                            return 8;
                        }
                        return 0;
                    }
                    return 7;
                }
                return 5;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.yc9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.b0.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View zp8Var;
        View ohaVar;
        ysb ysbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                zp8Var = new zp8(this, context);
                break;
            case 2:
                ohaVar = new oha(context, 0, 0);
                zp8Var = ohaVar;
                break;
            case 3:
            default:
                zp8Var = new sb((byte) 29, context, this);
                zp8Var.setTag(-33024);
                break;
            case 4:
                ohaVar = new u1(context, (byte) 0);
                zp8Var = ohaVar;
                break;
            case 5:
                zp8Var = new lqb(context);
                break;
            case 6:
                zp8Var = new View(context);
                zp8Var.setTag(-33024);
                break;
            case 7:
                zp8Var = new mi5(context);
                break;
            case 8:
                ysbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                zp8Var = new vpb(23, ysbVar, context, false, true);
                break;
        }
        return sw6.h(zp8Var, zp8Var, -1, -2);
    }
}
