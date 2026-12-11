package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class whc extends ye9 {
    public pa6 g3;
    public final rhc h3;
    public a06 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public zf9 m3;
    public boolean n3;

    public whc(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar, int i3, int i4) {
        super(context, ewbVar);
        this.n3 = true;
        if (i3 == -1) {
            mh2 mh2Var = new mh2(this, i4);
            this.g3 = mh2Var;
            setLayoutManager(mh2Var);
        } else {
            uhc uhcVar = new uhc(this, i3, (byte) 0);
            uhcVar.O = new xoa(this, uhcVar, (byte) 1);
            this.g3 = uhcVar;
            setLayoutManager(uhcVar);
        }
        rhc rhcVar = new rhc(this, context, i, i2, z, qkcVar, ewbVar);
        this.h3 = rhcVar;
        setAdapter(rhcVar);
        if (vkcVar != null) {
            setOnItemClickListener(new n4a(this, vkcVar, (byte) 19));
        }
        if (wkcVar != null) {
            setOnItemLongClickListener(new n4a(this, wkcVar, (byte) 20));
        }
        vhc vhcVar = new vhc(this);
        vhcVar.m = false;
        vhcVar.C = false;
        vhcVar.o(r63.h);
        vhcVar.n(350L);
        setItemAnimator(vhcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        am.e0(this, new ox9(this, (byte) 23));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            rhc rhcVar = this.h3;
            if (i2 < rhcVar.E.size()) {
                ggc G = rhcVar.G(i2);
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
            rhc rhcVar = this.h3;
            if (i2 < rhcVar.E.size()) {
                ggc G = rhcVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return Z0(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            rhc rhcVar = this.h3;
            if (i < rhcVar.E.size()) {
                ggc G = rhcVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return Z0(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(qkc qkcVar, boolean z) {
        this.k3 = z;
        a06 a06Var = new a06(new z20(this, (byte) 8));
        this.i3 = a06Var;
        a06Var.h(this);
        this.h3.N = qkcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            rhc rhcVar = this.h3;
            ArrayList arrayList = rhcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ohc ohcVar = (ohc) arrayList.get(i2);
                int i3 = ohcVar.b;
                if (i3 >= 0) {
                    int i4 = ohcVar.a;
                    if (rhcVar.n) {
                        i = jwb.h5;
                    } else {
                        i = jwb.d6;
                    }
                    int w0 = jwb.w0(i, rhcVar.x);
                    if (i3 >= i4 && i4 >= 0 && i3 >= 0) {
                        int i5 = Integer.MAX_VALUE;
                        int i6 = Integer.MIN_VALUE;
                        for (int i7 = 0; i7 < getChildCount(); i7++) {
                            View childAt = getChildAt(i7);
                            if (childAt != null) {
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= i4 && S <= i3) {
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
                            paint.setColor(w0);
                            canvas.drawRect(0.0f, i5, getWidth(), i6, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        pa6 pa6Var = this.g3;
        if (pa6Var instanceof y94) {
            return ((y94) pa6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        pa6 pa6Var = this.g3;
        if (pa6Var instanceof y94) {
            ((y94) pa6Var).x1(i);
        } else if (pa6Var != null && i != -1) {
            getContext();
            uhc uhcVar = new uhc(this, i, (byte) 1);
            uhcVar.O = new xoa(this, uhcVar, (byte) 2);
            this.g3 = uhcVar;
            setLayoutManager(uhcVar);
        }
    }

    @Override
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 12), new ub((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(zf9 zf9Var) {
    }

    public void P1(zf9 zf9Var) {
    }

    public void Q1(zf9 zf9Var) {
    }

    public void R1() {
    }

    public whc(Context context, int i, int i2, boolean z, qkc qkcVar, vkc vkcVar, wkc wkcVar, ewb ewbVar) {
        this(context, i, i2, z, qkcVar, vkcVar, wkcVar, ewbVar, -1, 1);
    }

    public whc(e eVar, qkc qkcVar, vkc vkcVar, wkc wkcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, qkcVar, vkcVar, wkcVar, eVar.getResourceProvider());
    }
}
