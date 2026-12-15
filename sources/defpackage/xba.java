package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class xba extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final yba c;

    public xba(yba ybaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ybaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yba ybaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    ybaVar.removeView((View) arrayList.get(i));
                }
                ybaVar.getClass();
                ybaVar.h.clear();
                ybaVar.b = null;
                ybaVar.c = false;
                ((zba) ybaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ybaVar.removeView((View) arrayList.get(i2));
                }
                ybaVar.h.clear();
                ybaVar.b = null;
                ybaVar.c = false;
                ((zba) ybaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
