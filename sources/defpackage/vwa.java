package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
public final class vwa extends GestureDetector.SimpleOnGestureListener {
    public final View a;
    public final ArrayList b;
    public final wwa c;
    public final ll0 d;

    public vwa(ll0 ll0Var, View view, ArrayList arrayList, wwa wwaVar) {
        this.d = ll0Var;
        this.a = view;
        this.b = arrayList;
        this.c = wwaVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        View view = this.a;
        int scrollY = view.getScrollY() + ((int) motionEvent.getY());
        int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
        int paddingTop = scrollY - view.getPaddingTop();
        ll0 ll0Var = this.d;
        int i = x - ll0Var.b;
        int i2 = paddingTop - ll0Var.c;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((swa) obj).getBounds().contains(i, i2)) {
                ll0Var.a = true;
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ll0 ll0Var = this.d;
        if (ll0Var.a) {
            View view = this.a;
            view.playSoundEffect(0);
            ll0Var.a = false;
            int scrollY = view.getScrollY() + ((int) motionEvent.getY());
            int x = ((int) motionEvent.getX()) - view.getPaddingLeft();
            int paddingTop = scrollY - view.getPaddingTop();
            int i = x - ll0Var.b;
            int i2 = paddingTop - ll0Var.c;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                swa swaVar = (swa) obj;
                if (swaVar.getBounds().contains(i, i2)) {
                    this.c.d(swaVar, i, i2);
                    return true;
                }
            }
        }
        return false;
    }
}
