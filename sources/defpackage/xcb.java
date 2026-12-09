package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xcb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final fdb e;

    public xcb(fdb fdbVar, Context context) {
        super(context);
        this.e = fdbVar;
        this.b = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        Paint paint;
        boolean z;
        boolean z2;
        int min;
        fdb fdbVar = this.e;
        int M = bm.M(6.0f) + (fdbVar.U1 - fdbVar.r0);
        int M2 = (fdbVar.U1 - fdbVar.r0) - bm.M(13.0f);
        int i2 = bm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        boolean z3 = true;
        if (this.c) {
            int i5 = fdbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = fdbVar.r0;
            int i8 = i3 + i7;
            int i9 = bm.m;
            if (i8 < i9) {
                i = Math.min(i9, (i9 - i3) - i7);
            } else {
                i = 0;
            }
        } else {
            i = 0;
            f = 1.0f;
        }
        fdbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        fdbVar.q0.draw(canvas);
        int i10 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i10 != 0) {
            nwb.s0.setColor(nwb.w0(nwb.h5, fdbVar.H0));
            rectF.set(fdbVar.s0, fdbVar.r0 + i3, getMeasuredWidth() - fdbVar.s0, bm.M(24.0f) + fdbVar.r0 + i3);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, nwb.s0);
        }
        int M3 = bm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, bm.M(4.0f) + i4);
        nwb.s0.setColor(nwb.w0(nwb.xj, fdbVar.H0));
        nwb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - bm.m) / bm.M(16.0f))) * paint.getAlpha()));
        canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), nwb.s0);
        if (i > bm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (bm.B(nwb.w0(nwb.h5, fdbVar.H0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bm.B(nwb.v(nwb.w0(nwb.s8, fdbVar.H0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.q3(fdbVar.getWindow(), z2);
        }
        if (i > 0) {
            nwb.s0.setColor(nwb.w0(nwb.h5, fdbVar.H0));
            canvas.drawRect(fdbVar.s0, bm.m - i, getMeasuredWidth() - fdbVar.s0, bm.m, nwb.s0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            fdb fdbVar = this.e;
            if (fdbVar.U1 != 0 && motionEvent.getY() < fdbVar.U1) {
                fdbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        fdb fdbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            bdb bdbVar = fdbVar.j1;
            if (bdbVar != null && fdbVar.M1 != null) {
                bdbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        fdbVar.P0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i3;
        int max;
        int i4;
        int i5;
        int i6;
        float f;
        int size = View.MeasureSpec.getSize(i2);
        fdb fdbVar = this.e;
        ArrayList arrayList = fdbVar.N1;
        boolean z = true;
        fdbVar.W1 = true;
        int i7 = fdbVar.s0;
        setPadding(i7, bm.m, i7, 0);
        fdbVar.W1 = false;
        if (fdbVar.F0()) {
            int measuredWidth = fdbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            bdb bdbVar = fdbVar.j1;
            if (bm.R1()) {
                f = 60.0f;
            } else {
                f = 45.0f;
            }
            bdbVar.d = Math.max(1, measuredWidth / bm.M(f));
            int size2 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / fdbVar.j1.d;
            fdbVar.E1 = size2;
            fdbVar.F1 = size2;
        } else {
            fdbVar.j1.d = 5;
            fdbVar.E1 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / fdbVar.j1.d;
            fdbVar.F1 = bm.M(82.0f);
        }
        float f2 = fdbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fdbVar.i1.getLayoutParams();
        int i8 = 3;
        if (arrayList != null) {
            i5 = (Math.max(3, (int) Math.ceil(arrayList.size() / f2)) * fdbVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + fdbVar.r0 + bm.m;
        } else {
            if (fdbVar.M1 != null) {
                i4 = (fdbVar.j1.n * fdbVar.F1) + (fdbVar.M1.size() * bm.M(60.0f)) + bm.M(8.0f) + marginLayoutParams.bottomMargin + fdbVar.r0;
                max = bm.M(24.0f);
            } else {
                int M = bm.M(48.0f) + marginLayoutParams.bottomMargin;
                if (fdbVar.F0()) {
                    i8 = 2;
                }
                if (fdbVar.I1 != null) {
                    i3 = (int) Math.ceil(tL_messages_stickerSet.documents.size() / f2);
                } else {
                    i3 = 0;
                }
                max = (Math.max(i8, i3) * fdbVar.F1) + M + fdbVar.r0;
                i4 = bm.m;
            }
            i5 = i4 + max;
        }
        if (fdbVar.F0()) {
            i5 = (int) ((fdbVar.F1 * 0.15f) + i5);
        }
        float f3 = size / 5.0f;
        if (i5 < f3 * 3.2d) {
            i6 = 0;
        } else {
            i6 = (int) (f3 * 2.0f);
        }
        if (i6 != 0 && i5 < size) {
            i6 -= size - i5;
        }
        if (i6 == 0) {
            i6 = fdbVar.r0;
        }
        if (fdbVar.M1 != null) {
            i6 += bm.M(8.0f);
        }
        if (fdbVar.i1.getPaddingTop() != i6) {
            fdbVar.W1 = true;
            fdbVar.i1.setPadding(bm.M(10.0f), i6, bm.M(10.0f), bm.M(8.0f));
            fdbVar.A1.setPadding(0, i6, 0, 0);
            fdbVar.W1 = false;
        }
        if (i5 < size) {
            z = false;
        }
        this.c = z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i5, size), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.e.W1) {
            return;
        }
        super.requestLayout();
    }
}
