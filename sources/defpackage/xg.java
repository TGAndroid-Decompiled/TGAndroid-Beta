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
public final class xg implements mx7, lj0, rkc, ud, OnFailureListener, ox6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xg(int i, ox7 ox7Var, ej ejVar, fj fjVar, TextView textView) {
        this.a = i;
        this.b = ox7Var;
        this.c = ejVar;
        this.d = fjVar;
        this.e = textView;
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        am.f3(new ou((wm6) this.b, (String) this.c, qj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        aoa aoaVar = (aoa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        ewb ewbVar = (ewb) this.e;
        View view = (View) obj;
        e5b e5bVar = aoaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !aoaVar.Q) {
            int i2 = 0;
            while (true) {
                if (i2 < e5bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) e5bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) e5bVar.d().get(i2);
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
            String q = fi3.q(li7.s1(i3).b2(aoaVar.c));
            boolean h = e5bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            uz5 K = uz5.K(eVar, view);
            K.Z(new n19(aoaVar));
            K.l(2131231836, jh6.M0(2131750191, null), new f19(aoaVar, (byte) 2), h);
            K.l(2131232373, jh6.M0(2131750187, null), new ou(aoaVar, i3, q, tL_starGiftCollection, context, ewbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232126, jh6.M0(2131750189, null), new iz8(aoaVar, tL_starGiftCollection, (byte) 5), h);
            K.l(2131232808, jh6.M0(2131750188, null), new f19(aoaVar, (byte) 1), h);
            K.m(2131232118, new hz8(aoaVar, i, tL_starGiftCollection, (byte) 1), jh6.M0(2131750190, null), h, true);
            aoaVar.K = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        jnb jnbVar = (jnb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == jnbVar.L) {
            jnbVar.J = (byte) 1;
            jnbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                nx6 nx6Var = (nx6) obj;
                if (!hashSet.contains(nx6Var.a)) {
                    hashSet.add(nx6Var.a);
                    arrayList2.add(nx6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                jnbVar.y = false;
                jnbVar.w = false;
                jnbVar.b();
                pgb pgbVar = jnbVar.d;
                if (pgbVar != null) {
                    pgbVar.setVisibility(0);
                }
                jnbVar.a0 = am.M(10.0f);
                jnbVar.x = arrayList;
                jnbVar.b0 = 0;
                jnbVar.c0 = Integer.valueOf(str2.length());
                pgb pgbVar2 = jnbVar.d;
                if (pgbVar2 != null) {
                    pgbVar2.invalidate();
                }
                t82 t82Var = jnbVar.f;
                if (t82Var != null) {
                    t82Var.f();
                    return;
                }
                return;
            }
            jnbVar.x = null;
            jnbVar.y = true;
            jnbVar.f();
        }
    }

    @Override
    public final void i(ox7 ox7Var, int i) {
        ox7 ox7Var2 = (ox7) this.b;
        ej ejVar = (ej) this.c;
        fj fjVar = (fj) this.d;
        ck.g(null, null, 0L, this.a, 3, ox7Var2, ejVar, fjVar);
        ck.e((TextView) this.e, ox7Var2, ejVar, fjVar);
    }

    @Override
    public final void onFailure(Exception exc) {
        sbb sbbVar = (sbb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        qh8 qh8Var = (qh8) this.d;
        r71 r71Var = (r71) this.e;
        sbbVar.y = false;
        lf4.g(exc, true);
        if ((exc instanceof am7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && sbbVar.isAttachedToWindow()) {
            am.g3(new cka(sbbVar, bitmap, i, qh8Var, (byte) 8), 2000L);
        } else {
            r71Var.a(new ArrayList());
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        hk hkVar;
        h2b h2bVar = (h2b) this.b;
        Context context = (Context) this.c;
        ewb ewbVar = (ewb) this.d;
        qkc qkcVar = (qkc) this.e;
        du0 du0Var = h2bVar.k;
        ik ikVar = ik.b;
        if (du0Var != null && h2bVar.t == ikVar) {
            ceVar.dismiss();
            h2bVar.k.run();
            return;
        }
        f2b f2bVar = (f2b) h2bVar.r.get(h2bVar.t);
        if (f2bVar != null) {
            hk hkVar2 = f2bVar.c;
            o5b u = o5b.u(this.a, h2bVar.t);
            if (u.e) {
                hkVar = hk.m(u.m());
            } else {
                hkVar = null;
            }
            if (hkVar != null && hkVar2.b > hkVar.b) {
                ik ikVar2 = h2bVar.t;
                if (ikVar2 == ik.a) {
                    new i7b(context, ewbVar, hkVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (ikVar2 == ikVar) {
                    new bqb(context, ewbVar, hkVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            u11 u11Var = h2bVar.o;
            if (u11Var != null) {
                u11Var.a(false);
                h2bVar.o = null;
            }
            qkcVar.a(f2bVar, ceVar.h(i, true, true));
        }
    }

    public xg(wm6 wm6Var, String str, String str2, String str3, int i) {
        this.b = wm6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public xg(sbb sbbVar, Bitmap bitmap, int i, qh8 qh8Var, r71 r71Var) {
        this.b = sbbVar;
        this.c = bitmap;
        this.a = i;
        this.d = qh8Var;
        this.e = r71Var;
    }

    public xg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
