package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class z14 extends bn9 {
    public static final int s3 = 0;
    public f87 j3;
    public boolean k3;
    public float l3;
    public float m3;
    public boolean n3;
    public final SparseArray o3;
    public final ArrayList p3;
    public final lq q3;
    public final PorterDuffColorFilter r3;

    public z14(Context context) {
        super(context, null);
        this.n3 = false;
        this.o3 = new SparseArray();
        this.p3 = new ArrayList();
        this.q3 = new lq(this, (byte) 4);
        this.r3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void G1(int i, int i2) {
        int i3;
        if (this.j3 != null && (getLayoutManager() instanceof tg5)) {
            tg5 tg5Var = (tg5) getLayoutManager();
            View m = tg5Var.m(i);
            int K0 = tg5Var.K0();
            if ((m == null && Math.abs(i - K0) > tg5Var.J * 9.0f) || !hwa.c()) {
                f87 f87Var = this.j3;
                if (tg5Var.K0() < i) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                f87Var.b = i3;
                this.j3.d(i, i2, false, false);
                return;
            }
            x14 x14Var = new x14((byte) 0, getContext(), this);
            x14Var.a = i;
            x14Var.p = i2;
            tg5Var.v0(x14Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        lq lqVar;
        ArrayList arrayList2;
        rm rmVar;
        ImageReceiver imageReceiver;
        int top;
        ArrayList arrayList3;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        float f = 0.0f;
        canvas.clipRect(0.0f, this.l3, getWidth(), this.m3);
        if (!this.k3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.I1;
        if (!rect.isEmpty()) {
            this.F1.setBounds(rect);
            canvas.save();
            lx2 lx2Var = this.q2;
            if (lx2Var != null) {
                lx2Var.accept(canvas);
            }
            this.F1.draw(canvas);
            canvas.restore();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.o3;
            int size = sparseArray.size();
            arrayList = this.p3;
            if (i3 >= size) {
                break;
            }
            ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
            arrayList4.clear();
            arrayList.add(arrayList4);
            i3++;
        }
        sparseArray.clear();
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= getChildCount()) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof y14) {
                y14 y14Var = (y14) childAt;
                if (y14Var.getY() < this.m3 && y14Var.getY() + y14Var.getHeight() > this.l3) {
                    if (this.n3) {
                        top = (int) y14Var.getY();
                    } else {
                        top = y14Var.getTop();
                    }
                    ArrayList arrayList5 = (ArrayList) sparseArray.get(top);
                    if (arrayList5 == null) {
                        if (!arrayList.isEmpty()) {
                            arrayList3 = (ArrayList) nk4.n(1, arrayList);
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        arrayList5 = arrayList3;
                        sparseArray.put(top, arrayList5);
                    }
                    arrayList5.add(y14Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            lqVar = this.q3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList6 = (ArrayList) sparseArray.valueAt(i5);
            y14 y14Var2 = (y14) arrayList6.get(i2);
            lqVar.c = arrayList6;
            canvas.save();
            canvas.translate(y14Var2.getLeft(), y14Var2.getY());
            lqVar.b = y14Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (y14Var2.getLeft() << i);
            int measuredHeight = y14Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((z14) lqVar.d).r3;
                if (((ArrayList) lqVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) lqVar.c).size();
                        arrayList2 = (ArrayList) lqVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        y14 y14Var3 = (y14) arrayList2.get(i6);
                        y14Var3.getClass();
                        rm rmVar2 = y14Var3.d;
                        if (rmVar2 != null) {
                            imageReceiver = rmVar2.k;
                        } else {
                            imageReceiver = y14Var3.f;
                        }
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(y14Var3.getAlpha());
                            rm rmVar3 = y14Var3.d;
                            if (rmVar3 != null) {
                                rmVar3.setColorFilter(porterDuffColorFilter);
                            }
                            y14Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                y14Var3.n.x().R(currentTimeMillis);
                            }
                            if (y14Var3.n.l() != null) {
                                y14Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-lqVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) lqVar.c).size()) {
                            y14 y14Var4 = (y14) ((ArrayList) lqVar.c).get(i7);
                            y14Var4.getClass();
                            float scale = y14Var4.getScale();
                            float alpha2 = y14Var4.getAlpha() * alpha;
                            Rect rect2 = cm.Q;
                            int i8 = i7;
                            rect2.set(y14Var4.getPaddingLeft() + ((int) y14Var4.getX()), y14Var4.getPaddingTop(), (y14Var4.getWidth() + ((int) y14Var4.getX())) - y14Var4.getPaddingRight(), y14Var4.getHeight() - y14Var4.getPaddingBottom());
                            rm rmVar4 = y14Var4.d;
                            if (rmVar4 != null) {
                                rmVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = y14Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.i0(rect2);
                            }
                            if (porterDuffColorFilter != null && (rmVar = y14Var4.d) != null) {
                                rmVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                lq.k(canvas, rmVar4, y14Var4, alpha2);
                                canvas.restore();
                            } else {
                                lq.k(canvas, rmVar4, y14Var4, alpha2);
                            }
                            i7 = i8 + 1;
                        }
                        canvas.restore();
                    }
                }
            }
            canvas.restore();
            i5++;
            i2 = 0;
            f = 0.0f;
            i = 1;
        }
        lqVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof y14) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
                canvas.save();
                canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                childAt2.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
        canvas.restoreToCount(saveCount);
    }

    @Override
    public final void setLayoutManager(nn9 nn9Var) {
        super.setLayoutManager(nn9Var);
        this.j3 = null;
        if (nn9Var instanceof ug6) {
            f87 f87Var = new f87(this, (ug6) nn9Var);
            this.j3 = f87Var;
            f87Var.i = new w14(this, (byte) 0);
            f87Var.h = new b04(this, (byte) 1);
        }
    }
}
