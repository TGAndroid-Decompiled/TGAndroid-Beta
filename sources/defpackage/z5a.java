package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public abstract class z5a extends lc9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final x6a m3;

    public z5a(x6a x6aVar, Context context) {
        super(context, null);
        this.m3 = x6aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(ol.M(4.0f));
        uub.l(this, 20, wtb.i6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((y5a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    @Override
    public final boolean L0(android.view.View r1, float r2, float r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z5a.L0(android.view.View, float, float):boolean");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        ImageReceiver imageReceiver;
        y5a y5aVar;
        int i;
        View view;
        int top;
        float interpolation;
        float f;
        float f2;
        Paint paint;
        ArrayList arrayList3;
        ImageReceiver imageReceiver2;
        boolean z2;
        float f3;
        boolean z3;
        float f4;
        Canvas canvas2 = canvas;
        if (getVisibility() == 0) {
            this.k3 = false;
            int saveCount = canvas2.getSaveCount();
            x6a x6aVar = this.m3;
            int i2 = x6aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    lv2 lv2Var = this.n2;
                    if (lv2Var != null) {
                        lv2Var.accept(canvas2);
                    }
                    this.C1.draw(canvas2);
                    canvas2.restore();
                }
            }
            int i4 = 0;
            while (true) {
                sparseArray = this.f3;
                int size = sparseArray.size();
                arrayList = this.g3;
                if (i4 >= size) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i4);
                arrayList4.clear();
                arrayList.add(arrayList4);
                i4++;
            }
            sparseArray.clear();
            if (x6aVar.R1 > 0 && SystemClock.elapsedRealtime() - x6aVar.R1 < x6aVar.e() && x6aVar.O1 != null && x6aVar.P1 >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof g6a) {
                        g6a g6aVar = (g6a) childAt;
                        x6a x6aVar2 = g6aVar.W;
                        int i6 = x6aVar2.a0;
                        if (g6aVar.isPressed()) {
                            float f5 = g6aVar.O;
                            if (f5 != 1.0f && i6 != i3) {
                                g6aVar.O = Utilities.i(f5 + 0.16f, 1.0f, 0.0f);
                                g6aVar.invalidate();
                            }
                        }
                        int i7 = g6aVar.c;
                        if (x6aVar.y1) {
                            top = (int) childAt.getY();
                        } else {
                            top = childAt.getTop();
                        }
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                        canvas2.save();
                        canvas2.translate(g6aVar.getX(), g6aVar.getY());
                        if (g6aVar.x != null) {
                            p5b collectionParticles = x6aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, g6aVar.getWidth(), g6aVar.getHeight());
                            if (!z5) {
                                collectionParticles.d();
                                z2 = true;
                            } else {
                                z2 = z5;
                            }
                            canvas2.save();
                            if (i7 % 6 == 2) {
                                f3 = -1.0f;
                                f4 = -1.0f;
                                z3 = z2;
                            } else {
                                f3 = 1.0f;
                                z3 = z2;
                                f4 = 1.0f;
                            }
                            view = childAt;
                            canvas2.scale(f4, f3, g6aVar.getWidth() / 2.0f, g6aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, g6aVar.getWidth() / 2.0f, g6aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, g6aVar.x.intValue());
                            canvas2.restore();
                            z4 = z3;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = g6aVar.M;
                        if ((z6 || g6aVar.N || g6aVar.T > 0.0f) && !g6aVar.b) {
                            if (z6 || g6aVar.N) {
                                float f6 = g6aVar.S;
                                if (f6 < 1.0f) {
                                    g6aVar.S = ((1000.0f / ol.r) / 240.0f) + f6;
                                    invalidate();
                                }
                            }
                            if (!g6aVar.M && !g6aVar.N) {
                                float f7 = g6aVar.S;
                                if (f7 > 0.0f) {
                                    g6aVar.S = f7 - ((1000.0f / ol.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            if (g6aVar.M) {
                                interpolation = j63.h.getInterpolation(g6aVar.S);
                            } else {
                                interpolation = 1.0f - j63.h.getInterpolation(1.0f - g6aVar.S);
                            }
                            g6aVar.T = Utilities.i(interpolation, 1.0f, 0.0f);
                            if (i6 == 6) {
                                f = 1.5f;
                            } else {
                                f = 1.0f;
                            }
                            int M = ol.M(f);
                            if (i6 == 6) {
                                f2 = 6.0f;
                            } else {
                                f2 = 4.0f;
                            }
                            int M2 = ol.M(f2);
                            RectF rectF = ol.P;
                            rectF.set(0.0f, 0.0f, g6aVar.getMeasuredWidth(), g6aVar.getMeasuredHeight());
                            float f8 = M;
                            rectF.inset(f8, f8);
                            if (!g6aVar.a) {
                                Drawable drawable = g6aVar.F;
                                if (!(drawable instanceof dm) || !((dm) drawable).c()) {
                                    paint = x6aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (g6aVar.getAlpha() * alpha * g6aVar.T));
                                    float f9 = M2;
                                    canvas2.drawRoundRect(rectF, f9, f9, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = x6aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (g6aVar.getAlpha() * alpha2 * g6aVar.T));
                            float f92 = M2;
                            canvas2.drawRoundRect(rectF, f92, f92, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (g6aVar.getBackground() != null) {
                            g6aVar.getBackground().setBounds((int) g6aVar.getX(), (int) g6aVar.getY(), g6aVar.getWidth() + ((int) g6aVar.getX()), g6aVar.getHeight() + ((int) g6aVar.getY()));
                            g6aVar.getBackground().setAlpha((int) (g6aVar.getAlpha() * 255.0f));
                            g6aVar.getBackground().draw(canvas2);
                            g6aVar.getBackground().setAlpha(255);
                        }
                        if (arrayList5 == null) {
                            if (!arrayList.isEmpty()) {
                                arrayList3 = (ArrayList) ig4.l(1, arrayList);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            sparseArray.put(top, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(g6aVar);
                        f6a f6aVar = g6aVar.K;
                        if (f6aVar != null && f6aVar.getVisibility() == 0 && g6aVar.K.getImageReceiver() == null && (imageReceiver2 = g6aVar.r) != null) {
                            g6aVar.K.setImageReceiver(imageReceiver2);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z && view != null && RecyclerView.S(view) == x6aVar.P1 - 1) {
                        float interpolation2 = j63.g.getInterpolation(yze.a(((float) (SystemClock.elapsedRealtime() - x6aVar.R1)) / 200.0f, 0.0f, 1.0f));
                        if (interpolation2 < 1.0f) {
                            float f10 = 1.0f - interpolation2;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f10 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f11 = (f10 * 0.5f) + 0.5f;
                            canvas2.scale(f11, f11, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            x6aVar.O1.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    i5 = i + 1;
                    z4 = z7;
                    i3 = 14;
                }
            }
            ArrayList arrayList6 = this.j3;
            arrayList6.clear();
            ArrayList arrayList7 = this.i3;
            arrayList6.addAll(arrayList7);
            arrayList7.clear();
            long currentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                int size2 = sparseArray.size();
                arrayList2 = this.h3;
                if (i8 >= size2) {
                    break;
                }
                ArrayList arrayList8 = (ArrayList) sparseArray.valueAt(i8);
                g6a g6aVar2 = (g6a) arrayList8.get(0);
                int S = RecyclerView.S(g6aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 < arrayList6.size()) {
                        if (((y5a) arrayList6.get(i9)).N == S) {
                            y5aVar = (y5a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    } else {
                        y5aVar = null;
                        break;
                    }
                }
                if (y5aVar == null) {
                    if (!arrayList2.isEmpty()) {
                        y5aVar = (y5a) ig4.l(1, arrayList2);
                    } else {
                        y5aVar = new y5a(this);
                        y5aVar.l(7);
                    }
                    y5aVar.N = S;
                    y5aVar.e();
                }
                arrayList7.add(y5aVar);
                y5aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(g6aVar2.getLeft(), g6aVar2.getY());
                y5aVar.O = g6aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (g6aVar2.getLeft() << 1);
                int measuredHeight = g6aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    y5aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((y5a) arrayList6.get(i10));
                    ((y5a) arrayList6.get(i10)).P = null;
                    ((y5a) arrayList6.get(i10)).k();
                } else {
                    ((y5a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof g6a) {
                    g6a g6aVar3 = (g6a) childAt2;
                    f6a f6aVar2 = g6aVar3.K;
                    if (f6aVar2 != null && f6aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((g6aVar3.getX() + g6aVar3.getMeasuredWidth()) - g6aVar3.K.getMeasuredWidth()), (int) ((g6aVar3.getY() + g6aVar3.getMeasuredHeight()) - g6aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = g6aVar3.F;
                        if (drawable2 instanceof dm) {
                            imageReceiver = ((dm) drawable2).k;
                        } else {
                            imageReceiver = g6aVar3.h;
                        }
                        f6a f6aVar3 = g6aVar3.K;
                        if (!f6aVar3.h) {
                            f6aVar3.setImageReceiver(imageReceiver);
                        }
                        g6aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (g6aVar3.L != null) {
                        canvas2.save();
                        int M3 = ol.M(17.0f);
                        float f12 = M3;
                        canvas2.translate((int) ((g6aVar3.getX() + g6aVar3.getMeasuredWidth()) - f12), (int) ((g6aVar3.getY() + g6aVar3.getMeasuredHeight()) - f12));
                        g6aVar3.L.setBounds(0, 0, M3, M3);
                        g6aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != x6aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = lm5.c;
            if (runnable != null) {
                runnable.run();
                lm5.c = null;
            }
        }
    }

    @Override
    public final void invalidate() {
        if (lm5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override
    public final void m1() {
        if (lm5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x6a x6aVar = this.m3;
        if (this == x6aVar.i0) {
            x6aVar.W0.I();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x6a x6aVar = this.m3;
        if (this == x6aVar.i0) {
            x6aVar.W0.K();
        }
        G1(this.h3);
        G1(this.i3);
        G1(this.j3);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
