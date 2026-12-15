package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class xjb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final zba c;

    public xjb(zba zbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = zbaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zba zbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    zbaVar.removeView((View) arrayList.get(i));
                }
                zbaVar.getClass();
                yjb yjbVar = (yjb) zbaVar.n;
                zbaVar.h.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                yjbVar.b.setAllowDrawCursor(true);
                mjb mjbVar = yjbVar.h;
                if (mjbVar != null) {
                    mjbVar.run();
                }
                if (yjbVar.M) {
                    yjbVar.fullScroll(130);
                    yjbVar.M = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zbaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = zbaVar.h;
                yjb yjbVar2 = (yjb) zbaVar.n;
                arrayList2.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                yjbVar2.b.setAllowDrawCursor(true);
                mjb mjbVar2 = yjbVar2.h;
                if (mjbVar2 != null) {
                    mjbVar2.run();
                }
                if (yjbVar2.M) {
                    yjbVar2.fullScroll(130);
                    yjbVar2.M = false;
                    return;
                }
                return;
        }
    }
}
