package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class xlb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final wda c;

    public xlb(wda wdaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = wdaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wda wdaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    wdaVar.removeView((View) arrayList.get(i));
                }
                wdaVar.getClass();
                ylb ylbVar = (ylb) wdaVar.n;
                wdaVar.h.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ylbVar.b.setAllowDrawCursor(true);
                mlb mlbVar = ylbVar.h;
                if (mlbVar != null) {
                    mlbVar.run();
                }
                if (ylbVar.M) {
                    ylbVar.fullScroll(130);
                    ylbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wdaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = wdaVar.h;
                ylb ylbVar2 = (ylb) wdaVar.n;
                arrayList2.clear();
                wdaVar.b = null;
                wdaVar.c = false;
                ylbVar2.b.setAllowDrawCursor(true);
                mlb mlbVar2 = ylbVar2.h;
                if (mlbVar2 != null) {
                    mlbVar2.run();
                }
                if (ylbVar2.M) {
                    ylbVar2.fullScroll(130);
                    ylbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
