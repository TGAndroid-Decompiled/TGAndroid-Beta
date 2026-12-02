package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class xr3 extends lc9 {
    public final stb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final gq8 h;
    public int n;
    public sr3 r;
    public final boolean s;

    public xr3(int i, stb stbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = stbVar;
        gq8 gq8Var = new gq8(xtb.Ck, xtb.Dk, xtb.Ek, xtb.Fk, stbVar);
        this.h = gq8Var;
        gq8Var.o = 0.0f;
        gq8Var.p = 0.0f;
        gq8Var.q = 1.0f;
        zg7 s1 = zg7.s1(i);
        String M0 = pf6.M0(2131749125, null);
        sr srVar = s1.l4;
        arrayList.add(new yr3(srVar.u3.f(), srVar.v3.f(), M0, pf6.a0(null, null, 2131749126, Integer.valueOf(srVar.v3.f()))));
        String M02 = pf6.M0(2131746962, null);
        yt2 yt2Var = srVar.n1;
        arrayList.add(new yr3(srVar.m1.f(), yt2Var.f(), M02, pf6.a0(null, null, 2131746963, Integer.valueOf(yt2Var.f()))));
        String M03 = pf6.M0(2131746303, null);
        yt2 yt2Var2 = srVar.o1;
        arrayList.add(new yr3(srVar.q3.f(), yt2Var2.f(), M03, pf6.a0(null, null, 2131746304, Integer.valueOf(yt2Var2.f()))));
        String M04 = pf6.M0(2131745617, null);
        yt2 yt2Var3 = srVar.d1;
        arrayList.add(new yr3(srVar.c1.f(), yt2Var3.f(), M04, pf6.a0(null, null, 2131745618, Integer.valueOf(yt2Var3.f()))));
        String M05 = pf6.M0(2131750796, null);
        yt2 yt2Var4 = srVar.f1;
        arrayList.add(new yr3(srVar.e1.f(), yt2Var4.f(), M05, pf6.a0(null, null, 2131750797, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new yr3(srVar.t1.f(), srVar.u1.f(), pf6.M0(2131753704, null), pf6.a0(null, null, 2131753705, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new yr3(srVar.p1.f(), srVar.q1.f(), pf6.M0(2131752527, null), pf6.a0(null, null, 2131752528, Integer.valueOf(yt2Var4.f()))));
        String M06 = pf6.M0(2131750563, null);
        yt2 yt2Var5 = srVar.j1;
        arrayList.add(new yr3(srVar.i1.f(), yt2Var5.f(), M06, pf6.a0(null, null, 2131750564, Integer.valueOf(yt2Var5.f()))));
        String M07 = pf6.M0(2131752172, null);
        yt2 yt2Var6 = srVar.l1;
        arrayList.add(new yr3(srVar.k1.f(), yt2Var6.f(), M07, pf6.a0(null, null, 2131752173, Integer.valueOf(yt2Var6.f()))));
        arrayList.add(new yr3(3, 4, pf6.M0(2131751767, null), pf6.a0(null, null, 2131751768, 4)));
        String M08 = pf6.M0(2131745030, null);
        yt2 yt2Var7 = srVar.a2;
        arrayList.add(new yr3(srVar.Z1.f(), yt2Var7.f(), M08, pf6.a0(null, null, 2131745031, Integer.valueOf(yt2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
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
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 0) {
            zr3 zr3Var = (zr3) pd9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            zr3Var.a((yr3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = zr3Var.c;
            limitPreviewView.G = ((yr3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        tm4 tm4Var;
        Context context = viewGroup.getContext();
        stb stbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? zr3Var = new zr3(context, stbVar);
                sr3 sr3Var = this.r;
                LimitPreviewView limitPreviewView = zr3Var.c;
                limitPreviewView.setParentViewForGradien(sr3Var);
                limitPreviewView.setStaticGradinet(this.h);
                tm4Var = zr3Var;
            } else {
                tm4Var = new tm4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = dn9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(hq8.c(context.getDrawable(2131232491), hq8.d().a));
            j.addView(imageView, tye.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(pf6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            vub.X(textView, xtb.G6, stbVar);
            textView.setTypeface(ol.o());
            j.addView(textView, tye.e(-2, -2, 16));
            b6Var.addView(j, tye.e(-2, -2, 17));
            tm4Var = b6Var;
        } else {
            tm4Var = new tm4(context, 64, (byte) 0);
        }
        return ny6.h(tm4Var, tm4Var, -1, -2);
    }
}
