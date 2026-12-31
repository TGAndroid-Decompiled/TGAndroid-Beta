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
public class zs4 extends ScrollView {
    public final int a;
    public final bm6 b;
    public final ArrayList c;
    public final ys4 d;
    public int e;
    public ws4 f;
    public boolean h;
    public int n;

    public zs4(Context context, int i) {
        super(context);
        this.b = new bm6();
        this.c = new ArrayList();
        this.a = i;
        ys4 ys4Var = new ys4(this, context);
        this.d = ys4Var;
        setVerticalScrollBarEnabled(false);
        addView(ys4Var, g2i.c(-2.0f, -1));
    }

    public void a(sg5 sg5Var) {
        ys4 ys4Var = this.d;
        ArrayList arrayList = ys4Var.c;
        zs4 zs4Var = ys4Var.r;
        zs4Var.c.add(sg5Var);
        if (!sg5Var.d) {
            zs4Var.b.k(sg5Var.getUid(), sg5Var);
        }
        AnimatorSet animatorSet = ys4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ys4Var.a.setupEndValues();
            ys4Var.a.cancel();
        }
        ys4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ys4Var.a = animatorSet2;
        animatorSet2.addListener(new xs4(ys4Var, (byte) 1));
        ys4Var.a.setDuration(150L);
        ys4Var.d = sg5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(ys4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ys4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ys4Var.d, View.ALPHA, 0.0f, 1.0f));
        ys4Var.addView(sg5Var);
    }

    public void b() {
        ys4 ys4Var = this.d;
        ArrayList arrayList = ys4Var.c;
        zs4 zs4Var = ys4Var.r;
        zs4Var.h = true;
        ArrayList arrayList2 = zs4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = ys4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((sg5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = ys4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ys4Var.a.setupEndValues();
            ys4Var.a.cancel();
        }
        ys4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ys4Var.a = animatorSet2;
        animatorSet2.addListener(new w5(ys4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            sg5 sg5Var = (sg5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(sg5Var, View.ALPHA, 1.0f, 0.0f));
        }
        ys4Var.requestLayout();
    }

    public void c(sg5 sg5Var) {
        ys4 ys4Var = this.d;
        ArrayList arrayList = ys4Var.e;
        ArrayList arrayList2 = ys4Var.c;
        zs4 zs4Var = ys4Var.r;
        zs4Var.h = true;
        if (!sg5Var.d) {
            zs4Var.b.l(sg5Var.getUid());
        }
        zs4Var.c.remove(sg5Var);
        sg5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ys4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ys4Var.a.cancel();
        }
        ys4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ys4Var.a = animatorSet2;
        animatorSet2.addListener(new w5(ys4Var, sg5Var, (byte) 24));
        ys4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(sg5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(sg5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(sg5Var, View.ALPHA, 1.0f, 0.0f));
        ys4Var.requestLayout();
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
        rect.top = dd8.v(20.0f, this.n, rect.top);
        rect.bottom = dd8.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(ws4 ws4Var) {
        this.f = ws4Var;
    }
}
