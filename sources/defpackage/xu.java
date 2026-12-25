package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class xu implements View.OnClickListener {
    public final byte a;
    public final o b;

    public xu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void onClick(View view) {
        Typeface typeface;
        Typeface create;
        Typeface typeface2;
        Typeface typeface3;
        boolean z;
        byte b = this.a;
        int i = 0;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (oVar.y0[0].e()) {
                    if (oVar.y0[0].getWebView() != null) {
                        oVar.y0[0].getWebView().findNext(false);
                        return;
                    }
                    return;
                }
                oVar.U(oVar.K - 1);
                return;
            case 1:
                if (oVar.y0[0].e()) {
                    if (oVar.y0[0].getWebView() != null) {
                        oVar.y0[0].getWebView().findNext(true);
                        return;
                    }
                    return;
                }
                oVar.U(oVar.K + 1);
                return;
            case 2:
                vv vvVar = oVar.l0;
                if (vvVar.a0) {
                    vvVar.h(false);
                    return;
                } else if (vvVar.d0) {
                    vvVar.k(false);
                    return;
                } else {
                    if (oVar.G()) {
                        m mVar = oVar.y0[0];
                        if (mVar.s) {
                            if (mVar.e() && mVar.getWebView() != null) {
                                mVar.getWebView().goBack();
                                return;
                            }
                            return;
                        }
                    }
                    if (oVar.h0.size() > 1) {
                        oVar.D();
                        return;
                    }
                    sy syVar = oVar.O;
                    if (syVar != null) {
                        syVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                sy syVar2 = oVar.O;
                if (syVar2 != null) {
                    syVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    me meVar = oVar.X0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) meVar.b).a(z, true);
                }
                ny nyVar = o.k1;
                int i3 = oVar.a;
                nyVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface r1 = cn.r1("fonts/ritalic.ttf");
                    Typeface o = cn.o();
                    create = cn.r1("fonts/rmediumitalic.ttf");
                    typeface3 = r1;
                    typeface2 = o;
                } else {
                    typeface = Typeface.SERIF;
                    Typeface create2 = Typeface.create("serif", 2);
                    Typeface create3 = Typeface.create("serif", 1);
                    create = Typeface.create("serif", 3);
                    typeface2 = create3;
                    typeface3 = create2;
                }
                Typeface typeface4 = typeface;
                Typeface typeface5 = create;
                for (int i4 = 0; i4 < nyVar.t.size(); i4++) {
                    ny.b(nyVar.t.keyAt(i4), (TextPaint) nyVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < nyVar.s.size(); i5++) {
                    ny.b(nyVar.s.keyAt(i5), (TextPaint) nyVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < nyVar.q.size(); i6++) {
                    ny.b(nyVar.q.keyAt(i6), (TextPaint) nyVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < nyVar.r.size(); i7++) {
                    ny.b(nyVar.r.keyAt(i7), (TextPaint) nyVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < nyVar.u.size(); i8++) {
                    ny.b(nyVar.u.keyAt(i8), (TextPaint) nyVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < nyVar.w.size(); i9++) {
                    ny.b(nyVar.w.keyAt(i9), (TextPaint) nyVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < nyVar.x.size(); i10++) {
                    ny.b(nyVar.x.keyAt(i10), (TextPaint) nyVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < nyVar.b.size(); i11++) {
                    ny.b(nyVar.b.keyAt(i11), (TextPaint) nyVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < nyVar.c.size(); i12++) {
                    ny.b(nyVar.c.keyAt(i12), (TextPaint) nyVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < nyVar.o.size(); i13++) {
                    ny.b(nyVar.o.keyAt(i13), (TextPaint) nyVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < nyVar.p.size(); i14++) {
                    ny.b(nyVar.p.keyAt(i14), (TextPaint) nyVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < nyVar.v.size(); i15++) {
                    ny.b(nyVar.v.keyAt(i15), (TextPaint) nyVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < nyVar.y.size(); i16++) {
                    ny.b(nyVar.y.keyAt(i16), (TextPaint) nyVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < nyVar.z.size(); i17++) {
                    ny.b(nyVar.z.keyAt(i17), (TextPaint) nyVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < nyVar.A.size(); i18++) {
                    ny.b(nyVar.A.keyAt(i18), (TextPaint) nyVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
                }
                while (true) {
                    m[] mVarArr = oVar.y0;
                    if (i < mVarArr.length) {
                        mVarArr[i].c.f();
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                ay ayVar = oVar.d;
                if (ayVar != null) {
                    cn.g(ayVar.d.getText());
                    if (cn.G3()) {
                        Toast.makeText(oVar.P, uo6.M0(2131743643, null), 0).show();
                    }
                }
                o8 o8Var = oVar.L;
                if (o8Var != null && o8Var.isShowing()) {
                    oVar.L.d(true);
                    return;
                }
                return;
        }
    }
}
