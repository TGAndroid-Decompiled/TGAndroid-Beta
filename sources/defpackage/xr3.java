package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class xr3 extends kc9 {
    public final rtb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final fq8 h;
    public int n;
    public sr3 r;
    public final boolean s;

    public xr3(int i, rtb rtbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = rtbVar;
        fq8 fq8Var = new fq8(wtb.Ck, wtb.Dk, wtb.Ek, wtb.Fk, rtbVar);
        this.h = fq8Var;
        fq8Var.o = 0.0f;
        fq8Var.p = 0.0f;
        fq8Var.q = 1.0f;
        yg7 s1 = yg7.s1(i);
        String M0 = of6.M0(2131749125, null);
        sr srVar = s1.l4;
        arrayList.add(new yr3(srVar.v3.f(), srVar.w3.f(), M0, of6.a0(null, null, 2131749126, Integer.valueOf(srVar.w3.f()))));
        String M02 = of6.M0(2131746962, null);
        yt2 yt2Var = srVar.o1;
        arrayList.add(new yr3(srVar.n1.f(), yt2Var.f(), M02, of6.a0(null, null, 2131746963, Integer.valueOf(yt2Var.f()))));
        String M03 = of6.M0(2131746303, null);
        yt2 yt2Var2 = srVar.p1;
        arrayList.add(new yr3(srVar.r3.f(), yt2Var2.f(), M03, of6.a0(null, null, 2131746304, Integer.valueOf(yt2Var2.f()))));
        String M04 = of6.M0(2131745617, null);
        yt2 yt2Var3 = srVar.e1;
        arrayList.add(new yr3(srVar.d1.f(), yt2Var3.f(), M04, of6.a0(null, null, 2131745618, Integer.valueOf(yt2Var3.f()))));
        String M05 = of6.M0(2131750796, null);
        yt2 yt2Var4 = srVar.g1;
        arrayList.add(new yr3(srVar.f1.f(), yt2Var4.f(), M05, of6.a0(null, null, 2131750797, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new yr3(srVar.u1.f(), srVar.v1.f(), of6.M0(2131753704, null), of6.a0(null, null, 2131753705, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new yr3(srVar.q1.f(), srVar.r1.f(), of6.M0(2131752527, null), of6.a0(null, null, 2131752528, Integer.valueOf(yt2Var4.f()))));
        String M06 = of6.M0(2131750563, null);
        yt2 yt2Var5 = srVar.k1;
        arrayList.add(new yr3(srVar.j1.f(), yt2Var5.f(), M06, of6.a0(null, null, 2131750564, Integer.valueOf(yt2Var5.f()))));
        String M07 = of6.M0(2131752172, null);
        yt2 yt2Var6 = srVar.m1;
        arrayList.add(new yr3(srVar.l1.f(), yt2Var6.f(), M07, of6.a0(null, null, 2131752173, Integer.valueOf(yt2Var6.f()))));
        arrayList.add(new yr3(3, 4, of6.M0(2131751767, null), of6.a0(null, null, 2131751768, 4)));
        String M08 = of6.M0(2131745030, null);
        yt2 yt2Var7 = srVar.b2;
        arrayList.add(new yr3(srVar.a2.f(), yt2Var7.f(), M08, of6.a0(null, null, 2131745031, Integer.valueOf(yt2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(od9 od9Var) {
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
    public final void t(od9 od9Var, int i) {
        if (od9Var.f == 0) {
            zr3 zr3Var = (zr3) od9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            zr3Var.a((yr3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = zr3Var.c;
            limitPreviewView.G = ((yr3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        sm4 sm4Var;
        Context context = viewGroup.getContext();
        rtb rtbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? zr3Var = new zr3(context, rtbVar);
                sr3 sr3Var = this.r;
                LimitPreviewView limitPreviewView = zr3Var.c;
                limitPreviewView.setParentViewForGradien(sr3Var);
                limitPreviewView.setStaticGradinet(this.h);
                sm4Var = zr3Var;
            } else {
                sm4Var = new sm4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout j = cn9.j(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(gq8.c(context.getDrawable(2131232491), gq8.d().a));
            j.addView(imageView, sye.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(of6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            uub.X(textView, wtb.G6, rtbVar);
            textView.setTypeface(ol.o());
            j.addView(textView, sye.e(-2, -2, 16));
            b6Var.addView(j, sye.e(-2, -2, 17));
            sm4Var = b6Var;
        } else {
            sm4Var = new sm4(context, 64, (byte) 0);
        }
        return my6.h(sm4Var, sm4Var, -1, -2);
    }
}
