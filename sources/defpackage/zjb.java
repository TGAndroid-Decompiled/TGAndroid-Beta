package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class zjb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final bca c;

    public zjb(bca bcaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = bcaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bca bcaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    bcaVar.removeView((View) arrayList.get(i));
                }
                bcaVar.getClass();
                akb akbVar = (akb) bcaVar.n;
                bcaVar.h.clear();
                bcaVar.b = null;
                bcaVar.c = false;
                akbVar.b.setAllowDrawCursor(true);
                ojb ojbVar = akbVar.h;
                if (ojbVar != null) {
                    ojbVar.run();
                }
                if (akbVar.M) {
                    akbVar.fullScroll(130);
                    akbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bcaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = bcaVar.h;
                akb akbVar2 = (akb) bcaVar.n;
                arrayList2.clear();
                bcaVar.b = null;
                bcaVar.c = false;
                akbVar2.b.setAllowDrawCursor(true);
                ojb ojbVar2 = akbVar2.h;
                if (ojbVar2 != null) {
                    ojbVar2.run();
                }
                if (akbVar2.M) {
                    akbVar2.fullScroll(130);
                    akbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
