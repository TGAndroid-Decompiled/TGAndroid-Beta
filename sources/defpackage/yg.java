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
public final class yg implements my7, lj0, rmc, vd, OnFailureListener, my6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yg(int i, oy7 oy7Var, fj fjVar, gj gjVar, TextView textView) {
        this.a = i;
        this.b = oy7Var;
        this.c = fjVar;
        this.d = gjVar;
        this.e = textView;
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new pu((un6) this.b, (String) this.c, qj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object f(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        lpa lpaVar = (lpa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        yxb yxbVar = (yxb) this.e;
        View view = (View) obj;
        t6b t6bVar = lpaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !lpaVar.Q) {
            int i2 = 0;
            while (true) {
                if (i2 < t6bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) t6bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) t6bVar.d().get(i2);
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
            String q = si3.q(lj7.s1(i3).b2(lpaVar.c));
            boolean h = t6bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            s06 K = s06.K(eVar, view);
            K.Z(new t29(lpaVar));
            K.l(2131231836, hi6.M0(2131750187, null), new l29(lpaVar, (byte) 2), h);
            K.l(2131232373, hi6.M0(2131750183, null), new pu(lpaVar, i3, q, tL_starGiftCollection, context, yxbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232126, hi6.M0(2131750185, null), new wz8(lpaVar, tL_starGiftCollection, (byte) 6), h);
            K.l(2131232808, hi6.M0(2131750184, null), new l29(lpaVar, (byte) 1), h);
            K.m(2131232118, new iy8(lpaVar, i, tL_starGiftCollection, (byte) 2), hi6.M0(2131750186, null), h, true);
            lpaVar.K = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        bpb bpbVar = (bpb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == bpbVar.L) {
            bpbVar.J = (byte) 1;
            bpbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ly6 ly6Var = (ly6) obj;
                if (!hashSet.contains(ly6Var.a)) {
                    hashSet.add(ly6Var.a);
                    arrayList2.add(ly6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                bpbVar.y = false;
                bpbVar.w = false;
                bpbVar.b();
                iib iibVar = bpbVar.d;
                if (iibVar != null) {
                    iibVar.setVisibility(0);
                }
                bpbVar.a0 = bm.M(10.0f);
                bpbVar.x = arrayList;
                bpbVar.b0 = 0;
                bpbVar.c0 = Integer.valueOf(str2.length());
                iib iibVar2 = bpbVar.d;
                if (iibVar2 != null) {
                    iibVar2.invalidate();
                }
                t82 t82Var = bpbVar.f;
                if (t82Var != null) {
                    t82Var.f();
                    return;
                }
                return;
            }
            bpbVar.x = null;
            bpbVar.y = true;
            bpbVar.f();
        }
    }

    @Override
    public final void k(oy7 oy7Var, int i) {
        oy7 oy7Var2 = (oy7) this.b;
        fj fjVar = (fj) this.c;
        gj gjVar = (gj) this.d;
        dk.g(null, null, 0L, this.a, 3, oy7Var2, fjVar, gjVar);
        dk.e((TextView) this.e, oy7Var2, fjVar, gjVar);
    }

    @Override
    public final void o(de deVar, int i) {
        ik ikVar;
        w3b w3bVar = (w3b) this.b;
        Context context = (Context) this.c;
        yxb yxbVar = (yxb) this.d;
        qmc qmcVar = (qmc) this.e;
        du0 du0Var = w3bVar.k;
        jk jkVar = jk.b;
        if (du0Var != null && w3bVar.t == jkVar) {
            deVar.dismiss();
            w3bVar.k.run();
            return;
        }
        u3b u3bVar = (u3b) w3bVar.r.get(w3bVar.t);
        if (u3bVar != null) {
            ik ikVar2 = u3bVar.c;
            d7b u = d7b.u(this.a, w3bVar.t);
            if (u.e) {
                ikVar = ik.m(u.m());
            } else {
                ikVar = null;
            }
            if (ikVar != null && ikVar2.b > ikVar.b) {
                jk jkVar2 = w3bVar.t;
                if (jkVar2 == jk.a) {
                    new y8b(context, yxbVar, ikVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (jkVar2 == jkVar) {
                    new trb(context, yxbVar, ikVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            u11 u11Var = w3bVar.o;
            if (u11Var != null) {
                u11Var.a(false);
                w3bVar.o = null;
            }
            qmcVar.a(u3bVar, deVar.h(i, true, true));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        idb idbVar = (idb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ui8 ui8Var = (ui8) this.d;
        u71 u71Var = (u71) this.e;
        idbVar.y = false;
        bg4.g(exc, true);
        if ((exc instanceof an7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && idbVar.isAttachedToWindow()) {
            bm.g3(new pla(idbVar, bitmap, i, ui8Var, (byte) 8), 2000L);
        } else {
            u71Var.a(new ArrayList());
        }
    }

    public yg(un6 un6Var, String str, String str2, String str3, int i) {
        this.b = un6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public yg(idb idbVar, Bitmap bitmap, int i, ui8 ui8Var, u71 u71Var) {
        this.b = idbVar;
        this.c = bitmap;
        this.a = i;
        this.d = ui8Var;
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
