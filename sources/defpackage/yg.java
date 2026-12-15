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
public final class yg implements jy7, lj0, kmc, vd, OnFailureListener, jy6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yg(int i, ly7 ly7Var, fj fjVar, gj gjVar, TextView textView) {
        this.a = i;
        this.b = ly7Var;
        this.c = fjVar;
        this.d = gjVar;
        this.e = textView;
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new pu((sn6) this.b, (String) this.c, qj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object f(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        ipa ipaVar = (ipa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        rxb rxbVar = (rxb) this.e;
        View view = (View) obj;
        q6b q6bVar = ipaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !ipaVar.Q) {
            int i2 = 0;
            while (true) {
                if (i2 < q6bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) q6bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) q6bVar.d().get(i2);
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
            String q = ri3.q(ij7.s1(i3).b2(ipaVar.c));
            boolean h = q6bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            q06 K = q06.K(eVar, view);
            K.Z(new q29(ipaVar));
            K.l(2131231836, fi6.M0(2131750187, null), new i29(ipaVar, (byte) 2), h);
            K.l(2131232373, fi6.M0(2131750183, null), new pu(ipaVar, i3, q, tL_starGiftCollection, context, rxbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232126, fi6.M0(2131750185, null), new j09(ipaVar, tL_starGiftCollection, (byte) 5), h);
            K.l(2131232808, fi6.M0(2131750184, null), new i29(ipaVar, (byte) 1), h);
            K.m(2131232118, new i09(ipaVar, i, tL_starGiftCollection, (byte) 1), fi6.M0(2131750186, null), h, true);
            ipaVar.K = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        uob uobVar = (uob) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == uobVar.L) {
            uobVar.J = (byte) 1;
            uobVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                iy6 iy6Var = (iy6) obj;
                if (!hashSet.contains(iy6Var.a)) {
                    hashSet.add(iy6Var.a);
                    arrayList2.add(iy6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                uobVar.y = false;
                uobVar.w = false;
                uobVar.b();
                bib bibVar = uobVar.d;
                if (bibVar != null) {
                    bibVar.setVisibility(0);
                }
                uobVar.a0 = bm.M(10.0f);
                uobVar.x = arrayList;
                uobVar.b0 = 0;
                uobVar.c0 = Integer.valueOf(str2.length());
                bib bibVar2 = uobVar.d;
                if (bibVar2 != null) {
                    bibVar2.invalidate();
                }
                t82 t82Var = uobVar.f;
                if (t82Var != null) {
                    t82Var.f();
                    return;
                }
                return;
            }
            uobVar.x = null;
            uobVar.y = true;
            uobVar.f();
        }
    }

    @Override
    public final void k(ly7 ly7Var, int i) {
        ly7 ly7Var2 = (ly7) this.b;
        fj fjVar = (fj) this.c;
        gj gjVar = (gj) this.d;
        dk.g(null, null, 0L, this.a, 3, ly7Var2, fjVar, gjVar);
        dk.e((TextView) this.e, ly7Var2, fjVar, gjVar);
    }

    @Override
    public final void o(de deVar, int i) {
        ik ikVar;
        t3b t3bVar = (t3b) this.b;
        Context context = (Context) this.c;
        rxb rxbVar = (rxb) this.d;
        jmc jmcVar = (jmc) this.e;
        du0 du0Var = t3bVar.k;
        jk jkVar = jk.b;
        if (du0Var != null && t3bVar.t == jkVar) {
            deVar.dismiss();
            t3bVar.k.run();
            return;
        }
        r3b r3bVar = (r3b) t3bVar.r.get(t3bVar.t);
        if (r3bVar != null) {
            ik ikVar2 = r3bVar.c;
            a7b u = a7b.u(this.a, t3bVar.t);
            if (u.e) {
                ikVar = ik.m(u.m());
            } else {
                ikVar = null;
            }
            if (ikVar != null && ikVar2.b > ikVar.b) {
                jk jkVar2 = t3bVar.t;
                if (jkVar2 == jk.a) {
                    new v8b(context, rxbVar, ikVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (jkVar2 == jkVar) {
                    new mrb(context, rxbVar, ikVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            u11 u11Var = t3bVar.o;
            if (u11Var != null) {
                u11Var.a(false);
                t3bVar.o = null;
            }
            jmcVar.a(r3bVar, deVar.h(i, true, true));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        fdb fdbVar = (fdb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ri8 ri8Var = (ri8) this.d;
        u71 u71Var = (u71) this.e;
        fdbVar.y = false;
        zf4.g(exc, true);
        if ((exc instanceof xm7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && fdbVar.isAttachedToWindow()) {
            bm.g3(new mla(fdbVar, bitmap, i, ri8Var, (byte) 8), 2000L);
        } else {
            u71Var.a(new ArrayList());
        }
    }

    public yg(sn6 sn6Var, String str, String str2, String str3, int i) {
        this.b = sn6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public yg(fdb fdbVar, Bitmap bitmap, int i, ri8 ri8Var, u71 u71Var) {
        this.b = fdbVar;
        this.c = bitmap;
        this.a = i;
        this.d = ri8Var;
        this.e = u71Var;
    }

    public yg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
