package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class b0 extends t99 {
    public final PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
    public final void t(defpackage.xa9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.b0.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View vn8Var;
        View kfaVar;
        wqb wqbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                vn8Var = new vn8(this, context);
                break;
            case 2:
                kfaVar = new kfa(context, 0, 0);
                vn8Var = kfaVar;
                break;
            case 3:
            default:
                vn8Var = new tb((byte) 28, context, this);
                vn8Var.setTag(-33024);
                break;
            case 4:
                kfaVar = new u1(context, (byte) 0);
                vn8Var = kfaVar;
                break;
            case 5:
                vn8Var = new job(context);
                break;
            case 6:
                vn8Var = new View(context);
                vn8Var.setTag(-33024);
                break;
            case 7:
                vn8Var = new fh5(context);
                break;
            case 8:
                wqbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                vn8Var = new tnb(23, wqbVar, context, false, true);
                break;
        }
        return ow6.h(vn8Var, vn8Var, -1, -2);
    }
}
