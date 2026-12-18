package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class z34 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final o97 h;
    public final hn n;
    public ImageReceiver r;
    public boolean s;
    public final hn w;
    public final h44 x;

    public z34(h44 h44Var, Context context) {
        super(context);
        this.x = h44Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        ?? obj = new Object();
        obj.b = this;
        this.h = obj;
        i83 i83Var = i83.h;
        this.n = new hn(this, 0L, 350L, i83Var);
        this.w = new hn(this, 0L, 320L, i83Var);
    }

    public final void a() {
        cn[] cnVarArr;
        h44 h44Var = this.x;
        gx gxVar = h44Var.p1;
        if (gxVar == null) {
            cnVarArr = new cn[0];
        } else {
            cn[] cnVarArr2 = new cn[gxVar.getChildCount()];
            for (int i = 0; i < gxVar.getChildCount(); i++) {
                View childAt = gxVar.getChildAt(i);
                if (childAt instanceof a44) {
                    cnVarArr2[i] = ((a44) childAt).a;
                }
            }
            cnVarArr = cnVarArr2;
        }
        h44Var.k1 = cn.update(3, this, cnVarArr, h44Var.k1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        boolean z2;
        int i;
        SparseArray sparseArray;
        ArrayList arrayList;
        o97 o97Var;
        ql2 ql2Var;
        SparseArray sparseArray2;
        long j;
        im imVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        float f5;
        cn cnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        z34 z34Var = this;
        h44 h44Var = z34Var.x;
        ql2 ql2Var2 = h44Var.y1;
        gx gxVar = h44Var.p1;
        if (!z34Var.d) {
            return;
        }
        int u0 = j6c.u0(j6c.b5, h44Var.K0);
        Paint paint = z34Var.a;
        paint.setColor(u0);
        j6c.m(paint);
        z34Var.b.reset();
        float x0 = h44Var.x0();
        if (x0 <= h44Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float d = z34Var.n.d(z);
        float f6 = 0.0f;
        float U1 = cm.U1(x0, 0.0f, d);
        if (z34Var.r != null) {
            float M = cm.M(140.0f);
            float M2 = cm.M(20.0f);
            if (U1 < M + M2) {
                z34Var.s = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            z34Var.r.setAlpha(z34Var.w.d(z34Var.s));
            int i2 = (z34Var.r.getAlpha() > 0.0f ? 1 : (z34Var.r.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = z34Var.r;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                float f7 = alpha / 2.0f;
                z34Var.r.h0((z34Var.getWidth() / 2.0f) - f7, ((U1 - M2) - (M / 2.0f)) - f7, alpha, alpha);
                z34Var.r.g(canvas);
            } else {
                imageReceiver.J();
                z34Var.r = null;
            }
        } else {
            f = 20.0f;
            f2 = 2.0f;
        }
        float f8 = 1.0f;
        float M3 = cm.M((1.0f - d) * 14.0f);
        RectF rectF = cm.P;
        rectF.set(z34Var.getPaddingLeft(), U1, z34Var.getWidth() - z34Var.getPaddingRight(), z34Var.getBottom() + M3);
        z34Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
        canvas.drawPath(z34Var.b, paint);
        if (d > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = z34Var.c;
        if (bool == null || z2 != bool.booleanValue()) {
            z34Var.c = Boolean.valueOf(z2);
            h44Var.E0(z2);
        }
        j6c.q0.setColor(j6c.u0(j6c.rj, h44Var.K0));
        j6c.q0.setAlpha((int) (dff.a(U1 / cm.M(f), 0.0f, 1.0f) * j6c.q0.getAlpha()));
        int M4 = cm.M(36.0f);
        float M5 = U1 + cm.M(10.0f);
        rectF.set((z34Var.getMeasuredWidth() - M4) / 2, M5, (z34Var.getMeasuredWidth() + M4) / 2, cm.M(4.0f) + M5);
        canvas.drawRoundRect(rectF, cm.M(f2), cm.M(f2), j6c.q0);
        View view = h44Var.r1;
        if (!gxVar.canScrollVertically(1) && h44Var.u1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (gxVar != null) {
            canvas.save();
            canvas.translate(gxVar.getLeft(), gxVar.getY() + 0.0f);
            canvas.clipRect(0, 0, gxVar.getWidth(), gxVar.getHeight());
            float f9 = 255.0f;
            canvas.saveLayerAlpha(0.0f, 0.0f, gxVar.getWidth(), gxVar.getHeight(), (int) (gxVar.getAlpha() * 255.0f), 31);
            int i3 = 0;
            while (true) {
                sparseArray = z34Var.e;
                int size = sparseArray.size();
                arrayList = z34Var.f;
                if (i3 >= size) {
                    break;
                }
                ArrayList arrayList2 = (ArrayList) sparseArray.valueAt(i3);
                arrayList2.clear();
                arrayList.add(arrayList2);
                i3++;
            }
            sparseArray.clear();
            int i4 = 0;
            while (i4 < gxVar.getChildCount()) {
                View childAt = gxVar.getChildAt(i4);
                if (childAt instanceof a44) {
                    a44 a44Var = (a44) childAt;
                    if (a44Var.isPressed()) {
                        float f10 = a44Var.c;
                        if (f10 != f8) {
                            a44Var.c = Utilities.i(f10 + 0.16f, f8, f6);
                            a44Var.invalidate();
                        }
                    }
                    if (h44Var.k1 == null || (cnVar = a44Var.a) == null) {
                        f4 = f8;
                    } else {
                        f4 = f8;
                        rm rmVar = (rm) h44Var.k1.get(cnVar.getDocumentId());
                        if (rmVar != null) {
                            int u02 = j6c.u0(j6c.A6, h44Var.K0);
                            if (u02 == h44Var.N1 && (porterDuffColorFilter2 = h44Var.M1) != null) {
                                f5 = f9;
                            } else {
                                h44Var.N1 = u02;
                                f5 = f9;
                                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                h44Var.M1 = porterDuffColorFilter2;
                            }
                            rmVar.setColorFilter(porterDuffColorFilter2);
                            ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList3 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList3 = (ArrayList) nk4.n(1, arrayList);
                                } else {
                                    arrayList3 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList3);
                            }
                            arrayList3.add(a44Var);
                        }
                    }
                    f5 = f9;
                } else {
                    f4 = f8;
                    f5 = f9;
                    canvas.save();
                    canvas.translate(childAt.getLeft(), childAt.getTop());
                    childAt.draw(canvas);
                    canvas.restore();
                }
                i4++;
                f8 = f4;
                f9 = f5;
                f6 = 0.0f;
            }
            float f11 = f8;
            float f12 = f9;
            long currentTimeMillis = System.currentTimeMillis();
            int i5 = 0;
            while (true) {
                int size2 = sparseArray.size();
                o97Var = z34Var.h;
                if (i5 >= size2) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i5);
                View view2 = (View) arrayList4.get(0);
                o97Var.a = arrayList4;
                canvas.save();
                canvas.translate(0.0f, view2.getY() + view2.getPaddingTop());
                h44 h44Var2 = ((z34) o97Var.b).x;
                if (((ArrayList) o97Var.a) != null) {
                    int i6 = 0;
                    while (i6 < ((ArrayList) o97Var.a).size()) {
                        a44 a44Var2 = (a44) ((ArrayList) o97Var.a).get(i6);
                        cn cnVar2 = a44Var2.a;
                        if (cnVar2 == null) {
                            sparseArray2 = sparseArray;
                            j = currentTimeMillis;
                            ql2Var = ql2Var2;
                        } else {
                            ql2Var = ql2Var2;
                            rm rmVar2 = (rm) h44Var2.k1.get(cnVar2.getDocumentId());
                            if (rmVar2 != null && (imVar = rmVar2.k) != null) {
                                if (rmVar2.g == 8) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = 0;
                                } else {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = j;
                                }
                                if (imVar.x() != null) {
                                    rmVar2.k.x().R(j2);
                                }
                                if (rmVar2.k.l() != null) {
                                    rmVar2.k.l().D(j2);
                                }
                                int u03 = j6c.u0(j6c.A6, h44Var2.K0);
                                if (u03 != h44Var2.N1 || (porterDuffColorFilter = h44Var2.M1) == null) {
                                    h44Var2.N1 = u03;
                                    porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                    h44Var2.M1 = porterDuffColorFilter;
                                }
                                rmVar2.setColorFilter(porterDuffColorFilter);
                                rmVar2.setAlpha((int) (a44Var2.getAlpha() * f12));
                                float width = ((a44Var2.getWidth() - a44Var2.getPaddingLeft()) - a44Var2.getPaddingRight()) / f2;
                                float height = ((a44Var2.getHeight() - a44Var2.getPaddingTop()) - a44Var2.getPaddingBottom()) / f2;
                                float right = (a44Var2.getRight() + a44Var2.getLeft()) / f2;
                                float paddingTop = a44Var2.getPaddingTop() + height;
                                float f13 = a44Var2.c;
                                if (f13 != 0.0f) {
                                    f3 = (((f11 - f13) * 0.2f) + 0.8f) * f11;
                                } else {
                                    f3 = f11;
                                }
                                rmVar2.setBounds((int) (right - ((a44Var2.getScaleX() * width) * f3)), (int) (paddingTop - ((a44Var2.getScaleY() * height) * f3)), (int) ((a44Var2.getScaleX() * width * f3) + right), (int) ((a44Var2.getScaleY() * height * f3) + paddingTop));
                                rmVar2.draw(canvas);
                            } else {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                            }
                        }
                        i6++;
                        sparseArray = sparseArray2;
                        ql2Var2 = ql2Var;
                        currentTimeMillis = j;
                    }
                }
                canvas.restore();
                i5++;
                z34Var = this;
                sparseArray = sparseArray;
                ql2Var2 = ql2Var2;
                currentTimeMillis = currentTimeMillis;
            }
            ql2 ql2Var3 = ql2Var2;
            o97Var.a = null;
            canvas.restore();
            canvas.restore();
            if (gxVar.getAlpha() < f11) {
                int width2 = getWidth() / 2;
                int height2 = (getHeight() + ((int) M5)) / 2;
                int M6 = cm.M(16.0f);
                ql2Var3.setAlpha((int) ((f11 - gxVar.getAlpha()) * f12));
                ql2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                ql2Var3.draw(canvas);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            h44 h44Var = this.x;
            if (y < h44Var.x0() - cm.M(6.0f)) {
                h44Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = false;
        cn.release(this, this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}
