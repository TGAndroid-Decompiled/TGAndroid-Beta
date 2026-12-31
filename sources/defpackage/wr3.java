package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class wr3 extends qb9 {
    public final wue c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final jq8 h;
    public int n;
    public rr3 r;
    public final boolean s;

    public wr3(int i, wue wueVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = wueVar;
        jq8 jq8Var = new jq8(ave.uk, ave.vk, ave.wk, ave.xk, wueVar);
        this.h = jq8Var;
        jq8Var.o = 0.0f;
        jq8Var.p = 0.0f;
        jq8Var.q = 1.0f;
        gg7 w1 = gg7.w1(i);
        String M0 = rf6.M0(2131749021, null);
        us usVar = w1.r4;
        arrayList.add(new xr3(usVar.D3.f(), usVar.E3.f(), M0, rf6.a0(null, null, 2131749022, Integer.valueOf(usVar.E3.f()))));
        String M02 = rf6.M0(2131746779, null);
        qs2 qs2Var = usVar.w1;
        arrayList.add(new xr3(usVar.v1.f(), qs2Var.f(), M02, rf6.a0(null, null, 2131746780, Integer.valueOf(qs2Var.f()))));
        String M03 = rf6.M0(2131746120, null);
        qs2 qs2Var2 = usVar.x1;
        arrayList.add(new xr3(usVar.z3.f(), qs2Var2.f(), M03, rf6.a0(null, null, 2131746121, Integer.valueOf(qs2Var2.f()))));
        String M04 = rf6.M0(2131745431, null);
        qs2 qs2Var3 = usVar.m1;
        arrayList.add(new xr3(usVar.l1.f(), qs2Var3.f(), M04, rf6.a0(null, null, 2131745432, Integer.valueOf(qs2Var3.f()))));
        String M05 = rf6.M0(2131750762, null);
        qs2 qs2Var4 = usVar.o1;
        arrayList.add(new xr3(usVar.n1.f(), qs2Var4.f(), M05, rf6.a0(null, null, 2131750763, Integer.valueOf(qs2Var4.f()))));
        arrayList.add(new xr3(usVar.C1.f(), usVar.D1.f(), rf6.M0(2131753673, null), rf6.a0(null, null, 2131753674, Integer.valueOf(qs2Var4.f()))));
        arrayList.add(new xr3(usVar.y1.f(), usVar.z1.f(), rf6.M0(2131752497, null), rf6.a0(null, null, 2131752498, Integer.valueOf(qs2Var4.f()))));
        String M06 = rf6.M0(2131750529, null);
        qs2 qs2Var5 = usVar.s1;
        arrayList.add(new xr3(usVar.r1.f(), qs2Var5.f(), M06, rf6.a0(null, null, 2131750530, Integer.valueOf(qs2Var5.f()))));
        String M07 = rf6.M0(2131752139, null);
        qs2 qs2Var6 = usVar.u1;
        arrayList.add(new xr3(usVar.t1.f(), qs2Var6.f(), M07, rf6.a0(null, null, 2131752140, Integer.valueOf(qs2Var6.f()))));
        arrayList.add(new xr3(3, 4, rf6.M0(2131751733, null), rf6.a0(null, null, 2131751734, 4)));
        String M08 = rf6.M0(2131744807, null);
        qs2 qs2Var7 = usVar.j2;
        arrayList.add(new xr3(usVar.i2.f(), qs2Var7.f(), M08, rf6.a0(null, null, 2131744808, Integer.valueOf(qs2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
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
    public final void t(rc9 rc9Var, int i) {
        if (rc9Var.f == 0) {
            yr3 yr3Var = (yr3) rc9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            yr3Var.a((xr3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = yr3Var.c;
            limitPreviewView.J = ((xr3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        gm4 gm4Var;
        Context context = viewGroup.getContext();
        wue wueVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? yr3Var = new yr3(context, wueVar);
                rr3 rr3Var = this.r;
                LimitPreviewView limitPreviewView = yr3Var.c;
                limitPreviewView.setParentViewForGradien(rr3Var);
                limitPreviewView.setStaticGradinet(this.h);
                gm4Var = yr3Var;
            } else {
                gm4Var = new gm4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? c6Var = new c6(context, (byte) 14);
            LinearLayout j = dd8.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(kq8.c(context.getDrawable(2131232502), kq8.d().a));
            j.addView(imageView, g2i.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(rf6.M0(2131751272, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            bwe.X(textView, ave.A6, wueVar);
            textView.setTypeface(pm.o());
            j.addView(textView, g2i.e(-2, -2, 16));
            c6Var.addView(j, g2i.e(-2, -2, 17));
            gm4Var = c6Var;
        } else {
            gm4Var = new gm4(context, 64, (byte) 0);
        }
        return zo6.j(gm4Var, gm4Var, -1, -2);
    }
}
