package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadioButton;
public final class ya2 extends FrameLayout {
    public final byte a;
    public Object b;
    public boolean c;
    public Object d;
    public Object e;

    public ya2(oz5 oz5Var, Context context, boolean z) {
        super(context);
        float f;
        int M;
        this.a = (byte) 3;
        this.e = oz5Var;
        this.b = new TextView[2];
        this.c = !z;
        setBackground(null);
        View view = new View(context);
        this.d = view;
        if (!z) {
            view.setBackground(sue.f(ave.xi, 4.0f));
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 16.0f;
        }
        addView(view, g2i.d(-1, -1.0f, 0, 16.0f, f, 16.0f, 16.0f));
        for (int i = 0; i < 2; i++) {
            ((TextView[]) this.b)[i] = new TextView(context);
            ((TextView[]) this.b)[i].setFocusable(false);
            ((TextView[]) this.b)[i].setLines(1);
            ((TextView[]) this.b)[i].setSingleLine(true);
            ((TextView[]) this.b)[i].setGravity(1);
            ((TextView[]) this.b)[i].setEllipsize(TextUtils.TruncateAt.END);
            ((TextView[]) this.b)[i].setGravity(17);
            boolean z2 = this.c;
            TextView[] textViewArr = (TextView[]) this.b;
            if (z2) {
                bwe.X(textViewArr[i], ave.Bi, null);
                ((TextView[]) this.b)[i].setTypeface(pm.o());
            } else {
                bwe.X(textViewArr[i], ave.xi, null);
            }
            ((TextView[]) this.b)[i].setImportantForAccessibility(2);
            ((TextView[]) this.b)[i].setTextSize(1, 14.0f);
            TextView textView = ((TextView[]) this.b)[i];
            if (this.c) {
                M = 0;
            } else {
                M = pm.M(13.0f);
            }
            textView.setPadding(0, 0, 0, M);
            addView(((TextView[]) this.b)[i], g2i.d(-2, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
            if (i == 1) {
                ((TextView[]) this.b)[i].setAlpha(0.0f);
            }
        }
    }

    public final void a(String str, boolean z) {
        TextView[] textViewArr = (TextView[]) this.b;
        if (!z) {
            textViewArr[0].setText(str);
            return;
        }
        textViewArr[1].setText(str);
        ((oz5) this.e).z1 = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(t43.g);
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textViewArr[0], property, 1.0f, 0.0f);
        TextView textView = textViewArr[0];
        float[] fArr = {0.0f, -pm.M(10.0f)};
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(textView, property2, fArr), ObjectAnimator.ofFloat(textViewArr[1], property, 0.0f, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, pm.M(10.0f), 0.0f));
        animatorSet.addListener(new qg4(this, (byte) 18));
        animatorSet.start();
    }

