package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
public final class yp5 extends View implements GestureDetector.OnGestureListener {
    public float H;
    public float I;
    public int J;
    public long K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public final Scroller R;
    public final GestureDetector S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final Paint a;
    public int a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final ArrayList d;
    public xp5 d0;
    public final ArrayList e;
    public ValueAnimator e0;
    public int f;
    public ValueAnimator f0;
    public float g0;
    public long h;
    public final int n;
    public final int r;
    public final int s;
    public final int w;
    public int x;
    public float y;

    public yp5(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.H = 1.0f;
        this.I = 0.0f;
        this.P = -1;
        this.W = true;
        this.a0 = -1;
        this.c0 = true;
        this.S = new GestureDetector(contextThemeWrapper, this);
        this.R = new Scroller(contextThemeWrapper);
        this.n = an.M(42.0f);
        this.r = an.M(56.0f);
        this.w = an.M(1.0f);
        this.s = i;
        paint.setColor(2130706432);
    }

    private ImageReceiver getFreeReceiver() {
        ImageReceiver imageReceiver;
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            imageReceiver = new ImageReceiver(this);
            imageReceiver.C1 = false;
        } else {
            arrayList.remove(0);
            imageReceiver = (ImageReceiver) arrayList.get(0);
        }
        this.c.add(imageReceiver);
        imageReceiver.d = ((bs8) this.d0).a.X;
        return imageReceiver;
    }

    private int getMaxScrollX() {
        return (this.n + (this.w << 1)) * this.f;
    }

    private int getMinScrollX() {
        return (this.n + (this.w << 1)) * (-((this.d.size() - this.f) - 1));
    }

    public final void a(int i, boolean z) {
        int i2;
        int i3;
        Object obj;
        Object obj2;
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = this.c;
        if (!z && !arrayList2.isEmpty()) {
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.L = false;
            this.y = 1.0f;
            this.H = 1.0f;
            this.I = 0.0f;
        }
        invalidate();
        if (getMeasuredWidth() != 0) {
            ArrayList arrayList3 = this.d;
            if (!arrayList3.isEmpty()) {
                int measuredWidth = getMeasuredWidth();
                int i4 = this.n;
                int measuredWidth2 = (getMeasuredWidth() / 2) - (i4 / 2);
                int i5 = this.w;
                if (z) {
                    int size = arrayList2.size();
                    int i6 = 0;
                    i2 = Integer.MIN_VALUE;
                    i3 = Integer.MAX_VALUE;
                    while (i6 < size) {
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList2.get(i6);
                        int i7 = imageReceiver.f;
                        int i8 = ((i4 + i5) * (i7 - this.f)) + measuredWidth2 + i;
                        if (i8 > measuredWidth || i8 + i4 < 0) {
                            arrayList.add(imageReceiver);
                            arrayList2.remove(i6);
                            size--;
                            i6--;
                        }
                        i3 = Math.min(i3, i7 - 1);
                        i2 = Math.max(i2, i7 + 1);
                        i6++;
                    }
                } else {
                    i2 = this.f;
                    i3 = i2 - 1;
                }
                int i9 = this.r;
                int i10 = this.s;
                ArrayList arrayList4 = this.e;
                if (i2 != Integer.MIN_VALUE) {
                    int size2 = arrayList3.size();
                    while (i2 < size2) {
                        int i11 = ((i4 + i5) * (i2 - this.f)) + measuredWidth2 + i;
                        if (i11 >= measuredWidth) {
                            break;
                        }
                        oz5 oz5Var = (oz5) arrayList3.get(i2);
                        ImageReceiver freeReceiver = getFreeReceiver();
                        int i12 = measuredWidth;
                        int i13 = measuredWidth2;
                        freeReceiver.h0(i11, i10, i4, i9);
                        if (arrayList4.get(0) instanceof vh7) {
                            obj2 = arrayList4.get(i2);
                        } else {
                            boolean z2 = arrayList4.get(0) instanceof TL_iv.PageBlock;
                            xp5 xp5Var = this.d0;
                            if (z2) {
                                vt8 vt8Var = ((bs8) xp5Var).a.m7;
                                if (vt8Var != null) {
                                    obj2 = vt8Var.g();
                                } else {
                                    obj2 = null;
                                }
                            } else {
                                obj2 = "avatar_" + ((bs8) xp5Var).a.B5;
                            }
                        }
                        freeReceiver.Y(null, null, oz5Var, "80_80", null, 0L, null, obj2, 1);
                        freeReceiver.f = i2;
                        i2++;
                        measuredWidth = i12;
                        measuredWidth2 = i13;
                    }
                }
                int i14 = measuredWidth2;
                if (i3 != Integer.MAX_VALUE) {
                    while (i3 >= 0) {
                        int i15 = ((i4 + i5) * (i3 - this.f)) + i14 + i + i4;
                        if (i15 <= 0) {
                            break;
                        }
                        oz5 oz5Var2 = (oz5) arrayList3.get(i3);
                        ImageReceiver freeReceiver2 = getFreeReceiver();
                        freeReceiver2.h0(i15, i10, i4, i9);
                        if (arrayList4.get(0) instanceof vh7) {
                            obj = arrayList4.get(i3);
                        } else {
                            boolean z3 = arrayList4.get(0) instanceof TL_iv.PageBlock;
                            xp5 xp5Var2 = this.d0;
                            if (z3) {
                                vt8 vt8Var2 = ((bs8) xp5Var2).a.m7;
                                if (vt8Var2 != null) {
                                    obj = vt8Var2.g();
                                } else {
                                    obj = null;
                                }
                            } else {
                                obj = "avatar_" + ((bs8) xp5Var2).a.B5;
                            }
                        }
                        freeReceiver2.Y(null, null, oz5Var2, "80_80", null, 0L, null, obj, 1);
                        freeReceiver2.f = i3;
                        i3--;
                    }
                }
                ValueAnimator valueAnimator = this.e0;
                if (valueAnimator != null && !valueAnimator.isStarted()) {
                    this.e0.start();
                }
            }
        }
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp5.b():void");
    }

    public final boolean c() {
        if (this.b0 && this.f0 == null) {
            if (this.g0 <= 0.0f && this.c0) {
                ValueAnimator valueAnimator = this.e0;
                if (valueAnimator != null && valueAnimator.isStarted()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void d() {
        this.b0 = false;
        if (this.W) {
            this.g0 = 0.0f;
        }
    }

    public final void e() {
        this.T = false;
        Scroller scroller = this.R;
        if (!scroller.isFinished()) {
            scroller.abortAnimation();
        }
        int i = this.a0;
        if (i >= 0 && i < this.e.size()) {
            this.U = true;
            this.Q = false;
            int i2 = this.a0;
            this.P = i2;
            this.J = i2;
            this.N = (this.n + this.w) * (this.f - i2);
            this.O = this.x;
            this.y = 1.0f;
            this.a0 = -1;
            xp5 xp5Var = this.d0;
            if (xp5Var != null) {
                PhotoViewer photoViewer = ((bs8) xp5Var).a;
                if (PhotoViewer.b2(photoViewer.V4)) {
                    photoViewer.b3 = true;
                    photoViewer.Z0(true);
                    photoViewer.v(0, true);
                }
            }
        }
        invalidate();
    }

    public final void f() {
        int i;
        List list;
        int i2;
        int i3;
        int i4 = this.x;
        int abs = Math.abs(i4);
        int i5 = this.n;
        int i6 = this.w;
        int i7 = (i5 / 2) + i6;
        int i8 = -1;
        if (abs > i7) {
            if (i4 > 0) {
                i2 = i4 - i7;
                i3 = 1;
            } else {
                i2 = i4 + i7;
                i3 = -1;
            }
            i = (i2 / (i5 + (i6 << 1))) + i3;
        } else {
            i = 0;
        }
        this.a0 = this.f - i;
        PhotoViewer photoViewer = ((bs8) this.d0).a;
        int i9 = photoViewer.R4;
        ArrayList arrayList = photoViewer.c7;
        ArrayList arrayList2 = photoViewer.a7;
        vt8 vt8Var = photoViewer.m7;
        if (vt8Var != null) {
            list = vt8Var.getAll();
        } else {
            list = null;
        }
        int i10 = this.a0;
        if (i9 != i10 && i10 >= 0 && i10 < this.d.size()) {
            Object obj = this.e.get(this.a0);
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i8 = arrayList2.indexOf((vh7) obj);
            } else if (list != null && !list.isEmpty()) {
                i8 = list.indexOf((TL_iv.PageBlock) obj);
            } else if (arrayList != null && !arrayList.isEmpty()) {
                i8 = arrayList.indexOf((oz5) obj);
            }
            if (i8 >= 0) {
                this.V = true;
                ((bs8) this.d0).a(i8);
            }
        }
        if (!this.T) {
            this.T = true;
            this.U = false;
        }
        a(this.x, true);
    }

    public int getCount() {
        return this.d.size();
    }

    public int getIndex() {
        return this.f;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = this.R;
        if (!scroller.isFinished()) {
            scroller.abortAnimation();
        }
        this.P = -1;
        this.Q = false;
        return true;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        float f;
        float interpolation;
        int i4;
        int i5;
        int i6;
        float f2;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize photoSize2;
        boolean z = this.b0;
        ArrayList arrayList = this.c;
        if (z || !arrayList.isEmpty()) {
            float f3 = this.g0;
            if (!this.c0) {
                if (this.b0) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
            }
            Paint paint = this.a;
            paint.setAlpha((int) (f3 * 127.0f));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i7 = this.x;
                int i8 = this.n;
                float f4 = i8;
                int i9 = (int) (f4 * 2.0f);
                int M = an.M(8.0f);
                int i10 = this.f;
                ArrayList arrayList2 = this.d;
                oz5 oz5Var = (oz5) arrayList2.get(i10);
                int i11 = this.r;
                if (oz5Var != null && (photoSize2 = oz5Var.k) != null) {
                    i = Math.max(i8, (int) ((i11 / photoSize2.h) * photoSize2.w));
                } else {
                    i = i11;
                }
                int min = Math.min(i9, i);
                float f5 = M << 1;
                float f6 = this.H;
                int i12 = ((int) ((min - i8) * f6)) + i8 + ((int) (f5 * f6));
                int i13 = this.J;
                if (i13 >= 0 && i13 < arrayList2.size()) {
                    oz5 oz5Var2 = (oz5) arrayList2.get(this.J);
                    if (oz5Var2 != null && (photoSize = oz5Var2.k) != null) {
                        i11 = Math.max(i8, (int) ((i11 / photoSize.h) * photoSize.w));
                    }
                } else {
                    i11 = i8;
                }
                int min2 = Math.min(i9, i11);
                float f7 = this.I;
                int i14 = (int) (f5 * f7);
                float f8 = i7;
                float f9 = (((min2 + i14) - i8) / 2) * f7;
                if (this.J > this.f) {
                    i3 = -1;
                } else {
                    i3 = 1;
                }
                int i15 = (int) ((f9 * i3) + f8);
                int i16 = ((int) ((min2 - i8) * f7)) + i8 + i14;
                int measuredWidth = (getMeasuredWidth() - i12) / 2;
                int i17 = 0;
                while (i17 < size) {
                    ImageReceiver imageReceiver = (ImageReceiver) arrayList.get(i17);
                    int i18 = imageReceiver.f;
                    int i19 = this.f;
                    if (i18 == i19) {
                        imageReceiver.O0 = (i2 / 2) + measuredWidth + i15;
                        imageReceiver.Q0 = i12 - i2;
                        i6 = size;
                    } else {
                        int i20 = this.J;
                        i6 = size;
                        int i21 = this.w;
                        if (i20 < i19) {
                            if (i18 < i19) {
                                int i22 = i18 - i19;
                                if (i18 <= i20) {
                                    f2 = ((((i8 + i21) * (i22 + 1)) + measuredWidth) - (i21 + i16)) + i15;
                                    imageReceiver.O0 = f2;
                                } else {
                                    f2 = ((i21 + i8) * i22) + measuredWidth + i15;
                                    imageReceiver.O0 = f2;
                                }
                            } else {
                                f2 = ((i21 + i8) * ((i18 - i19) - 1)) + measuredWidth + i12 + i21 + i15;
                                imageReceiver.O0 = f2;
                            }
                        } else if (i18 < i19) {
                            f2 = ((i21 + i8) * (i18 - i19)) + measuredWidth + i15;
                            imageReceiver.O0 = f2;
                        } else {
                            int i23 = measuredWidth + i12 + i21;
                            int i24 = i18 - i19;
                            if (i18 <= i20) {
                                f2 = ((i21 + i8) * (i24 - 1)) + i23 + i15;
                                imageReceiver.O0 = f2;
                            } else {
                                f2 = i21 + i16 + ((i8 + i21) * (i24 - 2)) + i23 + i15;
                                imageReceiver.O0 = f2;
                            }
                        }
                        if (i18 == i20) {
                            imageReceiver.Q0 = i16 - i14;
                            imageReceiver.O0 = (int) (f2 + (i14 / 2));
                        } else {
                            imageReceiver.Q0 = f4;
                        }
                    }
                    imageReceiver.setAlpha(this.g0);
                    imageReceiver.p0(an.M(2.0f));
                    imageReceiver.g(canvas);
                    i17++;
                    size = i6;
                }
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.K;
                if (j > 17) {
                    j = 17;
                }
                this.K = currentTimeMillis;
                int i25 = this.P;
                if (i25 >= 0) {
                    float f10 = this.y;
                    if (f10 > 0.0f) {
                        float f11 = (float) j;
                        if (this.Q) {
                            f = 100.0f;
                        } else {
                            f = 200.0f;
                        }
                        float f12 = f10 - (f11 / f);
                        this.y = f12;
                        if (i25 == this.f) {
                            float f13 = this.H;
                            if (f13 < 1.0f) {
                                f13 += f11 / 200.0f;
                                this.H = f13;
                                if (f13 > 1.0f) {
                                    this.H = 1.0f;
                                    f13 = 1.0f;
                                }
                            }
                            this.x = this.O + ((int) Math.ceil(f13 * (this.N - i5)));
                        } else {
                            d93 d93Var = d93.g;
                            this.I = d93Var.getInterpolation(1.0f - f12);
                            if (this.U) {
                                float f14 = this.H;
                                if (f14 > 0.0f) {
                                    float f15 = f14 - (f11 / 200.0f);
                                    this.H = f15;
                                    if (f15 < 0.0f) {
                                        this.H = 0.0f;
                                    }
                                }
                                this.x = this.O + ((int) Math.ceil(interpolation * (this.N - i4)));
                            } else {
                                this.H = d93Var.getInterpolation(this.y);
                                this.x = (int) Math.ceil(this.I * this.N);
                            }
                        }
                        if (this.y <= 0.0f) {
                            this.f = this.P;
                            this.y = 1.0f;
                            this.H = 1.0f;
                            this.I = 0.0f;
                            this.L = false;
                            this.U = false;
                            this.x = 0;
                            this.P = -1;
                            this.Q = false;
                        }
                    }
                    a(this.x, true);
                    invalidate();
                }
                if (this.T) {
                    float f16 = this.H;
                    if (f16 > 0.0f) {
                        float f17 = f16 - (((float) j) / 200.0f);
                        this.H = f17;
                        if (f17 < 0.0f) {
                            this.H = 0.0f;
                        }
                        invalidate();
                    }
                }
                Scroller scroller = this.R;
                if (!scroller.isFinished()) {
                    if (scroller.computeScrollOffset()) {
                        this.x = scroller.getCurrX();
                        f();
                        invalidate();
                    }
                    if (scroller.isFinished()) {
                        e();
                    }
                }
            }
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Scroller scroller = this.R;
        scroller.abortAnimation();
        if (this.d.size() >= 10) {
            scroller.fling(this.x, 0, Math.round(f), 0, getMinScrollX(), getMaxScrollX(), 0, 0);
            return false;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a(0, false);
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.x = (int) (this.x - f);
        int minScrollX = getMinScrollX();
        int maxScrollX = getMaxScrollX();
        int i = this.x;
        if (i < minScrollX) {
            this.x = minScrollX;
        } else if (i > maxScrollX) {
            this.x = maxScrollX;
        }
        f();
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        List list;
        PhotoViewer photoViewer = ((bs8) this.d0).a;
        int i = photoViewer.R4;
        ArrayList arrayList = photoViewer.c7;
        ArrayList arrayList2 = photoViewer.a7;
        vt8 vt8Var = photoViewer.m7;
        if (vt8Var != null) {
            list = vt8Var.getAll();
        } else {
            list = null;
        }
        e();
        ArrayList arrayList3 = this.c;
        int size = arrayList3.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            ImageReceiver imageReceiver = (ImageReceiver) arrayList3.get(i2);
            if (imageReceiver.G(motionEvent.getX(), motionEvent.getY())) {
                int i3 = imageReceiver.f;
                if (i3 >= 0) {
                    ArrayList arrayList4 = this.e;
                    if (i3 < arrayList4.size()) {
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int indexOf = arrayList2.indexOf((vh7) arrayList4.get(i3));
                            if (i != indexOf) {
                                this.y = 1.0f;
                                this.M = true;
                                ((bs8) this.d0).a(indexOf);
                                return false;
                            }
                        } else if (list != null && !list.isEmpty()) {
                            int indexOf2 = list.indexOf((TL_iv.PageBlock) arrayList4.get(i3));
                            if (i != indexOf2) {
                                this.y = 1.0f;
                                this.M = true;
                                ((bs8) this.d0).a(indexOf2);
                                return false;
                            }
                        } else if (arrayList != null && !arrayList.isEmpty()) {
                            int indexOf3 = arrayList.indexOf((oz5) arrayList4.get(i3));
                            if (i != indexOf3) {
                                this.y = 1.0f;
                                this.M = true;
                                ((bs8) this.d0).a(indexOf3);
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
            i2++;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!this.d.isEmpty() && getAlpha() == 1.0f) {
            if (this.S.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent)) {
                z = true;
            }
            if (this.T && motionEvent.getAction() == 1 && this.R.isFinished()) {
                e();
            }
        }
        return z;
    }

    public void setAnimateBackground(boolean z) {
        this.c0 = z;
    }

    public void setAnimationsEnabled(boolean z) {
        if (this.W != z) {
            this.W = z;
            if (!z) {
                ValueAnimator valueAnimator = this.e0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.e0 = null;
                }
                ValueAnimator valueAnimator2 = this.f0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                    this.f0 = null;
                }
                this.g0 = 0.0f;
                invalidate();
            }
        }
    }

    public void setDelegate(xp5 xp5Var) {
        this.d0 = xp5Var;
    }

    public void setMoveProgress(float f) {
        int i;
        float f2;
        boolean z;
        if (!this.T && this.P < 0) {
            int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            int i3 = this.f;
            if (i2 > 0) {
                i = i3 - 1;
                this.J = i;
            } else {
                i = i3 + 1;
                this.J = i;
            }
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                f2 = 1.0f - Math.abs(f);
                this.H = f2;
            } else {
                this.H = 1.0f;
                f2 = 1.0f;
            }
            this.I = 1.0f - f2;
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            this.L = z;
            invalidate();
            if (!arrayList.isEmpty()) {
                if (f >= 0.0f || this.f != arrayList.size() - 1) {
                    if (i2 <= 0 || this.f != 0) {
                        int i4 = (int) (f * (this.n + this.w));
                        this.x = i4;
                        a(i4, true);
                    }
                }
            }
        }
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
