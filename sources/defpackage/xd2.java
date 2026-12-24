package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xd2 extends uo9 {
    public final wd2 i3;
    public boolean j3;
    public final Paint k3;
    public final yd2 l3;

    public xd2(yd2 yd2Var, Context context) {
        super(context, null);
        this.l3 = yd2Var;
        this.j3 = false;
        this.k3 = new Paint(1);
        wd2 wd2Var = new wd2(this);
        this.i3 = wd2Var;
        setAdapter(wd2Var);
        setLayoutManager(new di6());
        setOnItemClickListener(new vd2(this));
        new m76(new k40(this, (byte) 4)).h(this);
    }

    public final void H1(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        TLRPC.TL_username tL_username2;
        int min;
        yd2 yd2Var = this.l3;
        ArrayList arrayList = yd2Var.R;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == tL_username) {
                int i3 = i2 + 1;
                if (i2 >= 0 && i2 < arrayList.size() && (tL_username2 = (TLRPC.TL_username) arrayList.get(i2)) != null) {
                    int i4 = -1;
                    if (tL_username2.active != z) {
                        tL_username2.active = z;
                        if (z) {
                            int i5 = 0;
                            while (true) {
                                if (i5 < arrayList.size()) {
                                    if (!((TLRPC.TL_username) arrayList.get(i5)).active) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    i5 = -1;
                                    break;
                                }
                            }
                            if (i5 >= 0) {
                                min = Math.max(0, i5 - 1);
                                i4 = min + 1;
                            }
                        } else {
                            int i6 = -1;
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                if (((TLRPC.TL_username) arrayList.get(i7)).active) {
                                    i6 = i7;
                                }
                            }
                            if (i6 >= 0) {
                                min = Math.min(arrayList.size() - 1, i6 + 1);
                                i4 = min + 1;
                            }
                        }
                    }
                    int i8 = 0;
                    while (true) {
                        if (i8 >= getChildCount()) {
                            break;
                        }
                        View childAt = getChildAt(i8);
                        if (RecyclerView.U(childAt) == i3) {
                            if (z2) {
                                cn.D3(childAt);
                            }
                            if (childAt instanceof wh1) {
                                wh1 wh1Var = (wh1) childAt;
                                wh1Var.setLoading(yd2Var.T.contains(tL_username2.username));
                                TLRPC.TL_username tL_username3 = wh1Var.w;
                                if (tL_username3 != null) {
                                    wh1Var.a(tL_username3, wh1Var.x, true, wh1Var.y);
                                }
                            }
                        } else {
                            i8++;
                        }
                    }
                    if (i4 >= 0 && i3 != i4) {
                        int i9 = i4 - 1;
                        wd2 wd2Var = this.i3;
                        ArrayList arrayList2 = wd2Var.c.l3.R;
                        if (i2 < arrayList2.size() && i9 < arrayList2.size()) {
                            arrayList2.add(i9, (TLRPC.TL_username) arrayList2.remove(i2));
                            wd2Var.j(i3, i4);
                            while (i < arrayList2.size()) {
                                i++;
                                wd2Var.g(i);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int U;
        int size = this.l3.R.size();
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && (U = RecyclerView.U(childAt)) >= 1 && U <= size) {
                i = Math.min(childAt.getTop(), i);
                i2 = Math.max(childAt.getBottom(), i2);
            }
        }
        if (i < i2) {
            int u0 = l8c.u0(l8c.X5, this.r2);
            Paint paint = this.k3;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
