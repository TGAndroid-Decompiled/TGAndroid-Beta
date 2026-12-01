package defpackage;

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
public final class y0a extends qb9 {
    public final byte f3;
    public final Object g3;

    public y0a(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }

    @Override
    public final boolean L0(View view, float f, float f2) {
        switch (this.f3) {
            case 4:
                return true;
            case 7:
                if (!((tnc) this.g3).n) {
                    return true;
                }
                int M = gl.M(6.0f);
                RectF rectF = ((rnc) view).c;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return true;
                }
                return false;
            default:
                return super.L0(view, f, f2);
        }
    }

    @Override
    public final boolean W0() {
        switch (this.f3) {
            case 6:
                if (getAdapter() != null && ((xgc) this.g3).x1 && getAdapter().b() <= 2) {
                    return true;
                }
                return false;
            default:
                return super.W0();
        }
    }

    @Override
    public final Integer a1(int i) {
        int i2;
        switch (this.f3) {
            case 0:
                return 0;
            case 1:
            default:
                return super.a1(i);
            case 2:
                i2 = ((SessionsActivity) this.g3).terminateAllSessionsRow;
                vsb vsbVar = this.o2;
                if (i == i2) {
                    return Integer.valueOf(zsb.p1(0.1f, zsb.v0(zsb.p7, vsbVar)));
                }
                return Integer.valueOf(zsb.v0(zsb.i6, vsbVar));
        }
    }

    @Override
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        switch (this.f3) {
            case 7:
                super.addView(view, i, layoutParams);
                if (((tnc) this.g3).W) {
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
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f3) {
            case 1:
                fk3 fk3Var = (fk3) this.g3;
                a86 a86Var = fk3Var.f0;
                fd3 fd3Var = fk3Var.d0;
                y1a y1aVar = fk3Var.e0;
                if (y1aVar != null && fd3Var != null && a86Var != null && y1aVar.n0) {
                    canvas.save();
                    invalidate();
                    int b = y1aVar.b() - 1;
                    int i = 0;
                    while (true) {
                        if (i < getChildCount()) {
                            View childAt = getChildAt(i);
                            if (RecyclerView.S(childAt) == b) {
                                canvas.clipRect(0.0f, 0.0f, getWidth(), childAt.getTranslationY() + childAt.getBottom());
                            } else {
                                i++;
                            }
                        }
                    }
                }
                super.dispatchDraw(canvas);
                if (y1aVar != null && fd3Var != null && a86Var != null && y1aVar.n0) {
                    canvas.restore();
                }
                if (y1aVar != null && y1aVar.p0 != null) {
                    canvas.save();
                    canvas.translate(y1aVar.p0.getLeft(), y1aVar.p0.getTranslationY() + y1aVar.p0.getTop());
                    y1aVar.p0.draw(canvas);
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
        switch (this.f3) {
            case 0:
                LinearLayout linearLayout = ((g1a) this.g3).f;
                if (linearLayout != null && linearLayout.getAlpha() > 0.5f) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float floatValue;
        float floatValue2;
        switch (this.f3) {
            case 5:
                q9b q9bVar = (q9b) this.g3;
                dp dpVar = q9bVar.b2;
                if ((view instanceof u7b) && q9bVar.H1) {
                    int b = q9bVar.i1.U(view).b();
                    canvas.save();
                    ArrayList arrayList = (ArrayList) dpVar.d;
                    float f = 0.0f;
                    if (arrayList.isEmpty()) {
                        floatValue = 0.0f;
                    } else {
                        floatValue = ((Float) arrayList.get(b - ((b / 6) * 6))).floatValue();
                    }
                    canvas.rotate(floatValue, (view.getMeasuredWidth() / 2.0f) + view.getLeft(), (view.getMeasuredHeight() / 2.0f) + view.getTop());
                    ArrayList arrayList2 = (ArrayList) dpVar.e;
                    if (arrayList2.isEmpty()) {
                        floatValue2 = 0.0f;
                    } else {
                        floatValue2 = ((Float) arrayList2.get(b - ((b / 6) * 6))).floatValue();
                    }
                    ArrayList arrayList3 = (ArrayList) dpVar.f;
                    if (!arrayList3.isEmpty()) {
                        f = ((Float) arrayList3.get(b - ((b / 6) * 6))).floatValue();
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
        byte b = this.f3;
        vsb vsbVar = this.o2;
        Object obj = this.g3;
        switch (b) {
            case 3:
                boolean h = vx2.e().h(motionEvent, ((apa) obj).h1, null, vsbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 4:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 5:
                q9b q9bVar = (q9b) obj;
                if (q9bVar.H1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean h2 = vx2.e().h(motionEvent, q9bVar.i1, q9bVar.c2, vsbVar);
                if (super.onInterceptTouchEvent(motionEvent) || h2) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 4:
                ((bwa) this.g3).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (!((apa) obj).m1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
            default:
                super.requestLayout();
                return;
            case 5:
                if (!((q9b) obj).W1) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.f3) {
            case 7:
                super.setAlpha(f);
                ((tnc) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.f3) {
            case 6:
                super.setTranslationY(f);
                getLocationInWindow(new int[2]);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public y0a(KeyEvent.Callback callback, Context context, vsb vsbVar, byte b) {
        super(context, vsbVar);
        this.f3 = b;
        this.g3 = callback;
    }
}
