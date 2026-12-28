package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class yhb extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final dba c;

    public yhb(dba dbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = dbaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dba dbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    dbaVar.removeView((View) arrayList.get(i));
                }
                dbaVar.getClass();
                zhb zhbVar = (zhb) dbaVar.n;
                dbaVar.h.clear();
                dbaVar.b = null;
                dbaVar.c = false;
                zhbVar.b.setAllowDrawCursor(true);
                ohb ohbVar = zhbVar.h;
                if (ohbVar != null) {
                    ohbVar.run();
                }
                if (zhbVar.P) {
                    zhbVar.fullScroll(130);
                    zhbVar.P = false;
                    return;
                }
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dbaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = dbaVar.h;
                zhb zhbVar2 = (zhb) dbaVar.n;
                arrayList2.clear();
                dbaVar.b = null;
                dbaVar.c = false;
                zhbVar2.b.setAllowDrawCursor(true);
                ohb ohbVar2 = zhbVar2.h;
                if (ohbVar2 != null) {
                    ohbVar2.run();
                }
                if (zhbVar2.P) {
                    zhbVar2.fullScroll(130);
                    zhbVar2.P = false;
                    return;
                }
                return;
        }
    }
}
