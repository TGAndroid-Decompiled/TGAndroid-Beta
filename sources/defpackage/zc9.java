package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.SessionsActivity;
public final class zc9 extends gg9 {
    public final byte g3;
    public final Object h3;

    public zc9(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        switch (this.g3) {
            case 6:
                return true;
            case 9:
                if (!((gtc) this.h3).n) {
                    return true;
                }
                int M = bm.M(6.0f);
                RectF rectF = ((etc) view).c;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return true;
                }
                return false;
            default:
                return super.N0(view, f, f2);
        }
    }

    @Override
    public final boolean Y0() {
        switch (this.g3) {
            case 8:
                if (getAdapter() != null && ((jmc) this.h3).x1 && getAdapter().b() <= 2) {
                    return true;
                }
                return false;
            default:
                return super.Y0();
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.g3) {
            case 9:
                super.addView(view, i, layoutParams);
                if (((gtc) this.h3).W) {
                    view.setScaleX(0.3f);
                    view.setScaleY(0.3f);
                    view.setAlpha(0.0f);
                    return;
                }
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
                return;
            default:
                super.addView(view, i, layoutParams);
                return;
        }
    }

    @Override
    public final Integer c1(int i) {
        int i2;
        switch (this.g3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.c1(i);
            case 4:
                i2 = ((SessionsActivity) this.h3).terminateAllSessionsRow;
                cyb cybVar = this.o2;
                if (i == i2) {
                    return Integer.valueOf(gyb.p1(0.1f, gyb.u0(gyb.j7, cybVar)));
                }
                return Integer.valueOf(gyb.u0(gyb.c6, cybVar));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.g3) {
            case 3:
                vl3 vl3Var = (vl3) this.h3;
                qb6 qb6Var = vl3Var.f0;
                ve3 ve3Var = vl3Var.d0;
                f6a f6aVar = vl3Var.e0;
                if (f6aVar != null && ve3Var != null && qb6Var != null && f6aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = f6aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.T(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (f6aVar != null && ve3Var != null && qb6Var != null && f6aVar.n0) {
                    canvas.restore();
                }
                if (f6aVar != null && f6aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(f6aVar.p0.getLeft(), f6aVar.p0.getTranslationY() + f6aVar.p0.getTop());
                    f6aVar.p0.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                md9 md9Var = (md9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && md9Var.getPullingLeftProgress() > 0.95f) {
                        md9Var.o();
                    } else if (md9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = md9Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(md9Var.C0, 0.0f);
                        md9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new h29(md9Var, (byte) 8));
                        md9Var.z0.setDuration(150L);
                        md9Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
            default:
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                LinearLayout linearLayout = ((o5a) obj).f;
                if (linearLayout != null && linearLayout.getAlpha() > 0.5f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float floatValue;
        float floatValue2;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                ae9 ae9Var = ((md9) obj).m0;
                if (ae9Var != null && (view instanceof kd9) && ((kd9) view).e.equals(ae9Var)) {
                    return true;
                }
                return super.drawChild(canvas, view, j);
            case 7:
                seb sebVar = (seb) obj;
                eq eqVar = sebVar.b2;
                if ((view instanceof xcb) && sebVar.H1) {
                    int b2 = sebVar.i1.V(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) eqVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) eqVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) eqVar.f;
                    if (!arrayList3.isEmpty()) {
                        f = ((Float) arrayList3.get(b2 - ((b2 / 6) * 6))).floatValue();
                    }
                    canvas.translate(floatValue2, f);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    invalidate();
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.g3;
        cyb cybVar = this.o2;
        Object obj = this.h3;
        switch (b) {
            case 5:
                boolean h = iz2.e().h(motionEvent, ((qta) obj).h1, null, cybVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 6:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 7:
                seb sebVar = (seb) obj;
                if (sebVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = iz2.e().h(motionEvent, sebVar.i1, sebVar.c2, cybVar);
                if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((a5a) obj).a();
                return;
            case 6:
                ((a1b) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 5:
                if (!((qta) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 6:
            default:
                super.requestLayout();
                return;
            case 7:
                if (!((seb) obj).W1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.g3) {
            case 9:
                super.setAlpha(f);
                ((gtc) this.h3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.g3) {
            case 8:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public zc9(KeyEvent.Callback callback, Context context, cyb cybVar, byte b) {
        super(context, cybVar);
        this.g3 = b;
        this.h3 = callback;
    }
}
