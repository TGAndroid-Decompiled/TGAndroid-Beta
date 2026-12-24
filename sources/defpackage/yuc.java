package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class yuc extends uo9 {
    public di6 i3;
    public final suc j3;
    public m76 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public vp9 o3;
    public boolean p3;

    public yuc(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar, int i3, int i4) {
        super(context, h8cVar);
        this.p3 = true;
        if (i3 == -1) {
            dk2 dk2Var = new dk2(this, i4);
            this.i3 = dk2Var;
            setLayoutManager(dk2Var);
        } else {
            vuc vucVar = new vuc(this, i3, (byte) 0);
            vucVar.O = new wuc(this, vucVar, (byte) 0);
            this.i3 = vucVar;
            setLayoutManager(vucVar);
        }
        suc sucVar = new suc(this, context, i, i2, z, dycVar, h8cVar);
        this.j3 = sucVar;
        setAdapter(sucVar);
        if (iycVar != null) {
            setOnItemClickListener(new l9a(this, iycVar, (byte) 23));
        }
        if (jycVar != null) {
            setOnItemLongClickListener(new l9a(this, jycVar, (byte) 24));
        }
        xuc xucVar = new xuc(this);
        xucVar.m = false;
        xucVar.C = false;
        xucVar.o(m93.h);
        xucVar.n(350L);
        setItemAnimator(xucVar);
    }

    @Override
    public final void A1(int i, float f, boolean z) {
        B1(new c52(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void H1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        cn.e0(this, new fz9(this, (byte) 27));
    }

    public final int I1(int i) {
        int i2 = 0;
        while (true) {
            suc sucVar = this.j3;
            if (i2 < sucVar.H.size()) {
                htc G = sucVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View J1(int i) {
        int i2 = 0;
        while (true) {
            suc sucVar = this.j3;
            if (i2 < sucVar.H.size()) {
                htc G = sucVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return b1(i2);
    }

    public final View K1(Object obj) {
        int i = 0;
        while (true) {
            suc sucVar = this.j3;
            if (i < sucVar.H.size()) {
                htc G = sucVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return b1(i);
    }

    public boolean L1() {
        return false;
    }

    public final void M1(dyc dycVar, boolean z) {
        this.m3 = z;
        m76 m76Var = new m76(new k40(this, (byte) 8));
        this.k3 = m76Var;
        m76Var.h(this);
        this.j3.Q = dycVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!h1()) {
            suc sucVar = this.j3;
            ArrayList arrayList = sucVar.K;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                puc pucVar = (puc) arrayList.get(i2);
                int i3 = pucVar.b;
                if (i3 >= 0) {
                    int i4 = pucVar.a;
                    if (sucVar.n) {
                        i = l8c.b5;
                    } else {
                        i = l8c.X5;
                    }
                    int u0 = l8c.u0(i, sucVar.x);
                    if (i3 >= i4 && i4 >= 0 && i3 >= 0) {
                        int i5 = Integer.MAX_VALUE;
                        int i6 = Integer.MIN_VALUE;
                        for (int i7 = 0; i7 < getChildCount(); i7++) {
                            View childAt = getChildAt(i7);
                            if (childAt != null) {
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= i4 && U <= i3) {
                                    i5 = Math.min(top, i5);
                                    i6 = Math.max((int) ((childAt.getAlpha() * childAt.getHeight()) + top), i6);
                                }
                            }
                        }
                        if (i5 < i6) {
                            Paint paint = this.w2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.w2 = paint;
                            }
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i5, getWidth(), i6, this.w2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        di6 di6Var = this.i3;
        if (di6Var instanceof df4) {
            return ((df4) di6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        di6 di6Var = this.i3;
        if (di6Var instanceof df4) {
            ((df4) di6Var).x1(i);
        } else if (di6Var != null && i != -1) {
            getContext();
            vuc vucVar = new vuc(this, i, (byte) 1);
            vucVar.O = new wuc(this, vucVar, (byte) 1);
            this.i3 = vucVar;
            setLayoutManager(vucVar);
        }
    }

    public void N1() {
    }

    public void O1() {
    }

    public void S1() {
    }

    public void P1(vp9 vp9Var) {
    }

    public void Q1(vp9 vp9Var) {
    }

    public void R1(vp9 vp9Var) {
    }

    public yuc(Context context, int i, int i2, boolean z, dyc dycVar, iyc iycVar, jyc jycVar, h8c h8cVar) {
        this(context, i, i2, z, dycVar, iycVar, jycVar, h8cVar, -1, 1);
    }

    public yuc(e eVar, dyc dycVar, iyc iycVar, jyc jycVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, dycVar, iycVar, jycVar, eVar.getResourceProvider());
    }
}