    public final void b() {
        int i;
        boolean z = this.c;
        TextView textView = (TextView) this.b;
        ((TextView) this.e).setVisibility(8);
        if (z) {
            i = -1;
        } else {
            i = -15095832;
        }
        textView.setTextColor(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 6:
                c0g c0gVar = (c0g) this.e;
                yzf yzfVar = c0gVar.b;
                if (yzfVar != null) {
                    yzfVar.e(canvas, (float[]) c0gVar.h.b);
                }
                if (this.c) {
                    int save = canvas.save();
                    canvas.concat((Matrix) this.d);
                    super.dispatchDraw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        float f2;
        int i5;
        float f3;
        boolean z;
        boolean z2;
        boolean z3;
        int min;
        boolean z4;
        int i6;
        float f4;
        boolean z5;
        boolean z6;
        boolean z7;
        float f5;
        int i7;
        int i8 = 2;
        int i9 = 0;
        switch (this.a) {
            case 0:
                TextPaint textPaint = (TextPaint) this.e;
                int v0 = ave.v0(null, ave.G6, false);
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                xa2 xa2Var = (xa2) this.d;
                xa2Var.b(ave.v0(null, ave.a7, false), ave.v0(null, ave.b7, false));
                RectF rectF = (RectF) this.b;
                rectF.set(pm.M(1.0f), pm.M(1.0f), getMeasuredWidth() - pm.M(1.0f), pm.M(73.0f));
                ave.V1.setColor(Color.argb((int) (xa2Var.getProgress() * 43.0f), red, green, blue));
                canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), ave.V1);
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), pm.M(74.0f));
                ave.q0.setColor(Color.argb((int) ((1.0f - xa2Var.getProgress()) * 31.0f), red, green, blue));
                canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), ave.q0);
                boolean z8 = this.c;
                if (z8) {
                    i = 2131752147;
                } else {
                    i = 2131752148;
                }
                String M0 = rf6.M0(i, null);
                textPaint.setColor(ave.v0(null, ave.A6, false));
                canvas.drawText(M0, (getMeasuredWidth() - ((int) Math.ceil(textPaint.measureText(M0)))) / 2, pm.M(96.0f), textPaint);
                int i10 = 0;
                while (i10 < i8) {
                    if (i10 == 0) {
                        f = 21.0f;
                    } else {
                        f = 53.0f;
                    }
                    int M = pm.M(f);
                    Paint paint = ave.q0;
                    if (i10 == 0) {
                        i2 = 204;
                    } else {
                        i2 = 90;
                    }
                    paint.setColor(Color.argb(i2, red, green, blue));
                    canvas.drawCircle(pm.M(22.0f), M, pm.M(11.0f), ave.q0);
                    int i11 = i9;
                    while (true) {
                        if (z8) {
                            i3 = 3;
                        } else {
                            i3 = 2;
                        }
                        if (i11 < i3) {
                            Paint paint2 = ave.q0;
                            if (i11 == 0) {
                                i4 = 204;
                            } else {
                                i4 = 90;
                            }
                            paint2.setColor(Color.argb(i4, red, green, blue));
                            float f6 = 72.0f;
                            if (z8) {
                                float M2 = pm.M(41.0f);
                                float M3 = M - pm.M(8.3f - (i11 * 7));
                                int measuredWidth = getMeasuredWidth();
                                if (i11 != 0) {
                                    f6 = 48.0f;
                                }
                                rectF.set(M2, M3, measuredWidth - pm.M(f6), M - pm.M(5.3f - f2));
                                canvas.drawRoundRect(rectF, pm.O(1.5f), pm.O(1.5f), ave.q0);
                            } else {
                                float M4 = pm.M(41.0f);
                                int i12 = i11 * 10;
                                float M5 = M - pm.M(7 - i12);
                                int measuredWidth2 = getMeasuredWidth();
                                if (i11 != 0) {
                                    f6 = 48.0f;
                                }
                                rectF.set(M4, M5, measuredWidth2 - pm.M(f6), M - pm.M(3 - i12));
                                canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
                            }
                            i11++;
                        }
                    }
                    i10++;
                    i8 = 2;
                    i9 = 0;
                }
                return;
            case 1:
                RectF rectF2 = (RectF) this.b;
                jj4 jj4Var = (jj4) this.e;
                int M6 = (jj4Var.q1 - jj4Var.u0) - pm.M(8.0f);
                getMeasuredHeight();
                int i13 = jj4Var.u0;
                int i14 = pm.m;
                int i15 = M6 + i14;
                if (this.c) {
                    int i16 = i14 << 1;
                    if (i15 + i13 < i16) {
                        i15 -= Math.min(i14, (i16 - i15) - i13);
                        f3 = 1.0f - Math.min(1.0f, (min << 1) / pm.m);
                    } else {
                        f3 = 1.0f;
                    }
                    int i17 = jj4Var.u0;
                    int i18 = i15 + i17;
                    int i19 = pm.m;
                    if (i18 < i19) {
                        i5 = Math.min(i19, (i19 - i15) - i17);
                    } else {
                        i5 = 0;
                    }
                } else {
                    i5 = 0;
                    f3 = 1.0f;
                }
                jj4Var.t0.setBounds(0, i15, getMeasuredWidth(), getMeasuredHeight());
                jj4Var.t0.draw(canvas);
                if (f3 != 1.0f) {
                    ave.q0.setColor(ave.v0(null, ave.b5, false));
                    rectF2.set(jj4Var.v0, jj4Var.u0 + i15, getMeasuredWidth() - jj4Var.v0, pm.M(24.0f) + jj4Var.u0 + i15);
                    canvas.drawRoundRect(rectF2, pm.M(12.0f) * f3, pm.M(12.0f) * f3, ave.q0);
                }
                if (i5 > 0) {
                    ave.q0.setColor(ave.v0(null, ave.b5, false));
                    canvas.drawRect(jj4Var.v0, pm.m - i5, getMeasuredWidth() - jj4Var.v0, pm.m, ave.q0);
                }
                if (i5 > pm.m / 2) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean bool = (Boolean) this.d;
                if (bool == null || bool.booleanValue() != z) {
                    if (pm.B(ave.u0(ave.b5, jj4Var.K0)) > 0.721f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (pm.B(ave.s(ave.u0(ave.m8, jj4Var.K0), 855638016)) > 0.721f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.d = Boolean.valueOf(z);
                    if (!z) {
                        z2 = z3;
                    }
                    pm.s3(jj4Var.getWindow(), z2);
                    return;
                }
                return;
            case 2:
                RectF rectF3 = (RectF) this.b;
                qw5 qw5Var = (qw5) this.e;
                int M7 = (qw5Var.S1 - qw5Var.u0) - pm.M(8.0f);
                int M8 = pm.M(36.0f) + getMeasuredHeight();
                int i20 = qw5Var.u0;
                int i21 = pm.m;
                int i22 = M7 + i21;
                int i23 = (M8 + i20) - i21;
                if (this.c) {
                    z4 = true;
                    int i24 = i21 << 1;
                    if (i22 + i20 < i24) {
                        int min2 = Math.min(i21, (i24 - i22) - i20);
                        i22 -= min2;
                        i23 += min2;
                        f4 = 1.0f - Math.min(1.0f, (min2 << 1) / pm.m);
                    } else {
                        f4 = 1.0f;
                    }
                    int i25 = qw5Var.u0;
                    int i26 = i22 + i25;
                    int i27 = pm.m;
                    if (i26 < i27) {
                        i6 = Math.min(i27, (i27 - i22) - i25);
                    } else {
                        i6 = 0;
                    }
                } else {
                    z4 = true;
                    i6 = 0;
                    f4 = 1.0f;
                }
                qw5Var.t0.setBounds(0, i22, getMeasuredWidth(), pm.M(10.0f) + i23 + pm.n);
                qw5Var.t0.draw(canvas);
                if (f4 != 1.0f) {
                    ave.q0.setColor(ave.v0(null, ave.b5, false));
                    rectF3.set(qw5Var.v0, qw5Var.u0 + i22, getMeasuredWidth() - qw5Var.v0, pm.M(24.0f) + qw5Var.u0 + i22);
                    canvas.drawRoundRect(rectF3, pm.M(12.0f) * f4, pm.M(12.0f) * f4, ave.q0);
                }
                if (i6 > 0) {
                    ave.q0.setColor(ave.v0(null, ave.b5, false));
                    canvas.drawRect(qw5Var.v0, pm.m - i6, getMeasuredWidth() - qw5Var.v0, pm.m, ave.q0);
                }
                if (i6 > pm.m / 2) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                Boolean bool2 = (Boolean) this.d;
                if (bool2 == null || bool2.booleanValue() != z5) {
                    if (pm.B(ave.u0(ave.b5, qw5Var.K0)) > 0.721f) {
                        z6 = z4;
                    } else {
                        z6 = false;
                    }
                    if (pm.B(ave.s(ave.u0(ave.m8, qw5Var.K0), 855638016)) > 0.721f) {
                        z7 = z4;
                    } else {
                        z7 = false;
                    }
                    this.d = Boolean.valueOf(z5);
                    if (!z5) {
                        z6 = z7;
                    }
                    pm.s3(qw5Var.getWindow(), z6);
                    return;
                }
                return;
            case 3:
            default:
                super.onDraw(canvas);
                return;
            case 4:
                RectF rectF4 = (RectF) this.b;
                vc8 vc8Var = (vc8) this.e;
                Paint paint3 = vc8Var.t1;
                int i28 = vc8Var.u1 - vc8Var.u0;
                int M9 = pm.M(30.0f) + getMeasuredHeight() + vc8Var.u0;
                float M10 = pm.M(12.0f);
                int i29 = vc8Var.u0;
                if (i28 + i29 < M10) {
                    f5 = 1.0f - Math.min(1.0f, ((M10 - i28) - i29) / M10);
                } else {
                    f5 = 1.0f;
                }
                int i30 = pm.m;
                vc8Var.t0.setBounds(0, i28 + i30, getMeasuredWidth(), M9 - i30);
                vc8Var.t0.draw(canvas);
                if (f5 != 1.0f) {
                    paint3.setColor(ave.u0(ave.b5, vc8Var.K0));
                    rectF4.set(vc8Var.v0, vc8Var.u0 + i7, getMeasuredWidth() - vc8Var.v0, pm.M(24.0f) + vc8Var.u0 + i7);
                    float f7 = M10 * f5;
                    canvas.drawRoundRect(rectF4, f7, f7, paint3);
                }
                int u0 = ave.u0(ave.b5, vc8Var.K0);
                paint3.setColor(Color.argb((int) (vc8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
                canvas.drawRect(vc8Var.v0, 0.0f, getMeasuredWidth() - vc8Var.v0, pm.m, paint3);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((xa2) this.d).f);
                accessibilityNodeInfo.setCheckable(true);
                if (this.c) {
                    i = 2131752147;
                } else {
                    i = 2131752148;
                }
                accessibilityNodeInfo.setContentDescription(rf6.M0(i, null));
                return;
            case 3:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                jj4 jj4Var = (jj4) this.e;
                if (motionEvent.getAction() == 0 && jj4Var.q1 != 0 && motionEvent.getY() < jj4Var.q1) {
                    jj4Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 2:
                qw5 qw5Var = (qw5) this.e;
                if (motionEvent.getAction() == 0 && qw5Var.S1 != 0 && motionEvent.getY() < qw5Var.S1) {
                    qw5Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                vc8 vc8Var = (vc8) this.e;
                if (motionEvent.getAction() == 0 && vc8Var.u1 != 0 && motionEvent.getY() < vc8Var.u1 && vc8Var.n1.getAlpha() == 0.0f) {
                    vc8Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((jj4) this.e).A0();
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((qw5) this.e).D0();
                return;
            case 3:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 4:
                vc8 vc8Var = (vc8) this.e;
                vc8Var.s1 = true;
                super.onLayout(z, i, i2, i3, i4);
                vc8Var.s1 = false;
                vc8Var.z0(false);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        float f = 80.0f;
        boolean z = false;
        switch (this.a) {
            case 1:
                int size = View.MeasureSpec.getSize(i2);
                jj4 jj4Var = (jj4) this.e;
                pv pvVar = jj4Var.l1;
                jj4Var.r1 = true;
                int i5 = jj4Var.v0;
                setPadding(i5, pm.m, i5, 0);
                jj4Var.r1 = false;
                int M = pm.M(48.0f);
                int M2 = pm.M(48.0f);
                int i6 = jj4Var.u0;
                int b = (jj4Var.m1.b() * M2) + M + i6 + pm.m;
                int i7 = size / 5;
                if (b < i7 * 3.2d) {
                    i3 = 0;
                } else {
                    i3 = i7 << 1;
                }
                if (i3 != 0 && b < size) {
                    i3 -= size - b;
                }
                if (i3 != 0) {
                    i6 = i3;
                }
                if (pvVar.getPaddingTop() != i6) {
                    jj4Var.r1 = true;
                    pvVar.setPadding(pm.M(10.0f), i6, pm.M(10.0f), 0);
                    jj4Var.r1 = false;
                }
                if (b >= size) {
                    z = true;
                }
                this.c = z;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(b, size), 1073741824));
                return;
            case 2:
                int size2 = View.MeasureSpec.getSize(i2);
                qw5 qw5Var = (qw5) this.e;
                qw5Var.T1 = true;
                int i8 = qw5Var.v0;
                setPadding(i8, pm.m, i8, 0);
                qw5Var.T1 = false;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
                this.c = true;
                return;
            case 3:
                if (!this.c) {
                    f = 50.0f;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(f), 1073741824));
                return;
            case 4:
                int size3 = View.MeasureSpec.getSize(i2);
                this.c = true;
                vc8 vc8Var = (vc8) this.e;
                sc8 sc8Var = vc8Var.l1;
                int i9 = vc8Var.v0;
                setPadding(i9, pm.m, i9, 0);
                this.c = false;
                int paddingTop = size3 - getPaddingTop();
                View.MeasureSpec.getSize(i);
                ((FrameLayout.LayoutParams) vc8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                this.c = true;
                int M3 = pm.M(80.0f);
                g88 g88Var = vc8Var.k1;
                int i10 = ((vc8) g88Var.b).x1;
                for (int i11 = 0; i11 < i10; i11++) {
                    ViewGroup y0 = g88Var.y0((Activity) this.d, i11);
                    y0.measure(i, 0);
                    M3 += y0.getMeasuredHeight();
                }
                if (M3 < paddingTop) {
                    i4 = paddingTop - M3;
                } else {
                    i4 = paddingTop / 5;
                }
                if (sc8Var.getPaddingTop() != i4) {
                    sc8Var.getPaddingTop();
                    sc8Var.setPadding(0, i4, 0, 0);
                }
                this.c = false;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size3, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 6:
                super.onSizeChanged(i, i2, i3, i4);
                c0g c0gVar = (c0g) this.e;
                c0gVar.m0 = -1;
                c0gVar.b(c0gVar.g0, c0gVar.j0);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (((jj4) this.e).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 2:
                if (((qw5) this.e).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            case 3:
            default:
                return super.onTouchEvent(motionEvent);
            case 4:
                if (((vc8) this.e).L || !super.onTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!((jj4) this.e).r1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!((qw5) this.e).T1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
            default:
                super.requestLayout();
                return;
            case 4:
                if (!this.c) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    public ya2(jj4 jj4Var, Activity activity) {
        super(activity);
        this.a = (byte) 1;
        this.e = jj4Var;
        this.b = new RectF();
    }

    public ya2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.c = true;
                setBackgroundColor(-15066598);
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(-1);
                textView.setGravity(17);
                textView.setBackground(ave.d0(-12763843, 0, -1));
                textView.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
                textView.setText(rf6.M0(2131752532, null).toUpperCase());
                textView.setTypeface(pm.o());
                addView(textView, g2i.e(-2, -1, 51));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(-1);
                textView2.setGravity(17);
                textView2.setBackgroundDrawable(ave.d0(-12763843, 0, -1));
                textView2.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
                textView2.setText(rf6.M0(2131745163, null).toUpperCase());
                textView2.setTypeface(pm.o());
                addView(textView2, g2i.e(-2, -1, 53));
                TextView textView3 = new TextView(context);
                this.e = textView3;
                textView3.setTypeface(pm.o());
                textView3.setTextSize(1, 13.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                textView3.setBackgroundResource(2131232564);
                textView3.setMinWidth(pm.M(23.0f));
                textView3.setPadding(pm.M(8.0f), 0, pm.M(8.0f), pm.M(1.0f));
                addView(textView3, g2i.d(-2, 23.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
                return;
            default:
                return;
        }
    }

    public ya2(qw5 qw5Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.e = qw5Var;
        this.b = new RectF();
    }

    public ya2(vc8 vc8Var, Activity activity, Activity activity2) {
        super(activity);
        this.a = (byte) 4;
        this.e = vc8Var;
        this.d = activity2;
        this.b = new RectF();
    }

    public ya2(c0g c0gVar, Context context) {
        super(context);
        this.a = (byte) 6;
        this.e = c0gVar;
        this.d = new Matrix();
        this.b = new float[8];
        setClipChildren(false);
        setClipToPadding(false);
    }
}
