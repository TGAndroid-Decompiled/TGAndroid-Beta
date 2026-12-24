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
public final class zh implements f68, xk0, eyc, we, OnFailureListener, u57 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zh(int i, h68 h68Var, gk gkVar, hk hkVar, TextView textView) {
        this.a = i;
        this.b = h68Var;
        this.c = gkVar;
        this.d = hkVar;
        this.e = textView;
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        cn.g3(new rv((nu6) this.b, (String) this.c, bl0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        izb izbVar = (izb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == izbVar.O) {
            izbVar.M = (byte) 1;
            izbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t57 t57Var = (t57) obj;
                if (!hashSet.contains(t57Var.a)) {
                    hashSet.add(t57Var.a);
                    arrayList2.add(t57Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                izbVar.y = false;
                izbVar.w = false;
                izbVar.b();
                gsb gsbVar = izbVar.d;
                if (gsbVar != null) {
                    gsbVar.setVisibility(0);
                }
                izbVar.d0 = cn.M(10.0f);
                izbVar.x = arrayList;
                izbVar.e0 = 0;
                izbVar.f0 = Integer.valueOf(str2.length());
                gsb gsbVar2 = izbVar.d;
                if (gsbVar2 != null) {
                    gsbVar2.invalidate();
                }
                ta2 ta2Var = izbVar.f;
                if (ta2Var != null) {
                    ta2Var.f();
                    return;
                }
                return;
            }
            izbVar.x = null;
            izbVar.y = true;
            izbVar.f();
        }
    }

    @Override
    public final void g(h68 h68Var, int i) {
        h68 h68Var2 = (h68) this.b;
        gk gkVar = (gk) this.c;
        hk hkVar = (hk) this.d;
        el.g(null, null, 0L, this.a, 3, h68Var2, gkVar, hkVar);
        el.e((TextView) this.e, h68Var2, gkVar, hkVar);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        dza dzaVar = (dza) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        h8c h8cVar = (h8c) this.e;
        View view = (View) obj;
        ogb ogbVar = dzaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !dzaVar.T) {
            int i2 = 0;
            while (true) {
                if (i2 < ogbVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) ogbVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) ogbVar.d().get(i2);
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
            String q = km3.q(pq7.v1(i3).e2(dzaVar.c));
            boolean h = ogbVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            g76 K = g76.K(eVar, view);
            K.Z(new cb9(dzaVar));
            K.l(2131231841, xo6.M0(2131750117, null), new ua9(dzaVar, (byte) 2), h);
            K.l(2131232378, xo6.M0(2131750113, null), new rv(dzaVar, i3, q, tL_starGiftCollection, context, h8cVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232131, xo6.M0(2131750115, null), new l49(dzaVar, tL_starGiftCollection, (byte) 23), h);
            K.l(2131232813, xo6.M0(2131750114, null), new ua9(dzaVar, (byte) 1), h);
            K.m(2131232123, new s89(dzaVar, i, tL_starGiftCollection, (byte) 1), xo6.M0(2131750116, null), h, true);
            dzaVar.N = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        bnb bnbVar = (bnb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        br8 br8Var = (br8) this.d;
        l91 l91Var = (l91) this.e;
        bnbVar.y = false;
        tk4.g(exc, true);
        if ((exc instanceof gu7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && bnbVar.isAttachedToWindow()) {
            cn.h3(new qxa(bnbVar, bitmap, i, br8Var, (byte) 7), 2000L);
        } else {
            l91Var.a(new ArrayList());
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        jl jlVar;
        rdb rdbVar = (rdb) this.b;
        Context context = (Context) this.c;
        h8c h8cVar = (h8c) this.d;
        dyc dycVar = (dyc) this.e;
        rv0 rv0Var = rdbVar.k;
        kl klVar = kl.b;
        if (rv0Var != null && rdbVar.t == klVar) {
            efVar.dismiss();
            rdbVar.k.run();
            return;
        }
        pdb pdbVar = (pdb) rdbVar.r.get(rdbVar.t);
        if (pdbVar != null) {
            jl jlVar2 = pdbVar.c;
            ygb u = ygb.u(this.a, rdbVar.t);
            if (u.e) {
                jlVar = jl.m(u.m());
            } else {
                jlVar = null;
            }
            if (jlVar != null && jlVar2.b > jlVar.b) {
                kl klVar2 = rdbVar.t;
                if (klVar2 == kl.a) {
                    new sib(context, h8cVar, jlVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (klVar2 == klVar) {
                    new c2c(context, h8cVar, jlVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            l31 l31Var = rdbVar.o;
            if (l31Var != null) {
                l31Var.a(false);
                rdbVar.o = null;
            }
            dycVar.a(pdbVar, efVar.h(i, true, true));
        }
    }

    public zh(nu6 nu6Var, String str, String str2, String str3, int i) {
        this.b = nu6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public zh(bnb bnbVar, Bitmap bitmap, int i, br8 br8Var, l91 l91Var) {
        this.b = bnbVar;
        this.c = bitmap;
        this.a = i;
        this.d = br8Var;
        this.e = l91Var;
    }

    public zh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
