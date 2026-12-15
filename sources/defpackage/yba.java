package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class yba extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final zba c;

    public yba(zba zbaVar, ArrayList arrayList, byte b) {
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
                zbaVar.h.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                ((aca) zbaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zbaVar.removeView((View) arrayList.get(i2));
                }
                zbaVar.h.clear();
                zbaVar.b = null;
                zbaVar.c = false;
                ((aca) zbaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
