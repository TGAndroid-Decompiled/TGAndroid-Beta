package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class wca extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final xca c;

    public wca(xca xcaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = xcaVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xca xcaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    xcaVar.removeView((View) arrayList.get(i));
                }
                xcaVar.getClass();
                xcaVar.h.clear();
                xcaVar.b = null;
                xcaVar.c = false;
                ((yca) xcaVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    xcaVar.removeView((View) arrayList.get(i2));
                }
                xcaVar.h.clear();
                xcaVar.b = null;
                xcaVar.c = false;
                ((yca) xcaVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
