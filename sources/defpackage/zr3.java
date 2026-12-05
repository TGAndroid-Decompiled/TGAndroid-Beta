package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class zr3 extends sd9 {
    public final hvb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final pr8 h;
    public int n;
    public ur3 r;
    public final boolean s;

    public zr3(int i, hvb hvbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = hvbVar;
        pr8 pr8Var = new pr8(lvb.Ck, lvb.Dk, lvb.Ek, lvb.Fk, hvbVar);
        this.h = pr8Var;
        pr8Var.o = 0.0f;
        pr8Var.p = 0.0f;
        pr8Var.q = 1.0f;
        kh7 s1 = kh7.s1(i);
        String M0 = ag6.M0(2131749125, null);
        tr trVar = s1.n4;
        arrayList.add(new as3(trVar.w3.f(), trVar.x3.f(), M0, ag6.a0(null, null, 2131749126, Integer.valueOf(trVar.x3.f()))));
        String M02 = ag6.M0(2131746922, null);
        yt2 yt2Var = trVar.p1;
        arrayList.add(new as3(trVar.o1.f(), yt2Var.f(), M02, ag6.a0(null, null, 2131746923, Integer.valueOf(yt2Var.f()))));
        String M03 = ag6.M0(2131746263, null);
        yt2 yt2Var2 = trVar.q1;
        arrayList.add(new as3(trVar.s3.f(), yt2Var2.f(), M03, ag6.a0(null, null, 2131746264, Integer.valueOf(yt2Var2.f()))));
        String M04 = ag6.M0(2131745574, null);
        yt2 yt2Var3 = trVar.f1;
        arrayList.add(new as3(trVar.e1.f(), yt2Var3.f(), M04, ag6.a0(null, null, 2131745575, Integer.valueOf(yt2Var3.f()))));
        String M05 = ag6.M0(2131750796, null);
        yt2 yt2Var4 = trVar.h1;
        arrayList.add(new as3(trVar.g1.f(), yt2Var4.f(), M05, ag6.a0(null, null, 2131750797, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new as3(trVar.v1.f(), trVar.w1.f(), ag6.M0(2131753704, null), ag6.a0(null, null, 2131753705, Integer.valueOf(yt2Var4.f()))));
        arrayList.add(new as3(trVar.r1.f(), trVar.s1.f(), ag6.M0(2131752527, null), ag6.a0(null, null, 2131752528, Integer.valueOf(yt2Var4.f()))));
        String M06 = ag6.M0(2131750563, null);
        yt2 yt2Var5 = trVar.l1;
        arrayList.add(new as3(trVar.k1.f(), yt2Var5.f(), M06, ag6.a0(null, null, 2131750564, Integer.valueOf(yt2Var5.f()))));
        String M07 = ag6.M0(2131752172, null);
        yt2 yt2Var6 = trVar.n1;
        arrayList.add(new as3(trVar.m1.f(), yt2Var6.f(), M07, ag6.a0(null, null, 2131752173, Integer.valueOf(yt2Var6.f()))));
        arrayList.add(new as3(3, 4, ag6.M0(2131751767, null), ag6.a0(null, null, 2131751768, 4)));
        String M08 = ag6.M0(2131744987, null);
        yt2 yt2Var7 = trVar.c2;
        arrayList.add(new as3(trVar.b2.f(), yt2Var7.f(), M08, ag6.a0(null, null, 2131744988, Integer.valueOf(yt2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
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
    public final void t(ue9 ue9Var, int i) {
        if (ue9Var.f == 0) {
            bs3 bs3Var = (bs3) ue9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            bs3Var.a((as3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = bs3Var.c;
            limitPreviewView.G = ((as3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        cn4 cn4Var;
        Context context = viewGroup.getContext();
        hvb hvbVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? bs3Var = new bs3(context, hvbVar);
                ur3 ur3Var = this.r;
                LimitPreviewView limitPreviewView = bs3Var.c;
                limitPreviewView.setParentViewForGradien(ur3Var);
                limitPreviewView.setStaticGradinet(this.h);
                cn4Var = bs3Var;
            } else {
                cn4Var = new cn4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = io9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(qr8.c(context.getDrawable(2131232495), qr8.d().a));
            i2.addView(imageView, j0f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(ag6.M0(2131751306, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            jwb.X(textView, lvb.G6, hvbVar);
            textView.setTypeface(pl.o());
            i2.addView(textView, j0f.e(-2, -2, 16));
            b6Var.addView(i2, j0f.e(-2, -2, 17));
            cn4Var = b6Var;
        } else {
            cn4Var = new cn4(context, 64, (byte) 0);
        }
        return wx6.h(cn4Var, cn4Var, -1, -2);
    }
}
