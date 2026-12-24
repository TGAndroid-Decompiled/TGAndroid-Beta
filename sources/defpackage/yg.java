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
public final class yg implements sz7, lj0, wpc, vd, OnFailureListener, rz6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yg(int i, uz7 uz7Var, fj fjVar, gj gjVar, TextView textView) {
        this.a = i;
        this.b = uz7Var;
        this.c = fjVar;
        this.d = gjVar;
        this.e = textView;
    }

    @Override
    public final void b(pj0 pj0Var, List list) {
        bm.g3(new pu((ko6) this.b, (String) this.c, pj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        nrb nrbVar = (nrb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == nrbVar.L) {
            nrbVar.J = (byte) 1;
            nrbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qz6 qz6Var = (qz6) obj;
                if (!hashSet.contains(qz6Var.a)) {
                    hashSet.add(qz6Var.a);
                    arrayList2.add(qz6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                nrbVar.y = false;
                nrbVar.w = false;
                nrbVar.b();
                lnb lnbVar = nrbVar.d;
                if (lnbVar != null) {
                    lnbVar.setVisibility(0);
                }
                nrbVar.a0 = bm.M(10.0f);
                nrbVar.x = arrayList;
                nrbVar.b0 = 0;
                nrbVar.c0 = Integer.valueOf(str2.length());
                lnb lnbVar2 = nrbVar.d;
                if (lnbVar2 != null) {
                    lnbVar2.invalidate();
                }
                o82 o82Var = nrbVar.f;
                if (o82Var != null) {
                    o82Var.f();
                    return;
                }
                return;
            }
            nrbVar.x = null;
            nrbVar.y = true;
            nrbVar.f();
        }
    }

    @Override
    public final void e(uz7 uz7Var, int i) {
        uz7 uz7Var2 = (uz7) this.b;
        fj fjVar = (fj) this.c;
        gj gjVar = (gj) this.d;
        dk.g(null, null, 0L, this.a, 3, uz7Var2, fjVar, gjVar);
        dk.e((TextView) this.e, uz7Var2, fjVar, gjVar);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        mra mraVar = (mra) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        k0c k0cVar = (k0c) this.e;
        View view = (View) obj;
        q8b q8bVar = mraVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !mraVar.Q) {
            int i2 = 0;
            while (true) {
                if (i2 < q8bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) q8bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) q8bVar.d().get(i2);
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
            String q = qi3.q(pk7.u1(i3).d2(mraVar.c));
            boolean h = q8bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            g16 K = g16.K(eVar, view);
            K.Z(new l49(mraVar));
            K.l(2131231840, wi6.M0(2131750150, null), new d49(mraVar, (byte) 2), h);
            K.l(2131232377, wi6.M0(2131750146, null), new pu(mraVar, i3, q, tL_starGiftCollection, context, k0cVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232130, wi6.M0(2131750148, null), new d09(mraVar, tL_starGiftCollection, (byte) 11), h);
            K.l(2131232812, wi6.M0(2131750147, null), new d49(mraVar, (byte) 1), h);
            K.m(2131232122, new b29(mraVar, i, tL_starGiftCollection, (byte) 1), wi6.M0(2131750149, null), h, true);
            mraVar.K = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        gfb gfbVar = (gfb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        mk8 mk8Var = (mk8) this.d;
        r71 r71Var = (r71) this.e;
        gfbVar.y = false;
        zf4.g(exc, true);
        if ((exc instanceof fo7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && gfbVar.isAttachedToWindow()) {
            bm.h3(new aqa(gfbVar, bitmap, i, mk8Var, (byte) 7), 2000L);
        } else {
            r71Var.a(new ArrayList());
        }
    }

    @Override
    public final void u(de deVar, int i) {
        ik ikVar;
        t5b t5bVar = (t5b) this.b;
        Context context = (Context) this.c;
        k0c k0cVar = (k0c) this.d;
        vpc vpcVar = (vpc) this.e;
        zt0 zt0Var = t5bVar.k;
        jk jkVar = jk.b;
        if (zt0Var != null && t5bVar.t == jkVar) {
            deVar.dismiss();
            t5bVar.k.run();
            return;
        }
        r5b r5bVar = (r5b) t5bVar.r.get(t5bVar.t);
        if (r5bVar != null) {
            ik ikVar2 = r5bVar.c;
            a9b u = a9b.u(this.a, t5bVar.t);
            if (u.e) {
                ikVar = ik.m(u.m());
            } else {
                ikVar = null;
            }
            if (ikVar != null && ikVar2.b > ikVar.b) {
                jk jkVar2 = t5bVar.t;
                if (jkVar2 == jk.a) {
                    new uab(context, k0cVar, ikVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (jkVar2 == jkVar) {
                    new gub(context, k0cVar, ikVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            r11 r11Var = t5bVar.o;
            if (r11Var != null) {
                r11Var.a(false);
                t5bVar.o = null;
            }
            vpcVar.a(r5bVar, deVar.h(i, true, true));
        }
    }

    public yg(ko6 ko6Var, String str, String str2, String str3, int i) {
        this.b = ko6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public yg(gfb gfbVar, Bitmap bitmap, int i, mk8 mk8Var, r71 r71Var) {
        this.b = gfbVar;
        this.c = bitmap;
        this.a = i;
        this.d = mk8Var;
        this.e = r71Var;
    }

    public yg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
