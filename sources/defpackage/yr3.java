package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class yr3 extends lc9 {
    public final stb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final gq8 h;
    public int n;
    public tr3 r;
    public final boolean s;

    public yr3(int i, stb stbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = stbVar;
        gq8 gq8Var = new gq8(wtb.Ck, wtb.Dk, wtb.Ek, wtb.Fk, stbVar);
        this.h = gq8Var;
        gq8Var.o = 0.0f;
        gq8Var.p = 0.0f;
        gq8Var.q = 1.0f;
        ah7 s1 = ah7.s1(i);
        String M0 = qf6.M0(2131749125, null);
        tr trVar = s1.n4;
        arrayList.add(new zr3(trVar.v3.f(), trVar.w3.f(), M0, qf6.a0(null, null, 2131749126, Integer.valueOf(trVar.w3.f()))));
        String M02 = qf6.M0(2131746962, null);
        yt2 yt2Var = trVar.o1;
        arrayList.add(new zr3(trVar.n1.f(), yt2Var.f(), M02, qf6.a0(null, null, 2131746963, Integer.valueOf(yt2Var.f()))));
        String M03 = qf6.M0(2131746303, null);
        yt2 yt2Var2 = trVar.p1;
        arrayList.add(new zr3(trVar.r3.f(), yt2Var2.f(), M03, qf6.a0(null, null, 2131746304, Integer.valueOf(yt2Var2.f()))));
        String M04 = qf6.M0(2131745614, null);
        yt2 yt2Var3 = trVar.e1;
        arrayList.add(new zr3(trVar.d1.f(), yt2Var3.f(), M04, qf6.a0(null, null, 2131745615, Integer.valueOf(yt2Var3.f()))));
        String M05 = qf6.M0(2131750796, null);
        yt2 yt2Var4 = trVar.g1;
        arrayList.add(new zr3(trVar.f1.f(), yt2Var4.f(), M05, qf6.a0(null, null, 2131750797, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new zr3(trVar.u1.f(), trVar.v1.f(), qf6.M0(2131753704, null), qf6.a0(null, null, 2131753705, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new zr3(trVar.q1.f(), trVar.r1.f(), qf6.M0(2131752527, null), qf6.a0(null, null, 2131752528, Integer.valueOf(yt2Var4.f()))));
        String M06 = qf6.M0(2131750563, null);
        yt2 yt2Var5 = trVar.k1;
        arrayList.add(new zr3(trVar.j1.f(), yt2Var5.f(), M06, qf6.a0(null, null, 2131750564, Integer.valueOf(yt2Var5.f()))));
        String M07 = qf6.M0(2131752172, null);
        yt2 yt2Var6 = trVar.m1;
        arrayList.add(new zr3(trVar.l1.f(), yt2Var6.f(), M07, qf6.a0(null, null, 2131752173, Integer.valueOf(yt2Var6.f()))));
        arrayList.add(new zr3(3, 4, qf6.M0(2131751767, null), qf6.a0(null, null, 2131751768, 4)));
        String M08 = qf6.M0(2131745027, null);
        yt2 yt2Var7 = trVar.b2;
        arrayList.add(new zr3(trVar.a2.f(), yt2Var7.f(), M08, qf6.a0(null, null, 2131745028, Integer.valueOf(yt2Var7.f()))));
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
            as3 as3Var = (as3) pd9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            as3Var.a((zr3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = as3Var.c;
            limitPreviewView.G = ((zr3) arrayList.get(i2)).e;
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
                ?? as3Var = new as3(context, stbVar);
                tr3 tr3Var = this.r;
                LimitPreviewView limitPreviewView = as3Var.c;
                limitPreviewView.setParentViewForGradien(tr3Var);
                limitPreviewView.setStaticGradinet(this.h);
                tm4Var = as3Var;
            } else {
                tm4Var = new tm4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = ep9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(hq8.c(context.getDrawable(2131232491), hq8.d().a));
            i2.addView(imageView, sye.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(qf6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            uub.X(textView, wtb.G6, stbVar);
            textView.setTypeface(pl.o());
            i2.addView(textView, sye.e(-2, -2, 16));
            b6Var.addView(i2, sye.e(-2, -2, 17));
            tm4Var = b6Var;
        } else {
            tm4Var = new tm4(context, 64, (byte) 0);
        }
        return x07.h(tm4Var, tm4Var, -1, -2);
    }
}
