package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class zs3 extends ai9 {
    public final k0c c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final ov8 h;
    public int n;
    public us3 r;
    public final boolean s;

    public zs3(int i, k0c k0cVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = k0cVar;
        ov8 ov8Var = new ov8(p0c.uk, p0c.vk, p0c.wk, p0c.xk, k0cVar);
        this.h = ov8Var;
        ov8Var.o = 0.0f;
        ov8Var.p = 0.0f;
        ov8Var.q = 1.0f;
        pk7 u1 = pk7.u1(i);
        String M0 = wi6.M0(2131749051, null);
        gs gsVar = u1.n4;
        arrayList.add(new at3(gsVar.A3.f(), gsVar.B3.f(), M0, wi6.a0(null, null, 2131749052, Integer.valueOf(gsVar.B3.f()))));
        String M02 = wi6.M0(2131746840, null);
        qu2 qu2Var = gsVar.t1;
        arrayList.add(new at3(gsVar.s1.f(), qu2Var.f(), M02, wi6.a0(null, null, 2131746841, Integer.valueOf(qu2Var.f()))));
        String M03 = wi6.M0(2131746181, null);
        qu2 qu2Var2 = gsVar.u1;
        arrayList.add(new at3(gsVar.w3.f(), qu2Var2.f(), M03, wi6.a0(null, null, 2131746182, Integer.valueOf(qu2Var2.f()))));
        String M04 = wi6.M0(2131745492, null);
        qu2 qu2Var3 = gsVar.j1;
        arrayList.add(new at3(gsVar.i1.f(), qu2Var3.f(), M04, wi6.a0(null, null, 2131745493, Integer.valueOf(qu2Var3.f()))));
        String M05 = wi6.M0(2131750795, null);
        qu2 qu2Var4 = gsVar.l1;
        arrayList.add(new at3(gsVar.k1.f(), qu2Var4.f(), M05, wi6.a0(null, null, 2131750796, Integer.valueOf(qu2Var4.f()))));
        arrayList.add(new at3(gsVar.z1.f(), gsVar.A1.f(), wi6.M0(2131753705, null), wi6.a0(null, null, 2131753706, Integer.valueOf(qu2Var4.f()))));
        arrayList.add(new at3(gsVar.v1.f(), gsVar.w1.f(), wi6.M0(2131752529, null), wi6.a0(null, null, 2131752530, Integer.valueOf(qu2Var4.f()))));
        String M06 = wi6.M0(2131750562, null);
        qu2 qu2Var5 = gsVar.p1;
        arrayList.add(new at3(gsVar.o1.f(), qu2Var5.f(), M06, wi6.a0(null, null, 2131750563, Integer.valueOf(qu2Var5.f()))));
        String M07 = wi6.M0(2131752171, null);
        qu2 qu2Var6 = gsVar.r1;
        arrayList.add(new at3(gsVar.q1.f(), qu2Var6.f(), M07, wi6.a0(null, null, 2131752172, Integer.valueOf(qu2Var6.f()))));
        arrayList.add(new at3(3, 4, wi6.M0(2131751766, null), wi6.a0(null, null, 2131751767, 4)));
        String M08 = wi6.M0(2131744870, null);
        qu2 qu2Var7 = gsVar.g2;
        arrayList.add(new at3(gsVar.f2.f(), qu2Var7.f(), M08, wi6.a0(null, null, 2131744871, Integer.valueOf(qu2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final int b() {
        return this.d;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        if (cj9Var.f == 0) {
            bt3 bt3Var = (bt3) cj9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            bt3Var.a((at3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = bt3Var.c;
            limitPreviewView.G = ((at3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        vn4 vn4Var;
        Context context = viewGroup.getContext();
        k0c k0cVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? bt3Var = new bt3(context, k0cVar);
                us3 us3Var = this.r;
                LimitPreviewView limitPreviewView = bt3Var.c;
                limitPreviewView.setParentViewForGradien(us3Var);
                limitPreviewView.setStaticGradinet(this.h);
                vn4Var = bt3Var;
            } else {
                vn4Var = new vn4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = nu9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(pv8.c(context.getDrawable(2131232501), pv8.d().a));
            i2.addView(imageView, n6f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(wi6.M0(2131751305, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            r1c.X(textView, p0c.A6, k0cVar);
            textView.setTypeface(bm.o());
            i2.addView(textView, n6f.e(-2, -2, 16));
            b6Var.addView(i2, n6f.e(-2, -2, 17));
            vn4Var = b6Var;
        } else {
            vn4Var = new vn4(context, 64, (byte) 0);
        }
        return j47.h(vn4Var, vn4Var, -1, -2);
    }
}
