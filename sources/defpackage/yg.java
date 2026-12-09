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
public final class yg implements zx7, kj0, alc, vd, OnFailureListener, ay6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yg(int i, by7 by7Var, fj fjVar, gj gjVar, TextView textView) {
        this.a = i;
        this.b = by7Var;
        this.c = fjVar;
        this.d = gjVar;
        this.e = textView;
    }

    @Override
    public final void b(pj0 pj0Var, List list) {
        bm.f3(new ou((wm6) this.b, (String) this.c, pj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object g(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        goa goaVar = (goa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        iwb iwbVar = (iwb) this.e;
        View view = (View) obj;
        i5b i5bVar = goaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !goaVar.Q) {
            int i2 = 0;
            while (true) {
                if (i2 < i5bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) i5bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) i5bVar.d().get(i2);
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
            String q = gi3.q(xi7.s1(i3).b2(goaVar.c));
            boolean h = i5bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            wz5 K = wz5.K(eVar, view);
            K.Z(new y19(goaVar));
            K.l(2131231836, kh6.M0(2131750190, null), new q19(goaVar, (byte) 2), h);
            K.l(2131232373, kh6.M0(2131750186, null), new ou(goaVar, i3, q, tL_starGiftCollection, context, iwbVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232126, kh6.M0(2131750188, null), new rz8(goaVar, tL_starGiftCollection, (byte) 5), h);
            K.l(2131232808, kh6.M0(2131750187, null), new q19(goaVar, (byte) 1), h);
            K.m(2131232118, new qz8(goaVar, i, tL_starGiftCollection, (byte) 1), kh6.M0(2131750189, null), h, true);
            goaVar.K = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        nnb nnbVar = (nnb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == nnbVar.L) {
            nnbVar.J = (byte) 1;
            nnbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zx6 zx6Var = (zx6) obj;
                if (!hashSet.contains(zx6Var.a)) {
                    hashSet.add(zx6Var.a);
                    arrayList2.add(zx6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                nnbVar.y = false;
                nnbVar.w = false;
                nnbVar.b();
                rcb rcbVar = nnbVar.d;
                if (rcbVar != null) {
                    rcbVar.setVisibility(0);
                }
                nnbVar.a0 = bm.M(10.0f);
                nnbVar.x = arrayList;
                nnbVar.b0 = 0;
                nnbVar.c0 = Integer.valueOf(str2.length());
                rcb rcbVar2 = nnbVar.d;
                if (rcbVar2 != null) {
                    rcbVar2.invalidate();
                }
                a40 a40Var = nnbVar.f;
                if (a40Var != null) {
                    a40Var.f();
                    return;
                }
                return;
            }
            nnbVar.x = null;
            nnbVar.y = true;
            nnbVar.f();
        }
    }

    @Override
    public final void i(by7 by7Var, int i) {
        by7 by7Var2 = (by7) this.b;
        fj fjVar = (fj) this.c;
        gj gjVar = (gj) this.d;
        dk.g(null, null, 0L, this.a, 3, by7Var2, fjVar, gjVar);
        dk.e((TextView) this.e, by7Var2, fjVar, gjVar);
    }

    @Override
    public final void m(de deVar, int i) {
        ik ikVar;
        m2b m2bVar = (m2b) this.b;
        Context context = (Context) this.c;
        iwb iwbVar = (iwb) this.d;
        zkc zkcVar = (zkc) this.e;
        du0 du0Var = m2bVar.k;
        jk jkVar = jk.b;
        if (du0Var != null && m2bVar.t == jkVar) {
            deVar.dismiss();
            m2bVar.k.run();
            return;
        }
        k2b k2bVar = (k2b) m2bVar.r.get(m2bVar.t);
        if (k2bVar != null) {
            ik ikVar2 = k2bVar.c;
            s5b u = s5b.u(this.a, m2bVar.t);
            if (u.e) {
                ikVar = ik.m(u.m());
            } else {
                ikVar = null;
            }
            if (ikVar != null && ikVar2.b > ikVar.b) {
                jk jkVar2 = m2bVar.t;
                if (jkVar2 == jk.a) {
                    new m7b(context, iwbVar, ikVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (jkVar2 == jkVar) {
                    new fqb(context, iwbVar, ikVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            u11 u11Var = m2bVar.o;
            if (u11Var != null) {
                u11Var.a(false);
                m2bVar.o = null;
            }
            zkcVar.a(k2bVar, deVar.h(i, true, true));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        wbb wbbVar = (wbb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        zh8 zh8Var = (zh8) this.d;
        r71 r71Var = (r71) this.e;
        wbbVar.y = false;
        mf4.g(exc, true);
        if ((exc instanceof nm7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && wbbVar.isAttachedToWindow()) {
            bm.g3(new wka(wbbVar, bitmap, i, zh8Var, (byte) 7), 2000L);
        } else {
            r71Var.a(new ArrayList());
        }
    }

    public yg(wm6 wm6Var, String str, String str2, String str3, int i) {
        this.b = wm6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public yg(wbb wbbVar, Bitmap bitmap, int i, zh8 zh8Var, r71 r71Var) {
        this.b = wbbVar;
        this.c = bitmap;
        this.a = i;
        this.d = zh8Var;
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
