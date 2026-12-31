package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;
public final class w6a extends AnimatorListenerAdapter {
    public final byte a;
    public final ArrayList b;
    public final x6a c;

    public w6a(x6a x6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = x6aVar;
        this.b = arrayList;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x6a x6aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    x6aVar.removeView((View) arrayList.get(i));
                }
                x6aVar.getClass();
                x6aVar.h.clear();
                x6aVar.b = null;
                x6aVar.c = false;
                ((y6a) x6aVar.n).b.setAllowDrawCursor(true);
                return;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    x6aVar.removeView((View) arrayList.get(i2));
                }
                x6aVar.h.clear();
                x6aVar.b = null;
                x6aVar.c = false;
                ((y6a) x6aVar.n).b.setAllowDrawCursor(true);
                return;
        }
    }
}
