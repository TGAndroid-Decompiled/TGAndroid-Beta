package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class xt implements View.OnClickListener {
    public final byte a;
    public final o b;

    public xt(o oVar, byte b) {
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
                vu vuVar = oVar.l0;
                if (vuVar.a0) {
                    vuVar.h(false);
                    return;
                } else if (vuVar.d0) {
                    vuVar.k(false);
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
                    rx rxVar = oVar.O;
                    if (rxVar != null) {
                        rxVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                rx rxVar2 = oVar.O;
                if (rxVar2 != null) {
                    rxVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    ld ldVar = oVar.X0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) ldVar.b).a(z, true);
                }
                mx mxVar = o.k1;
                int i3 = oVar.a;
                mxVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface q1 = cm.q1("fonts/ritalic.ttf");
                    Typeface o = cm.o();
                    create = cm.q1("fonts/rmediumitalic.ttf");
                    typeface3 = q1;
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
                for (int i4 = 0; i4 < mxVar.t.size(); i4++) {
                    mx.b(mxVar.t.keyAt(i4), (TextPaint) mxVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < mxVar.s.size(); i5++) {
                    mx.b(mxVar.s.keyAt(i5), (TextPaint) mxVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < mxVar.q.size(); i6++) {
                    mx.b(mxVar.q.keyAt(i6), (TextPaint) mxVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < mxVar.r.size(); i7++) {
                    mx.b(mxVar.r.keyAt(i7), (TextPaint) mxVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < mxVar.u.size(); i8++) {
                    mx.b(mxVar.u.keyAt(i8), (TextPaint) mxVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < mxVar.w.size(); i9++) {
                    mx.b(mxVar.w.keyAt(i9), (TextPaint) mxVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < mxVar.x.size(); i10++) {
                    mx.b(mxVar.x.keyAt(i10), (TextPaint) mxVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < mxVar.b.size(); i11++) {
                    mx.b(mxVar.b.keyAt(i11), (TextPaint) mxVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < mxVar.c.size(); i12++) {
                    mx.b(mxVar.c.keyAt(i12), (TextPaint) mxVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < mxVar.o.size(); i13++) {
                    mx.b(mxVar.o.keyAt(i13), (TextPaint) mxVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < mxVar.p.size(); i14++) {
                    mx.b(mxVar.p.keyAt(i14), (TextPaint) mxVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < mxVar.v.size(); i15++) {
                    mx.b(mxVar.v.keyAt(i15), (TextPaint) mxVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < mxVar.y.size(); i16++) {
                    mx.b(mxVar.y.keyAt(i16), (TextPaint) mxVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < mxVar.z.size(); i17++) {
                    mx.b(mxVar.z.keyAt(i17), (TextPaint) mxVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < mxVar.A.size(); i18++) {
                    mx.b(mxVar.A.keyAt(i18), (TextPaint) mxVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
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
                ax axVar = oVar.d;
                if (axVar != null) {
                    cm.g(axVar.d.getText());
                    if (cm.F3()) {
                        Toast.makeText(oVar.P, on6.M0(2131743714, null), 0).show();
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
