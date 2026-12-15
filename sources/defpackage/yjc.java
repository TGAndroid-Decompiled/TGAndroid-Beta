package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class yjc extends eg9 {
    public ob6 g3;
    public final tjc h3;
    public z06 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public fh9 m3;
    public boolean n3;

    public yjc(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar, int i3, int i4) {
        super(context, aybVar);
        this.n3 = true;
        if (i3 == -1) {
            wh2 wh2Var = new wh2(this, i4);
            this.g3 = wh2Var;
            setLayoutManager(wh2Var);
        } else {
            wjc wjcVar = new wjc(this, i3, (byte) 0);
            wjcVar.O = new kqa(this, wjcVar, (byte) 1);
            this.g3 = wjcVar;
            setLayoutManager(wjcVar);
        }
        tjc tjcVar = new tjc(this, context, i, i2, z, smcVar, aybVar);
        this.h3 = tjcVar;
        setAdapter(tjcVar);
        if (xmcVar != null) {
            setOnItemClickListener(new y0a(this, xmcVar, (byte) 21));
        }
        if (ymcVar != null) {
            setOnItemLongClickListener(new y0a(this, ymcVar, (byte) 22));
        }
        xjc xjcVar = new xjc(this);
        xjcVar.m = false;
        xjcVar.C = false;
        xjcVar.o(f73.h);
        xjcVar.n(350L);
        setItemAnimator(xjcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        bm.e0(this, new ip9(this, (byte) 25));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            tjc tjcVar = this.h3;
            if (i2 < tjcVar.E.size()) {
                iic G = tjcVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            tjc tjcVar = this.h3;
            if (i2 < tjcVar.E.size()) {
                iic G = tjcVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return a1(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            tjc tjcVar = this.h3;
            if (i < tjcVar.E.size()) {
                iic G = tjcVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return a1(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(smc smcVar, boolean z) {
        this.k3 = z;
        z06 z06Var = new z06(new z20(this, (byte) 8));
        this.i3 = z06Var;
        z06Var.h(this);
        this.h3.N = smcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            tjc tjcVar = this.h3;
            ArrayList arrayList = tjcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                qjc qjcVar = (qjc) arrayList.get(i2);
                int i3 = qjcVar.b;
                if (i3 >= 0) {
                    int i4 = qjcVar.a;
                    if (tjcVar.n) {
                        i = eyb.b5;
                    } else {
                        i = eyb.X5;
                    }
                    int u0 = eyb.u0(i, tjcVar.x);
                    if (i3 >= i4 && i4 >= 0 && i3 >= 0) {
                        int i5 = Integer.MAX_VALUE;
                        int i6 = Integer.MIN_VALUE;
                        for (int i7 = 0; i7 < getChildCount(); i7++) {
                            View childAt = getChildAt(i7);
                            if (childAt != null) {
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= i4 && T <= i3) {
                                    i5 = Math.min(top, i5);
                                    i6 = Math.max((int) ((childAt.getAlpha() * childAt.getHeight()) + top), i6);
                                }
                            }
                        }
                        if (i5 < i6) {
                            Paint paint = this.t2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.t2 = paint;
                            }
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i5, getWidth(), i6, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        ob6 ob6Var = this.g3;
        if (ob6Var instanceof pa4) {
            return ((pa4) ob6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        ob6 ob6Var = this.g3;
        if (ob6Var instanceof pa4) {
            ((pa4) ob6Var).x1(i);
        } else if (ob6Var != null && i != -1) {
            getContext();
            wjc wjcVar = new wjc(this, i, (byte) 1);
            wjcVar.O = new kqa(this, wjcVar, (byte) 2);
            this.g3 = wjcVar;
            setLayoutManager(wjcVar);
        }
    }

    @Override
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(fh9 fh9Var) {
    }

    public void P1(fh9 fh9Var) {
    }

    public void Q1(fh9 fh9Var) {
    }

    public void R1() {
    }

    public yjc(Context context, int i, int i2, boolean z, smc smcVar, xmc xmcVar, ymc ymcVar, ayb aybVar) {
        this(context, i, i2, z, smcVar, xmcVar, ymcVar, aybVar, -1, 1);
    }

    public yjc(e eVar, smc smcVar, xmc xmcVar, ymc ymcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, smcVar, xmcVar, ymcVar, eVar.getResourceProvider());
    }
}
