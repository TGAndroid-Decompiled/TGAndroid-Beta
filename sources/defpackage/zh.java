package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class zh implements r58, xk0, wwc, we, OnFailureListener, f57 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zh(int i, t58 t58Var, gk gkVar, hk hkVar, TextView textView) {
        this.a = i;
        this.b = t58Var;
        this.c = gkVar;
        this.d = hkVar;
        this.e = textView;
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        cn.g3(new rv((ku6) this.b, (String) this.c, bl0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        cyb cybVar = (cyb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == cybVar.O) {
            cybVar.M = (byte) 1;
            cybVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e57 e57Var = (e57) obj;
                if (!hashSet.contains(e57Var.a)) {
                    hashSet.add(e57Var.a);
                    arrayList2.add(e57Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                cybVar.y = false;
                cybVar.w = false;
                cybVar.b();
                irb irbVar = cybVar.d;
                if (irbVar != null) {
                    irbVar.setVisibility(0);
                }
                cybVar.d0 = cn.M(10.0f);
                cybVar.x = arrayList;
                cybVar.e0 = 0;
                cybVar.f0 = Integer.valueOf(str2.length());
                irb irbVar2 = cybVar.d;
                if (irbVar2 != null) {
                    irbVar2.invalidate();
                }
                ra2 ra2Var = cybVar.f;
                if (ra2Var != null) {
                    ra2Var.f();
                    return;
                }
                return;
            }
            cybVar.x = null;
            cybVar.y = true;
            cybVar.f();
        }
    }

    @Override
    public final void g(t58 t58Var, int i) {
        t58 t58Var2 = (t58) this.b;
        gk gkVar = (gk) this.c;
        hk hkVar = (hk) this.d;
        el.g(null, null, 0L, this.a, 3, t58Var2, gkVar, hkVar);
        el.e((TextView) this.e, t58Var2, gkVar, hkVar);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        dya dyaVar = (dya) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        z6c z6cVar = (z6c) this.e;
        View view = (View) obj;
        pfb pfbVar = dyaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !dyaVar.T) {
            int i2 = 0;
            while (true) {
                if (i2 < pfbVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) pfbVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) pfbVar.d().get(i2);
                        break;
                    }
                    i2++;
                } else {
                    i = -1;
                    tL_starGiftCollection = null;
                    break;
                }
            }
            int i3 = this.a;
            String q = im3.q(cq7.w1(i3).f2(dyaVar.c));
            boolean h = pfbVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            d76 K = d76.K(eVar, view);
            K.Z(new da9(dyaVar));
            K.l(2131231841, uo6.M0(2131750116, null), new v99(dyaVar, (byte) 2), h);
            K.l(2131232378, uo6.M0(2131750112, null), new rv(dyaVar, i3, q, tL_starGiftCollection, context, z6cVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232131, uo6.M0(2131750114, null), new x39(dyaVar, tL_starGiftCollection, (byte) 20), h);
            K.l(2131232813, uo6.M0(2131750113, null), new v99(dyaVar, (byte) 1), h);
            K.m(2131232123, new v79(dyaVar, i, tL_starGiftCollection, (byte) 1), uo6.M0(2131750115, null), h, true);
            dyaVar.N = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        cmb cmbVar = (cmb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        bq8 bq8Var = (bq8) this.d;
        j91 j91Var = (j91) this.e;
        cmbVar.y = false;
        rk4.g(exc, true);
        if ((exc instanceof st7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && cmbVar.isAttachedToWindow()) {
            cn.h3(new qwa(cmbVar, bitmap, i, bq8Var, (byte) 7), 2000L);
        } else {
            j91Var.a(new ArrayList());
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        jl jlVar;
        scb scbVar = (scb) this.b;
        Context context = (Context) this.c;
        z6c z6cVar = (z6c) this.d;
        vwc vwcVar = (vwc) this.e;
        qv0 qv0Var = scbVar.k;
        kl klVar = kl.b;
        if (qv0Var != null && scbVar.t == klVar) {
            efVar.dismiss();
            scbVar.k.run();
            return;
        }
        qcb qcbVar = (qcb) scbVar.r.get(scbVar.t);
        if (qcbVar != null) {
            jl jlVar2 = qcbVar.c;
            zfb u = zfb.u(this.a, scbVar.t);
            if (u.e) {
                jlVar = jl.m(u.m());
            } else {
                jlVar = null;
            }
            if (jlVar != null && jlVar2.b > jlVar.b) {
                kl klVar2 = scbVar.t;
                if (klVar2 == kl.a) {
                    new thb(context, z6cVar, jlVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (klVar2 == klVar) {
                    new w0c(context, z6cVar, jlVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            j31 j31Var = scbVar.o;
            if (j31Var != null) {
                j31Var.a(false);
                scbVar.o = null;
            }
            vwcVar.a(qcbVar, efVar.h(i, true, true));
        }
    }

    public zh(ku6 ku6Var, String str, String str2, String str3, int i) {
        this.b = ku6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public zh(cmb cmbVar, Bitmap bitmap, int i, bq8 bq8Var, j91 j91Var) {
        this.b = cmbVar;
        this.c = bitmap;
        this.a = i;
        this.d = bq8Var;
        this.e = j91Var;
    }

    public zh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
