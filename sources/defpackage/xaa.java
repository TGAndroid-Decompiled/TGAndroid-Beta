package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class xaa extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final yaa c;

    public xaa(yaa yaaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = yaaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yaa yaaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    yaaVar.removeView((View) arrayList.get(i));
                }
                yaaVar.getClass();
                yaaVar.h.clear();
                yaaVar.b = null;
                yaaVar.c = false;
                ((zaa) yaaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    yaaVar.removeView((View) arrayList.get(i2));
                }
                yaaVar.h.clear();
                yaaVar.b = null;
                yaaVar.c = false;
                ((zaa) yaaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
