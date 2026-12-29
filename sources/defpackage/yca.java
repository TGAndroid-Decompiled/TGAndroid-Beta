package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class yca extends ScrollView implements rle {
    public final sn H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public final ule a;
    public final l7 b;
    public final int c;
    public final xca d;
    public final ArrayList e;
    public rj5 f;
    public boolean h;
    public ubf n;
    public int r;
    public final sn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public yca(Context context, ule uleVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        i63 i63Var = i63.h;
        this.s = new sn(this, 0L, 300L, i63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new sn(this, 0L, 300L, i63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = uleVar;
        setVerticalScrollBarEnabled(false);
        int v0 = yle.v0(null, yle.X5, false);
        this.r = v0;
        nm.z3(this, v0);
        xca xcaVar = new xca(this, context);
        this.d = xcaVar;
        addView(xcaVar, euh.c(-2.0f, -1));
        l7 l7Var = new l7((byte) 6, context, this);
        this.b = l7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            l7Var.setRevealOnFocusHint(false);
        }
        l7Var.setTextSize(1, 16.0f);
        ane.l(l7Var, 34, yle.Gi, uleVar);
        ane.X(l7Var, yle.A6, uleVar);
        int i2 = yle.Hi;
        ane.l(l7Var, 30, i2, uleVar);
        ane.l(l7Var, 36, i2, uleVar);
        l7Var.setCursorWidth(1.5f);
        l7Var.setInputType(l7Var.getInputType() | 176);
        l7Var.setSingleLine(true);
        l7Var.setBackgroundDrawable(null);
        l7Var.setVerticalScrollBarEnabled(false);
        l7Var.setHorizontalScrollBarEnabled(false);
        l7Var.setTextIsSelectable(false);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setImeOptions(268435462);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        l7Var.setGravity(i | 16);
        xcaVar.addView(l7Var);
        l7Var.setHintText(fj6.M0(2131745365, null));
        this.c = (int) l7Var.getPaint().measureText(fj6.M0(2131745365, null));
        l7Var.addTextChangedListener(new i25(this, (byte) 21));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (!this.e.contains(view)) {
            return;
        }
        rj5 rj5Var = (rj5) view;
        if (rj5Var.H) {
            this.f = null;
            xca xcaVar = this.d;
            yca ycaVar = (yca) xcaVar.n;
            ycaVar.L = true;
            ycaVar.e.remove(rj5Var);
            rj5Var.setOnClickListener(null);
            xcaVar.c();
            xcaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            xcaVar.b = animatorSet;
            animatorSet.addListener(new wa8((Object) xcaVar, (Object) rj5Var, (byte) 18));
            ArrayList arrayList = xcaVar.h;
            arrayList.clear();
            arrayList.add(rj5Var);
            ArrayList arrayList2 = xcaVar.d;
            arrayList2.clear();
            xcaVar.e.clear();
            arrayList2.add(rj5Var);
            ArrayList arrayList3 = xcaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(rj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(rj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(rj5Var, View.ALPHA, 1.0f, 0.0f));
            xcaVar.requestLayout();
            hashSet.remove(Long.valueOf(rj5Var.getUid()));
            runnable.run();
            return;
        }
        rj5 rj5Var2 = this.f;
        if (rj5Var2 != null) {
            rj5Var2.a();
            this.f = null;
        }
        this.f = rj5Var;
        rj5Var.b();
    }

    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        Object O0;
        mk7 mk7Var;
        nbd nbdVar;
        ArrayList arrayList3 = arrayList;
        mk7 w1 = mk7.w1(t9f.w0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            rj5 rj5Var = (rj5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(rj5Var.getUid()))) {
                arrayList4.add(rj5Var);
            }
            i2++;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList2.size()) {
                    if (((rj5) arrayList2.get(i3)).getUid() == longValue) {
                        mk7Var = w1;
                        break;
                    }
                    i3++;
                } else {
                    if (longValue >= 0) {
                        O0 = w1.b2(l);
                    } else {
                        O0 = w1.O0(Long.valueOf(-longValue));
                    }
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList3.get(i4);
                            i4++;
                            nbd nbdVar2 = (nbd) obj;
                            mk7Var = w1;
                            if (nbdVar2.default_name.hashCode() == longValue) {
                                nbdVar = nbdVar2;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                w1 = mk7Var;
                            }
                        }
                    }
                    mk7Var = w1;
                    nbdVar = O0;
                    if (nbdVar != null) {
                        rj5 rj5Var2 = new rj5(getContext(), nbdVar, null, true, this.a);
                        rj5Var2.setOnClickListener(new l35(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(rj5Var2);
                    }
                }
            }
            arrayList3 = arrayList;
            w1 = mk7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            xca xcaVar = this.d;
            ArrayList arrayList6 = xcaVar.e;
            ArrayList arrayList7 = xcaVar.d;
            ArrayList arrayList8 = xcaVar.f;
            yca ycaVar = (yca) xcaVar.n;
            ycaVar.L = true;
            ArrayList arrayList9 = ycaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = xcaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((rj5) arrayList4.get(i5)).setOnClickListener(null);
            }
            xcaVar.c();
            if (z) {
                xcaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                xcaVar.b = animatorSet;
                animatorSet.addListener(new wca(xcaVar, arrayList4, (byte) 0));
                arrayList8.clear();
                arrayList7.clear();
                arrayList6.clear();
                int i6 = 0;
                while (true) {
                    int size2 = arrayList4.size();
                    property = View.ALPHA;
                    property2 = View.SCALE_Y;
                    property3 = View.SCALE_X;
                    if (i6 >= size2) {
                        break;
                    }
                    rj5 rj5Var3 = (rj5) arrayList4.get(i6);
                    arrayList6.add(rj5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(rj5Var3, property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(rj5Var3, property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(rj5Var3, property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    rj5 rj5Var4 = (rj5) arrayList5.get(i7);
                    arrayList7.add(rj5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(rj5Var4, property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(rj5Var4, property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(rj5Var4, property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    xcaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                xcaVar.b = null;
                i = 0;
                xcaVar.c = false;
                ycaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                xcaVar.addView((View) arrayList5.get(i9));
            }
            xcaVar.requestLayout();
        }
        this.b.setOnKeyListener(new vca(this, hashSet, runnable));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), nm.M(8.0f) + scrollY, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - nm.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - nm.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = y69.v(20.0f, this.M, rect.top);
        rect.bottom = y69.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        xca xcaVar = this.d;
        if (xcaVar != null) {
            xcaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(ubf ubfVar) {
        this.n = ubfVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = yle.v0(null, yle.X5, false);
            int i = this.r;
            if (i != 0 && v0 != i) {
                this.r = v0;
                nm.z3(this, v0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
