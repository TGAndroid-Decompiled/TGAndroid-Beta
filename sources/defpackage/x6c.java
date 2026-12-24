package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
public final class x6c extends View {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    Path e;
    public final ArrayList f;
    public float h;
    public float n;
    public final y6c r;

    public x6c(y6c y6cVar, Context context) {
        super(context);
        this.r = y6cVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.d = 0L;
        this.e = new Path();
        this.f = new ArrayList();
        paint.setStyle(Paint.Style.FILL);
    }

    public final void a(RectF rectF) {
        if (rectF.isEmpty()) {
            return;
        }
        this.f.add(new Rect((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom)));
    }

    public final boolean b(MotionEvent motionEvent) {
        y6c y6cVar = this.r;
        if (y6cVar.w() && !y6cVar.i) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && System.currentTimeMillis() - this.d < 200 && phf.b((int) this.b, (int) this.c, (int) motionEvent.getX(), (int) motionEvent.getY()) < y6cVar.m) {
                    y6cVar.J(motionEvent.getRawX(), motionEvent.getRawY());
                    y6cVar.t();
                    y6cVar.e(false);
                    return true;
                }
            } else {
                this.b = motionEvent.getX();
                this.c = motionEvent.getY();
                this.d = System.currentTimeMillis();
            }
        }
        return false;
    }

    public final void c() {
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.f;
            if (!arrayList.isEmpty()) {
                arrayList.clear();
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    @Override
    public final void invalidate() {
        ViewGroup viewGroup;
        super.invalidate();
        y6c y6cVar = this.r;
        if (y6cVar.i0 && (viewGroup = y6cVar.F) != null) {
            viewGroup.invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        vub vubVar;
        int i;
        char c;
        int i2;
        float f;
        float f2;
        int i3;
        boolean isRtlCharAt;
        fi7 fi7Var;
        boolean isRtlCharAt2;
        y6c y6cVar = this.r;
        vub vubVar2 = y6cVar.m0;
        OvershootInterpolator overshootInterpolator = y6cVar.c0;
        RectF rectF = y6cVar.S;
        RectF rectF2 = y6cVar.T;
        tn2 tn2Var = y6cVar.a0;
        if (y6cVar.w()) {
            int M = cn.M(22.0f);
            int i4 = y6cVar.x;
            y6cVar.M();
            t6c t6cVar = y6cVar.W;
            Paint paint = this.a;
            if (t6cVar != null) {
                canvas.save();
                int[] k = y6cVar.k();
                f = 2.0f;
                float f3 = k[1] + y6cVar.b;
                c = 1;
                float f4 = k[0] + y6cVar.a;
                canvas.translate(f4, f3);
                t6c t6cVar2 = y6cVar.W;
                f2 = 8.0f;
                if (t6cVar2 instanceof eg2) {
                    fi7Var = ((eg2) t6cVar2).getMessageObject();
                } else {
                    fi7Var = null;
                }
                if (fi7Var != null && fi7Var.a4()) {
                    paint.setColor(y6cVar.s(l8c.Hc));
                } else {
                    paint.setColor(y6cVar.s(l8c.gg));
                }
                int length = y6cVar.r(y6cVar.W, false).length();
                int i5 = y6cVar.v;
                if (i5 >= 0 && i5 <= length) {
                    y6cVar.h(i5, tn2Var, false);
                    Layout layout = (Layout) tn2Var.d;
                    if (layout != null) {
                        i2 = 0;
                        int i6 = y6cVar.v - tn2Var.a;
                        int length2 = layout.getText().length();
                        if (i6 > length2) {
                            i6 = length2;
                        }
                        int lineForOffset = layout.getLineForOffset(i6);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i6);
                        vubVar = vubVar2;
                        int lineBottom = (int) (layout.getLineBottom(lineForOffset) + tn2Var.b);
                        float f5 = primaryHorizontal + tn2Var.c;
                        Rect rect = (Rect) tn2Var.e;
                        if (rect != null) {
                            f5 = rect.right - y6cVar.a;
                            lineBottom = rect.bottom - y6cVar.b;
                            isRtlCharAt2 = false;
                        } else {
                            isRtlCharAt2 = layout.isRtlCharAt(y6cVar.v);
                        }
                        float f6 = lineBottom;
                        float f7 = f3 + f6;
                        if (f7 > y6cVar.d0 + i4 && f7 < y6cVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt2) {
                                canvas.save();
                                canvas.translate(f5, f6);
                                float interpolation = overshootInterpolator.getInterpolation(y6cVar.V);
                                float f8 = M;
                                float f9 = f8 / 2.0f;
                                canvas.scale(interpolation, interpolation, f9, f9);
                                this.e.reset();
                                Path path = this.e;
                                i = i4;
                                Path.Direction direction = Path.Direction.CCW;
                                path.addCircle(f9, f9, f9, direction);
                                this.e.addRect(0.0f, 0.0f, f9, f9, direction);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f10 = f4 + f5;
                                rectF2.set(f10, f7 - f8, f10 + f8, f7 + f8);
                                rectF2.inset(-cn.M(8.0f), -cn.M(8.0f));
                                i3 = 1;
                                canvas.restore();
                            } else {
                                i = i4;
                                canvas.save();
                                float f11 = M;
                                canvas.translate(f5 - f11, f6);
                                float interpolation2 = overshootInterpolator.getInterpolation(y6cVar.V);
                                float f12 = f11 / 2.0f;
                                canvas.scale(interpolation2, interpolation2, f12, f12);
                                this.e.reset();
                                Path path2 = this.e;
                                Path.Direction direction2 = Path.Direction.CCW;
                                path2.addCircle(f12, f12, f12, direction2);
                                this.e.addRect(f12, 0.0f, f11, f12, direction2);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f13 = f4 + f5;
                                rectF2.set(f13 - f11, f7 - f11, f13, f7 + f11);
                                rectF2.inset(-cn.M(8.0f), -cn.M(8.0f));
                            }
                        } else {
                            i = i4;
                            rectF2.setEmpty();
                        }
                        i3 = i2;
                        canvas.restore();
                    }
                }
                vubVar = vubVar2;
                i = i4;
                i2 = 0;
                i3 = i2;
                canvas.restore();
            } else {
                vubVar = vubVar2;
                i = i4;
                c = 1;
                i2 = 0;
                f = 2.0f;
                f2 = 8.0f;
                i3 = 0;
            }
            y6cVar.N();
            if (y6cVar.W != null) {
                canvas.save();
                int[] k2 = y6cVar.k();
                float f14 = k2[c] + y6cVar.b;
                float f15 = k2[i2] + y6cVar.a;
                canvas.translate(f15, f14);
                boolean z = i2;
                int length3 = y6cVar.r(y6cVar.W, z).length();
                int i7 = y6cVar.u;
                if (i7 >= 0 && i7 <= length3) {
                    y6cVar.h(i7, tn2Var, z);
                    Layout layout2 = (Layout) tn2Var.d;
                    if (layout2 != null) {
                        int i8 = y6cVar.u - tn2Var.a;
                        int lineForOffset2 = layout2.getLineForOffset(i8);
                        float primaryHorizontal2 = layout2.getPrimaryHorizontal(i8);
                        int lineBottom2 = (int) (layout2.getLineBottom(lineForOffset2) + tn2Var.b);
                        float f16 = primaryHorizontal2 + tn2Var.c;
                        Rect rect2 = (Rect) tn2Var.e;
                        if (rect2 != null) {
                            f16 = rect2.left - y6cVar.a;
                            lineBottom2 = rect2.bottom - y6cVar.b;
                            isRtlCharAt = false;
                        } else {
                            isRtlCharAt = layout2.isRtlCharAt(y6cVar.u);
                        }
                        float f17 = lineBottom2;
                        float f18 = f14 + f17;
                        if (f18 > i + y6cVar.d0 && f18 < y6cVar.F.getMeasuredHeight()) {
                            if (!isRtlCharAt) {
                                canvas.save();
                                float f19 = M;
                                canvas.translate(f16 - f19, f17);
                                float interpolation3 = overshootInterpolator.getInterpolation(y6cVar.V);
                                float f20 = f19 / f;
                                canvas.scale(interpolation3, interpolation3, f20, f20);
                                this.e.reset();
                                Path path3 = this.e;
                                Path.Direction direction3 = Path.Direction.CCW;
                                path3.addCircle(f20, f20, f20, direction3);
                                this.e.addRect(f20, 0.0f, f19, f20, direction3);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f21 = f15 + f16;
                                rectF.set(f21 - f19, f18 - f19, f21, f18 + f19);
                                rectF.inset(-cn.M(f2), -cn.M(f2));
                                i3++;
                            } else {
                                canvas.save();
                                canvas.translate(f16, f17);
                                float interpolation4 = overshootInterpolator.getInterpolation(y6cVar.V);
                                float f22 = M;
                                float f23 = f22 / f;
                                canvas.scale(interpolation4, interpolation4, f23, f23);
                                this.e.reset();
                                Path path4 = this.e;
                                Path.Direction direction4 = Path.Direction.CCW;
                                path4.addCircle(f23, f23, f23, direction4);
                                this.e.addRect(0.0f, 0.0f, f23, f23, direction4);
                                canvas.drawPath(this.e, paint);
                                canvas.restore();
                                float f24 = f15 + f16;
                                rectF.set(f24, f18 - f22, f24 + f22, f18 + f22);
                                rectF.inset(-cn.M(f2), -cn.M(f2));
                            }
                        } else {
                            if (f18 > 0.0f && f18 - y6cVar.l() < y6cVar.F.getMeasuredHeight()) {
                                i3++;
                            }
                            rectF.setEmpty();
                        }
                    }
                }
                canvas.restore();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.f;
                arrayList.clear();
                a(rectF);
                a(rectF2);
                setSystemGestureExclusionRects(arrayList);
            }
            if (i3 != 0 && y6cVar.i) {
                if (!y6cVar.j) {
                    y6cVar.M();
                }
                y6cVar.T(y6cVar.b0);
                if (y6cVar.I != y6cVar.H || y6cVar.L != y6cVar.K) {
                    invalidate();
                }
            }
            if (!y6cVar.Q) {
                cn.r(vubVar);
                cn.g3(vubVar);
            }
            yt4 yt4Var = y6cVar.Y;
            if (yt4Var != null) {
                yt4Var.invalidateContentRect();
                yt4 yt4Var2 = y6cVar.Y;
                if (yt4Var2 != null) {
                    yt4Var2.c();
                }
            }
            if (y6cVar.k) {
                invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x6c.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
