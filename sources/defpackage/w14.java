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
public final class w14 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final v37 h;
    public final sn n;
    public ImageReceiver r;
    public boolean s;
    public final sn w;
    public final e24 x;

    public w14(e24 e24Var, Context context) {
        super(context);
        this.x = e24Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new v37(this);
        h63 h63Var = h63.h;
        this.n = new sn(this, 0L, 350L, h63Var);
        this.w = new sn(this, 0L, 320L, h63Var);
    }

    public final void a() {
        nn[] nnVarArr;
        e24 e24Var = this.x;
        qx qxVar = e24Var.p1;
        if (qxVar == null) {
            nnVarArr = new nn[0];
        } else {
            nn[] nnVarArr2 = new nn[qxVar.getChildCount()];
            for (int i = 0; i < qxVar.getChildCount(); i++) {
                View childAt = qxVar.getChildAt(i);
                if (childAt instanceof x14) {
                    nnVarArr2[i] = ((x14) childAt).a;
                }
            }
            nnVarArr = nnVarArr2;
        }
        e24Var.k1 = nn.update(3, this, nnVarArr, e24Var.k1);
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
        v37 v37Var;
        xj2 xj2Var;
        SparseArray sparseArray2;
        long j;
        tm tmVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        float f5;
        nn nnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        w14 w14Var = this;
        e24 e24Var = w14Var.x;
        xj2 xj2Var2 = e24Var.y1;
        qx qxVar = e24Var.p1;
        if (!w14Var.d) {
            return;
        }
        int u0 = aje.u0(aje.b5, e24Var.K0);
        Paint paint = w14Var.a;
        paint.setColor(u0);
        aje.m(paint);
        w14Var.b.reset();
        float z0 = e24Var.z0();
        if (z0 <= e24Var.b.getPaddingTop()) {
            z = true;
        } else {
            z = false;
        }
        float e = w14Var.n.e(z);
        float f6 = 0.0f;
        float V1 = nm.V1(z0, 0.0f, e);
        if (w14Var.r != null) {
            float M = nm.M(140.0f);
            float M2 = nm.M(20.0f);
            if (V1 < M + M2) {
                w14Var.s = false;
            }
            f = 20.0f;
            f2 = 2.0f;
            w14Var.r.setAlpha(w14Var.w.e(w14Var.s));
            int i2 = (w14Var.r.getAlpha() > 0.0f ? 1 : (w14Var.r.getAlpha() == 0.0f ? 0 : -1));
            ImageReceiver imageReceiver = w14Var.r;
            if (i2 > 0) {
                float alpha = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                float f7 = alpha / 2.0f;
                w14Var.r.g0((w14Var.getWidth() / 2.0f) - f7, ((V1 - M2) - (M / 2.0f)) - f7, alpha, alpha);
                w14Var.r.g(canvas);
            } else {
                imageReceiver.J();
                w14Var.r = null;
            }
        } else {
            f = 20.0f;
            f2 = 2.0f;
        }
        float f8 = 1.0f;
        float M3 = nm.M((1.0f - e) * 14.0f);
        RectF rectF = nm.P;
        rectF.set(w14Var.getPaddingLeft(), V1, w14Var.getWidth() - w14Var.getPaddingRight(), w14Var.getBottom() + M3);
        w14Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
        canvas.drawPath(w14Var.b, paint);
        if (e > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = w14Var.c;
        if (bool == null || z2 != bool.booleanValue()) {
            w14Var.c = Boolean.valueOf(z2);
            e24Var.F0(z2);
        }
        aje.q0.setColor(aje.u0(aje.rj, e24Var.K0));
        aje.q0.setAlpha((int) (trh.a(V1 / nm.M(f), 0.0f, 1.0f) * aje.q0.getAlpha()));
        int M4 = nm.M(36.0f);
        float M5 = V1 + nm.M(10.0f);
        rectF.set((w14Var.getMeasuredWidth() - M4) / 2, M5, (w14Var.getMeasuredWidth() + M4) / 2, nm.M(4.0f) + M5);
        canvas.drawRoundRect(rectF, nm.M(f2), nm.M(f2), aje.q0);
        View view = e24Var.r1;
        if (!qxVar.canScrollVertically(1) && e24Var.u1.getVisibility() != 0) {
            i = 4;
        } else {
            i = 0;
        }
        view.setVisibility(i);
        if (qxVar != null) {
            canvas.save();
            canvas.translate(qxVar.getLeft(), qxVar.getY() + 0.0f);
            canvas.clipRect(0, 0, qxVar.getWidth(), qxVar.getHeight());
            float f9 = 255.0f;
            canvas.saveLayerAlpha(0.0f, 0.0f, qxVar.getWidth(), qxVar.getHeight(), (int) (qxVar.getAlpha() * 255.0f), 31);
            int i3 = 0;
            while (true) {
                sparseArray = w14Var.e;
                int size = sparseArray.size();
                arrayList = w14Var.f;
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
            while (i4 < qxVar.getChildCount()) {
                View childAt = qxVar.getChildAt(i4);
                if (childAt instanceof x14) {
                    x14 x14Var = (x14) childAt;
                    if (x14Var.isPressed()) {
                        float f10 = x14Var.c;
                        if (f10 != f8) {
                            x14Var.c = Utilities.i(f10 + 0.16f, f8, f6);
                            x14Var.invalidate();
                        }
                    }
                    if (e24Var.k1 == null || (nnVar = x14Var.a) == null) {
                        f4 = f8;
                    } else {
                        f4 = f8;
                        cn cnVar = (cn) e24Var.k1.get(nnVar.getDocumentId());
                        if (cnVar != null) {
                            int u02 = aje.u0(aje.A6, e24Var.K0);
                            if (u02 == e24Var.N1 && (porterDuffColorFilter2 = e24Var.M1) != null) {
                                f5 = f9;
                            } else {
                                e24Var.N1 = u02;
                                f5 = f9;
                                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                e24Var.M1 = porterDuffColorFilter2;
                            }
                            cnVar.setColorFilter(porterDuffColorFilter2);
                            ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                            if (arrayList3 == null) {
                                if (!arrayList.isEmpty()) {
                                    arrayList3 = (ArrayList) rh4.n(1, arrayList);
                                } else {
                                    arrayList3 = new ArrayList();
                                }
                                sparseArray.put(childAt.getTop(), arrayList3);
                            }
                            arrayList3.add(x14Var);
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
                v37Var = w14Var.h;
                if (i5 >= size2) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i5);
                View view2 = (View) arrayList4.get(0);
                v37Var.b = arrayList4;
                canvas.save();
                canvas.translate(0.0f, view2.getY() + view2.getPaddingTop());
                e24 e24Var2 = ((w14) v37Var.c).x;
                if (((ArrayList) v37Var.b) != null) {
                    int i6 = 0;
                    while (i6 < ((ArrayList) v37Var.b).size()) {
                        x14 x14Var2 = (x14) ((ArrayList) v37Var.b).get(i6);
                        nn nnVar2 = x14Var2.a;
                        if (nnVar2 == null) {
                            sparseArray2 = sparseArray;
                            j = currentTimeMillis;
                            xj2Var = xj2Var2;
                        } else {
                            xj2Var = xj2Var2;
                            cn cnVar2 = (cn) e24Var2.k1.get(nnVar2.getDocumentId());
                            if (cnVar2 != null && (tmVar = cnVar2.k) != null) {
                                if (cnVar2.g == 8) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = 0;
                                } else {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                    j2 = j;
                                }
                                if (tmVar.x() != null) {
                                    cnVar2.k.x().R(j2);
                                }
                                if (cnVar2.k.l() != null) {
                                    cnVar2.k.l().D(j2);
                                }
                                int u03 = aje.u0(aje.A6, e24Var2.K0);
                                if (u03 != e24Var2.N1 || (porterDuffColorFilter = e24Var2.M1) == null) {
                                    e24Var2.N1 = u03;
                                    porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                    e24Var2.M1 = porterDuffColorFilter;
                                }
                                cnVar2.setColorFilter(porterDuffColorFilter);
                                cnVar2.setAlpha((int) (x14Var2.getAlpha() * f12));
                                float width = ((x14Var2.getWidth() - x14Var2.getPaddingLeft()) - x14Var2.getPaddingRight()) / f2;
                                float height = ((x14Var2.getHeight() - x14Var2.getPaddingTop()) - x14Var2.getPaddingBottom()) / f2;
                                float right = (x14Var2.getRight() + x14Var2.getLeft()) / f2;
                                float paddingTop = x14Var2.getPaddingTop() + height;
                                float f13 = x14Var2.c;
                                if (f13 != 0.0f) {
                                    f3 = (((f11 - f13) * 0.2f) + 0.8f) * f11;
                                } else {
                                    f3 = f11;
                                }
                                cnVar2.setBounds((int) (right - ((x14Var2.getScaleX() * width) * f3)), (int) (paddingTop - ((x14Var2.getScaleY() * height) * f3)), (int) ((x14Var2.getScaleX() * width * f3) + right), (int) ((x14Var2.getScaleY() * height * f3) + paddingTop));
                                cnVar2.draw(canvas);
                            } else {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                            }
                        }
                        i6++;
                        sparseArray = sparseArray2;
                        xj2Var2 = xj2Var;
                        currentTimeMillis = j;
                    }
                }
                canvas.restore();
                i5++;
                w14Var = this;
                sparseArray = sparseArray;
                xj2Var2 = xj2Var2;
                currentTimeMillis = currentTimeMillis;
            }
            xj2 xj2Var3 = xj2Var2;
            v37Var.b = null;
            canvas.restore();
            canvas.restore();
            if (qxVar.getAlpha() < f11) {
                int width2 = getWidth() / 2;
                int height2 = (getHeight() + ((int) M5)) / 2;
                int M6 = nm.M(16.0f);
                xj2Var3.setAlpha((int) ((f11 - qxVar.getAlpha()) * f12));
                xj2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                xj2Var3.draw(canvas);
                invalidate();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            e24 e24Var = this.x;
            if (y < e24Var.z0() - nm.M(6.0f)) {
                e24Var.dismiss();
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
        nn.release(this, this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}
