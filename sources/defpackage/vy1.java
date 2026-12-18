package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vy1 extends FrameLayout {
    public final byte a;
    public final ChatActivityEnterView b;

    public vy1(ChatActivityEnterView chatActivityEnterView, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = chatActivityEnterView;
    }

    public final Boolean a(Canvas canvas, View view, long j) {
        return Boolean.valueOf(super.drawChild(canvas, view, j));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        RectF rectF;
        hn0 hn0Var;
        zm0 zm0Var;
        hn0 hn0Var2;
        switch (this.a) {
            case 3:
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.M1) {
                    float f4 = chatActivityEnterView.R1;
                    float f5 = 0.0f;
                    if (f4 > 0.0f) {
                        Paint paint = chatActivityEnterView.Q1;
                        int[] iArr = chatActivityEnterView.U1;
                        int[] iArr2 = chatActivityEnterView.T1;
                        float f6 = 1.0f;
                        float i = Utilities.i(f4 * 1.25f, 1.0f, 0.0f);
                        float i2 = Utilities.i((f4 - 0.18f) * 1.25f, 1.0f, 0.0f);
                        float height = getHeight();
                        float min = Math.min(height - cm.M(44.0f), chatActivityEnterView.g1(this));
                        float width = getWidth() - cm.M(2.5f);
                        gz1 gz1Var = chatActivityEnterView.N0;
                        int i3 = 0;
                        if (gz1Var != null && gz1Var.getVisibility() == 0) {
                            f = 44.0f;
                            RectF rectF2 = cm.P;
                            gz1Var.d(rectF2);
                            gz1Var.getLocationInWindow(iArr2);
                            getLocationInWindow(iArr);
                            float f7 = (iArr2[0] - iArr[0]) + rectF2.left;
                            if (f7 > cm.M(120.0f)) {
                                width = f7 - cm.M(6.0f);
                            }
                        } else {
                            f = 44.0f;
                        }
                        float f8 = 22.0f;
                        if (chatActivityEnterView.O1 == null && chatActivityEnterView.N1 != null) {
                            dd2 H0 = chatActivityEnterView.H0();
                            if (H0 != null && (hn0Var2 = H0.r) != null) {
                                zm0Var = hn0Var2.w;
                            } else {
                                zm0Var = null;
                            }
                            if (zm0Var != null) {
                                hn0 c = chatActivityEnterView.N1.c(this, zm0Var, false);
                                chatActivityEnterView.O1 = c;
                                c.s(cm.M(22.0f));
                                hn0 c2 = chatActivityEnterView.N1.c(this, zm0Var, false);
                                chatActivityEnterView.P1 = c2;
                                c2.s(cm.M(22.0f));
                            }
                        }
                        while (i3 < 2) {
                            if (i3 == 0) {
                                f2 = i;
                            } else {
                                f2 = i2;
                            }
                            if (f2 <= f5) {
                                f3 = f8;
                            } else {
                                if (i3 == 0) {
                                    rectF = cm.P;
                                    f3 = f8;
                                    rectF.set(f5, height - cm.M(f), cm.M(f), height);
                                } else {
                                    f3 = f8;
                                    rectF = cm.P;
                                    rectF.set(cm.M(48.0f), min, width, height);
                                }
                                float U1 = cm.U1(0.92f, f6, f2);
                                canvas.save();
                                canvas.scale(U1, U1, rectF.centerX(), height - (cm.M(f) / 2.0f));
                                if (i3 == 0) {
                                    hn0Var = chatActivityEnterView.O1;
                                } else {
                                    hn0Var = chatActivityEnterView.P1;
                                }
                                if (hn0Var != null) {
                                    hn0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    hn0Var.setAlpha((int) (f2 * 255.0f));
                                    hn0Var.draw(canvas);
                                } else {
                                    paint.setColor(j6c.p1(f2, chatActivityEnterView.L0(j6c.De)));
                                    canvas.drawRoundRect(rectF, cm.M(f3), cm.M(f3), paint);
                                }
                                canvas.restore();
                            }
                            i3++;
                            f8 = f3;
                            f5 = 0.0f;
                            f6 = 1.0f;
                        }
                    }
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        gz1 gz1Var;
        float x;
        switch (this.a) {
            case 2:
                if (motionEvent.getAction() != 10) {
                    float x2 = motionEvent.getX();
                    float y = motionEvent.getY();
                    for (int i = 0; i < getChildCount(); i++) {
                        View childAt = getChildAt(i);
                        if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f) {
                            float x3 = childAt.getX() + childAt.getWidth();
                            if (childAt == this.b.N0) {
                                x = x3 - gz1Var.l();
                            } else {
                                x = childAt.getX();
                            }
                            if (x2 >= x && x2 < x3 && y >= childAt.getY() && y < childAt.getY() + childAt.getHeight()) {
                            }
                        }
                    }
                    return false;
                }
                return super.dispatchHoverEvent(motionEvent);
            default:
                return super.dispatchHoverEvent(motionEvent);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                ex1 ex1Var = chatActivityEnterView.o0;
                if (ex1Var != null && ex1Var.getVisibility() == 0) {
                    return chatActivityEnterView.o0.dispatchTouchEvent(motionEvent);
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                float f = ChatActivityEnterView.j9;
                if (chatActivityEnterView.N && chatActivityEnterView.h9 != 2) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
        }
    }

    @Override
    public final boolean drawChild(final Canvas canvas, final View view, final long j) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 1:
                if (view != null && view == chatActivityEnterView.I0) {
                    return chatActivityEnterView.x0(canvas, new qvc() {
                        @Override
                        public final Object run() {
                            return vy1.this.a(canvas, view, j);
                        }
                    });
                }
                if (chatActivityEnterView.m6 && view == chatActivityEnterView.i1) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 2:
                if (view == chatActivityEnterView.N0 && chatActivityEnterView.l0) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 3:
                if (!this.b.M1 && super.hasOverlappingRendering()) {
                    return true;
                }
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                HashMap hashMap = this.b.F0;
                if (!hashMap.isEmpty()) {
                    for (int i5 = 0; i5 < getChildCount(); i5++) {
                        View childAt = getChildAt(i5);
                        Float f = (Float) hashMap.get(childAt);
                        if (f != null) {
                            childAt.setTranslationX(f.floatValue() - childAt.getLeft());
                            childAt.animate().translationX(0.0f).setDuration(150L).setInterpolator(i83.f).start();
                        }
                    }
                    hashMap.clear();
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        i83 i83Var;
        switch (this.a) {
            case 1:
                super.onMeasure(i, i2);
                int max = Math.max(cm.M(44.0f), getMeasuredHeight());
                ChatActivityEnterView chatActivityEnterView = this.b;
                ef4 ef4Var = chatActivityEnterView.W8;
                float f = ef4Var.f;
                if (f > 0.0f) {
                    if (ef4Var.h) {
                        f = ef4Var.g;
                    }
                    float f2 = max;
                    if (f != f2) {
                        ef4Var.d = chatActivityEnterView.I0();
                        ef4Var.e = (byte) 0;
                        i83 i83Var2 = fe2.V;
                        if (chatActivityEnterView.I1 > 0 && SystemClock.uptimeMillis() < chatActivityEnterView.I1 && (i83Var = chatActivityEnterView.J1) != null) {
                            i83Var2 = i83Var;
                        }
                        ef4Var.c = i83Var2;
                    }
                    ef4Var.a(f2);
                } else {
                    ef4Var.c(max);
                }
                chatActivityEnterView.T();
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onSizeChanged(i, i2, i3, i4);
                setPivotX(i - cm.M(22.0f));
                setPivotY(i2 - cm.M(22.0f));
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                float f = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                if (chatActivityEnterView.N && chatActivityEnterView.h9 != 2) {
                    return super.onTouchEvent(motionEvent);
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                this.b.I2(true);
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
