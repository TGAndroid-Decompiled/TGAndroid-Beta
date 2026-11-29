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
public class xr4 extends ScrollView {
    public final int a;
    public final zj6 b;
    public final ArrayList c;
    public final wr4 d;
    public int e;
    public ur4 f;
    public boolean h;
    public int n;

    public xr4(Context context, int i) {
        super(context);
        this.b = new zj6();
        this.c = new ArrayList();
        this.a = i;
        wr4 wr4Var = new wr4(this, context);
        this.d = wr4Var;
        setVerticalScrollBarEnabled(false);
        addView(wr4Var, dve.c(-2.0f, -1));
    }

    public void a(te5 te5Var) {
        wr4 wr4Var = this.d;
        ArrayList arrayList = wr4Var.c;
        xr4 xr4Var = wr4Var.r;
        xr4Var.c.add(te5Var);
        if (!te5Var.d) {
            xr4Var.b.k(te5Var.getUid(), te5Var);
        }
        AnimatorSet animatorSet = wr4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            wr4Var.a.setupEndValues();
            wr4Var.a.cancel();
        }
        wr4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        wr4Var.a = animatorSet2;
        animatorSet2.addListener(new vr4(wr4Var, (byte) 1));
        wr4Var.a.setDuration(150L);
        wr4Var.d = te5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(wr4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(wr4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(wr4Var.d, View.ALPHA, 0.0f, 1.0f));
        wr4Var.addView(te5Var);
    }

    public void b() {
        wr4 wr4Var = this.d;
        ArrayList arrayList = wr4Var.c;
        xr4 xr4Var = wr4Var.r;
        xr4Var.h = true;
        ArrayList arrayList2 = xr4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = wr4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((te5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = wr4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            wr4Var.a.setupEndValues();
            wr4Var.a.cancel();
        }
        wr4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        wr4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(wr4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            te5 te5Var = (te5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(te5Var, View.ALPHA, 1.0f, 0.0f));
        }
        wr4Var.requestLayout();
    }

    public void c(te5 te5Var) {
        wr4 wr4Var = this.d;
        ArrayList arrayList = wr4Var.e;
        ArrayList arrayList2 = wr4Var.c;
        xr4 xr4Var = wr4Var.r;
        xr4Var.h = true;
        if (!te5Var.d) {
            xr4Var.b.l(te5Var.getUid());
        }
        xr4Var.c.remove(te5Var);
        te5Var.setOnClickListener(null);
        AnimatorSet animatorSet = wr4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            wr4Var.a.cancel();
        }
        wr4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        wr4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(wr4Var, te5Var, (byte) 22));
        wr4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(te5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(te5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(te5Var, View.ALPHA, 1.0f, 0.0f));
        wr4Var.requestLayout();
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
        rect.top = mk9.w(20.0f, this.n, rect.top);
        rect.bottom = mk9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(ur4 ur4Var) {
        this.f = ur4Var;
    }
}
