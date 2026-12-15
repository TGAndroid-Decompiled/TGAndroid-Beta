package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class ws3 extends dg9 {
    public final ayb c;
    public final int d;
    public final boolean e;
    public final ArrayList f;
    public final vt8 h;
    public int n;
    public rs3 r;
    public final boolean s;

    public ws3(int i, ayb aybVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.s = true;
        this.c = aybVar;
        vt8 vt8Var = new vt8(eyb.uk, eyb.vk, eyb.wk, eyb.xk, aybVar);
        this.h = vt8Var;
        vt8Var.o = 0.0f;
        vt8Var.p = 0.0f;
        vt8Var.q = 1.0f;
        mj7 s1 = mj7.s1(i);
        String M0 = ii6.M0(2131749100, null);
        gs gsVar = s1.n4;
        arrayList.add(new xs3(gsVar.u3.f(), gsVar.v3.f(), M0, ii6.a0(null, null, 2131749101, Integer.valueOf(gsVar.v3.f()))));
        String M02 = ii6.M0(2131746890, null);
        su2 su2Var = gsVar.n1;
        arrayList.add(new xs3(gsVar.m1.f(), su2Var.f(), M02, ii6.a0(null, null, 2131746891, Integer.valueOf(su2Var.f()))));
        String M03 = ii6.M0(2131746231, null);
        su2 su2Var2 = gsVar.o1;
        arrayList.add(new xs3(gsVar.q3.f(), su2Var2.f(), M03, ii6.a0(null, null, 2131746232, Integer.valueOf(su2Var2.f()))));
        String M04 = ii6.M0(2131745542, null);
        su2 su2Var3 = gsVar.d1;
        arrayList.add(new xs3(gsVar.c1.f(), su2Var3.f(), M04, ii6.a0(null, null, 2131745543, Integer.valueOf(su2Var3.f()))));
        String M05 = ii6.M0(2131750798, null);
        su2 su2Var4 = gsVar.f1;
        arrayList.add(new xs3(gsVar.e1.f(), su2Var4.f(), M05, ii6.a0(null, null, 2131750799, Integer.valueOf(su2Var4.f()))));
        arrayList.add(new xs3(gsVar.t1.f(), gsVar.u1.f(), ii6.M0(2131753705, null), ii6.a0(null, null, 2131753706, Integer.valueOf(su2Var4.f()))));
        arrayList.add(new xs3(gsVar.p1.f(), gsVar.q1.f(), ii6.M0(2131752529, null), ii6.a0(null, null, 2131752530, Integer.valueOf(su2Var4.f()))));
        String M06 = ii6.M0(2131750565, null);
        su2 su2Var5 = gsVar.j1;
        arrayList.add(new xs3(gsVar.i1.f(), su2Var5.f(), M06, ii6.a0(null, null, 2131750566, Integer.valueOf(su2Var5.f()))));
        String M07 = ii6.M0(2131752174, null);
        su2 su2Var6 = gsVar.l1;
        arrayList.add(new xs3(gsVar.k1.f(), su2Var6.f(), M07, ii6.a0(null, null, 2131752175, Integer.valueOf(su2Var6.f()))));
        arrayList.add(new xs3(3, 4, ii6.M0(2131751769, null), ii6.a0(null, null, 2131751770, 4)));
        String M08 = ii6.M0(2131744949, null);
        su2 su2Var7 = gsVar.a2;
        arrayList.add(new xs3(gsVar.Z1.f(), su2Var7.f(), M08, ii6.a0(null, null, 2131744950, Integer.valueOf(su2Var7.f()))));
        this.d = 1;
        this.e = true;
        this.d = arrayList.size() + 1;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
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
    public final void t(fh9 fh9Var, int i) {
        if (fh9Var.f == 0) {
            ys3 ys3Var = (ys3) fh9Var.a;
            int i2 = i - (this.e ? 1 : 0);
            ArrayList arrayList = this.f;
            ys3Var.a((xs3) arrayList.get(i2));
            LimitPreviewView limitPreviewView = ys3Var.c;
            limitPreviewView.G = ((xs3) arrayList.get(i2)).e;
            limitPreviewView.c = this.n;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        yn4 yn4Var;
        Context context = viewGroup.getContext();
        ayb aybVar = this.c;
        if (i != 1) {
            if (i != 2) {
                ?? ys3Var = new ys3(context, aybVar);
                rs3 rs3Var = this.r;
                LimitPreviewView limitPreviewView = ys3Var.c;
                limitPreviewView.setParentViewForGradien(rs3Var);
                limitPreviewView.setStaticGradinet(this.h);
                yn4Var = ys3Var;
            } else {
                yn4Var = new yn4(context, 16, (byte) 0);
            }
        } else if (this.s) {
            ?? b6Var = new b6(context, (byte) 12);
            LinearLayout i2 = qs9.i(context, 0);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(wt8.c(context.getDrawable(2131232497), wt8.d().a));
            i2.addView(imageView, j3f.d(40, 28.0f, 16, 0.0f, 0.0f, 8.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setText(ii6.M0(2131751308, null));
            textView.setGravity(17);
            textView.setTextSize(1, 20.0f);
            gzb.X(textView, eyb.A6, aybVar);
            textView.setTypeface(bm.o());
            i2.addView(textView, j3f.e(-2, -2, 16));
            b6Var.addView(i2, j3f.e(-2, -2, 17));
            yn4Var = b6Var;
        } else {
            yn4Var = new yn4(context, 64, (byte) 0);
        }
        return e37.h(yn4Var, yn4Var, -1, -2);
    }
}
