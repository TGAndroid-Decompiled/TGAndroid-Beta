package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import java.util.ArrayList;
public class wt4 extends ScrollView {
    public final int a;
    public final lm6 b;
    public final ArrayList c;
    public final vt4 d;
    public int e;
    public tt4 f;
    public boolean h;
    public int n;

    public wt4(Context context, int i) {
        super(context);
        this.b = new lm6();
        this.c = new ArrayList();
        this.a = i;
        vt4 vt4Var = new vt4(this, context);
        this.d = vt4Var;
        setVerticalScrollBarEnabled(false);
        addView(vt4Var, j0f.c(-2.0f, -1));
    }

    public void a(ch5 ch5Var) {
        vt4 vt4Var = this.d;
        ArrayList arrayList = vt4Var.c;
        wt4 wt4Var = vt4Var.r;
        wt4Var.c.add(ch5Var);
        if (!ch5Var.d) {
            wt4Var.b.k(ch5Var.getUid(), ch5Var);
        }
        AnimatorSet animatorSet = vt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            vt4Var.a.setupEndValues();
            vt4Var.a.cancel();
        }
        vt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        vt4Var.a = animatorSet2;
        animatorSet2.addListener(new ut4(vt4Var, (byte) 1));
        vt4Var.a.setDuration(150L);
        vt4Var.d = ch5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(vt4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(vt4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(vt4Var.d, View.ALPHA, 0.0f, 1.0f));
        vt4Var.addView(ch5Var);
    }

    public void b() {
        vt4 vt4Var = this.d;
        ArrayList arrayList = vt4Var.c;
        wt4 wt4Var = vt4Var.r;
        wt4Var.h = true;
        ArrayList arrayList2 = wt4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = vt4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ch5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = vt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            vt4Var.a.setupEndValues();
            vt4Var.a.cancel();
        }
        vt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        vt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(vt4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ch5 ch5Var = (ch5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ch5Var, View.ALPHA, 1.0f, 0.0f));
        }
        vt4Var.requestLayout();
    }

    public void c(ch5 ch5Var) {
        vt4 vt4Var = this.d;
        ArrayList arrayList = vt4Var.e;
        ArrayList arrayList2 = vt4Var.c;
        wt4 wt4Var = vt4Var.r;
        wt4Var.h = true;
        if (!ch5Var.d) {
            wt4Var.b.l(ch5Var.getUid());
        }
        wt4Var.c.remove(ch5Var);
        ch5Var.setOnClickListener(null);
        AnimatorSet animatorSet = vt4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            vt4Var.a.cancel();
        }
        vt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        vt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(vt4Var, ch5Var, (byte) 22));
        vt4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(ch5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ch5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ch5Var, View.ALPHA, 1.0f, 0.0f));
        vt4Var.requestLayout();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float f = this.e;
        float y = motionEvent.getY();
        if (action == 0 && y > f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewGroup getSpansContainer() {
        return this.d;
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.h) {
            this.h = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = io9.v(20.0f, this.n, rect.top);
        rect.bottom = io9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(tt4 tt4Var) {
        this.f = tt4Var;
    }
}
