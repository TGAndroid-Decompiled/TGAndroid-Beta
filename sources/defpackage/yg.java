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
public final class yg implements ny7, lj0, tmc, vd, OnFailureListener, ny6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yg(int i, py7 py7Var, fj fjVar, gj gjVar, TextView textView) {
        this.a = i;
        this.b = py7Var;
        this.c = fjVar;
        this.d = gjVar;
        this.e = textView;
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new pu((vn6) this.b, (String) this.c, qj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final Object f(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        mpa mpaVar = (mpa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        ayb aybVar = (ayb) this.e;
        View view = (View) obj;
        u6b u6bVar = mpaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !mpaVar.Q) {
            int i2 = 0;
            while (true) {
                if (i2 < u6bVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) u6bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) u6bVar.d().get(i2);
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
            String q = si3.q(mj7.s1(i3).b2(mpaVar.c));
            boolean h = u6bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            t06 K = t06.K(eVar, view);
            K.Z(new u29(mpaVar));
            K.l(2131231836, ii6.M0(2131750187, null), new m29(mpaVar, (byte) 2), h);
            K.l(2131232373, ii6.M0(2131750183, null), new pu(mpaVar, i3, q, tL_starGiftCollection, context, aybVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232126, ii6.M0(2131750185, null), new xz8(mpaVar, tL_starGiftCollection, (byte) 6), h);
            K.l(2131232808, ii6.M0(2131750184, null), new m29(mpaVar, (byte) 1), h);
            K.m(2131232118, new jy8(mpaVar, i, tL_starGiftCollection, (byte) 2), ii6.M0(2131750186, null), h, true);
            mpaVar.K = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        fpb fpbVar = (fpb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == fpbVar.L) {
            fpbVar.J = (byte) 1;
            fpbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                my6 my6Var = (my6) obj;
                if (!hashSet.contains(my6Var.a)) {
                    hashSet.add(my6Var.a);
                    arrayList2.add(my6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                fpbVar.y = false;
                fpbVar.w = false;
                fpbVar.b();
                lib libVar = fpbVar.d;
                if (libVar != null) {
                    libVar.setVisibility(0);
                }
                fpbVar.a0 = bm.M(10.0f);
                fpbVar.x = arrayList;
                fpbVar.b0 = 0;
                fpbVar.c0 = Integer.valueOf(str2.length());
                lib libVar2 = fpbVar.d;
                if (libVar2 != null) {
                    libVar2.invalidate();
                }
                t82 t82Var = fpbVar.f;
                if (t82Var != null) {
                    t82Var.f();
                    return;
                }
                return;
            }
            fpbVar.x = null;
            fpbVar.y = true;
            fpbVar.f();
        }
    }

    @Override
    public final void k(py7 py7Var, int i) {
        py7 py7Var2 = (py7) this.b;
        fj fjVar = (fj) this.c;
        gj gjVar = (gj) this.d;
        dk.g(null, null, 0L, this.a, 3, py7Var2, fjVar, gjVar);
        dk.e((TextView) this.e, py7Var2, fjVar, gjVar);
    }

    @Override
    public final void o(de deVar, int i) {
        ik ikVar;
        x3b x3bVar = (x3b) this.b;
        Context context = (Context) this.c;
        ayb aybVar = (ayb) this.d;
        smc smcVar = (smc) this.e;
        du0 du0Var = x3bVar.k;
        jk jkVar = jk.b;
        if (du0Var != null && x3bVar.t == jkVar) {
            deVar.dismiss();
            x3bVar.k.run();
            return;
        }
        v3b v3bVar = (v3b) x3bVar.r.get(x3bVar.t);
        if (v3bVar != null) {
            ik ikVar2 = v3bVar.c;
            e7b u = e7b.u(this.a, x3bVar.t);
            if (u.e) {
                ikVar = ik.m(u.m());
            } else {
                ikVar = null;
            }
            if (ikVar != null && ikVar2.b > ikVar.b) {
                jk jkVar2 = x3bVar.t;
                if (jkVar2 == jk.a) {
                    new z8b(context, aybVar, ikVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (jkVar2 == jkVar) {
                    new xrb(context, aybVar, ikVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            u11 u11Var = x3bVar.o;
            if (u11Var != null) {
                u11Var.a(false);
                x3bVar.o = null;
            }
            smcVar.a(v3bVar, deVar.h(i, true, true));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        jdb jdbVar = (jdb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        vi8 vi8Var = (vi8) this.d;
        u71 u71Var = (u71) this.e;
        jdbVar.y = false;
        cg4.g(exc, true);
        if ((exc instanceof bn7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && jdbVar.isAttachedToWindow()) {
            bm.g3(new qla(jdbVar, bitmap, i, vi8Var, (byte) 8), 2000L);
        } else {
            u71Var.a(new ArrayList());
        }
    }

    public yg(vn6 vn6Var, String str, String str2, String str3, int i) {
        this.b = vn6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public yg(jdb jdbVar, Bitmap bitmap, int i, vi8 vi8Var, u71 u71Var) {
        this.b = jdbVar;
        this.c = bitmap;
        this.a = i;
        this.d = vi8Var;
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
