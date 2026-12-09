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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class zaa extends ScrollView implements fwb {
    public final gn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final iwb a;
    public final n7 b;
    public final int c;
    public final yaa d;
    public final ArrayList e;
    public mi5 f;
    public boolean h;
    public glc n;
    public int r;
    public final gn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public zaa(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.e = new ArrayList();
        t63 t63Var = t63.h;
        this.s = new gn(this, 0L, 300L, t63Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new gn(this, 0L, 300L, t63Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = iwbVar;
        setVerticalScrollBarEnabled(false);
        int x0 = nwb.x0(null, nwb.d6, false);
        this.r = x0;
        bm.x3(this, x0);
        yaa yaaVar = new yaa(this, context);
        this.d = yaaVar;
        addView(yaaVar, k1f.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        lxb.l(n7Var, 34, nwb.Mi, iwbVar);
        lxb.X(n7Var, nwb.G6, iwbVar);
        int i2 = nwb.Ni;
        lxb.l(n7Var, 30, i2, iwbVar);
        lxb.l(n7Var, 36, i2, iwbVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | 176);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n7Var.setGravity(i | 16);
        yaaVar.addView(n7Var);
        n7Var.setHintText(kh6.M0(2131745500, null));
        this.c = (int) n7Var.getPaint().measureText(kh6.M0(2131745500, null));
        n7Var.addTextChangedListener(new sl6(this, (byte) 14));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (!this.e.contains(view)) {
            return;
        }
        mi5 mi5Var = (mi5) view;
        if (mi5Var.E) {
            this.f = null;
            yaa yaaVar = this.d;
            zaa zaaVar = (zaa) yaaVar.n;
            zaaVar.I = true;
            zaaVar.e.remove(mi5Var);
            mi5Var.setOnClickListener(null);
            yaaVar.c();
            yaaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            yaaVar.b = animatorSet;
            animatorSet.addListener(new qj8((Object) yaaVar, (Object) mi5Var, (byte) 16));
            ArrayList arrayList = yaaVar.h;
            arrayList.clear();
            arrayList.add(mi5Var);
            ArrayList arrayList2 = yaaVar.d;
            arrayList2.clear();
            yaaVar.e.clear();
            arrayList2.add(mi5Var);
            ArrayList arrayList3 = yaaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(mi5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(mi5Var, View.ALPHA, 1.0f, 0.0f));
            yaaVar.requestLayout();
            hashSet.remove(Long.valueOf(mi5Var.getUid()));
            runnable.run();
            return;
        }
        mi5 mi5Var2 = this.f;
        if (mi5Var2 != null) {
            mi5Var2.a();
            this.f = null;
        }
        this.f = mi5Var;
        mi5Var.b();
    }

    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        xi7 xi7Var;
        TLRPC.TL_help_country tL_help_country;
        ArrayList arrayList3 = arrayList;
        xi7 s1 = xi7.s1(njc.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            mi5 mi5Var = (mi5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(mi5Var.getUid()))) {
                arrayList4.add(mi5Var);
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
                    if (((mi5) arrayList2.get(i3)).getUid() == longValue) {
                        xi7Var = s1;
                        break;
                    }
                    i3++;
                } else {
                    if (longValue >= 0) {
                        M0 = s1.X1(l);
                    } else {
                        M0 = s1.M0(Long.valueOf(-longValue));
                    }
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country2 = (TLRPC.TL_help_country) obj;
                            xi7Var = s1;
                            if (tL_help_country2.default_name.hashCode() == longValue) {
                                tL_help_country = tL_help_country2;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = xi7Var;
                            }
                        }
                    }
                    xi7Var = s1;
                    tL_help_country = M0;
                    if (tL_help_country != null) {
                        mi5 mi5Var2 = new mi5(getContext(), tL_help_country, null, true, this.a);
                        mi5Var2.setOnClickListener(new n15(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(mi5Var2);
                    }
                }
            }
            arrayList3 = arrayList;
            s1 = xi7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            yaa yaaVar = this.d;
            ArrayList arrayList6 = yaaVar.e;
            ArrayList arrayList7 = yaaVar.d;
            ArrayList arrayList8 = yaaVar.f;
            zaa zaaVar = (zaa) yaaVar.n;
            zaaVar.I = true;
            ArrayList arrayList9 = zaaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = yaaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((mi5) arrayList4.get(i5)).setOnClickListener(null);
            }
            yaaVar.c();
            if (z) {
                yaaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                yaaVar.b = animatorSet;
                animatorSet.addListener(new xaa(yaaVar, arrayList4, (byte) 0));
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
                    mi5 mi5Var3 = (mi5) arrayList4.get(i6);
                    arrayList6.add(mi5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(mi5Var3, property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(mi5Var3, property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(mi5Var3, property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    mi5 mi5Var4 = (mi5) arrayList5.get(i7);
                    arrayList7.add(mi5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(mi5Var4, property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(mi5Var4, property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(mi5Var4, property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    yaaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                yaaVar.b = null;
                i = 0;
                yaaVar.c = false;
                zaaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                yaaVar.addView((View) arrayList5.get(i9));
            }
            yaaVar.requestLayout();
        }
        this.b.setOnKeyListener(new waa(this, hashSet, runnable));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int scrollY;
        float scrollY2 = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY2, getWidth(), getHeight() + scrollY, 255, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY2);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY2, getWidth(), bm.M(8.0f) + scrollY, paint);
        float d2 = this.E.d(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + scrollY) - bm.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + scrollY) - bm.M(8.0f), getWidth(), getHeight() + scrollY, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), Integer.MIN_VALUE));
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = op9.w(20.0f, this.J, rect.top);
        rect.bottom = op9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        yaa yaaVar = this.d;
        if (yaaVar != null) {
            yaaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(glc glcVar) {
        this.n = glcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = nwb.x0(null, nwb.d6, false);
            int i = this.r;
            if (i != 0 && x0 != i) {
                this.r = x0;
                bm.x3(this, x0);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
