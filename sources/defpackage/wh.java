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
import org.telegram.ui.ActionBar.e;
public final class wh implements uy7, bk0, x7f, re, OnFailureListener, py6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public wh(int i, wy7 wy7Var, vj vjVar, wj wjVar, TextView textView) {
        this.a = i;
        this.b = wy7Var;
        this.c = vjVar;
        this.d = wjVar;
        this.e = textView;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        enb enbVar = (enb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == enbVar.O) {
            enbVar.M = (byte) 1;
            enbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oy6 oy6Var = (oy6) obj;
                if (!hashSet.contains(oy6Var.a)) {
                    hashSet.add(oy6Var.a);
                    arrayList2.add(oy6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                enbVar.y = false;
                enbVar.w = false;
                enbVar.b();
                j1b j1bVar = enbVar.d;
                if (j1bVar != null) {
                    j1bVar.setVisibility(0);
                }
                enbVar.d0 = nm.M(10.0f);
                enbVar.x = arrayList;
                enbVar.e0 = 0;
                enbVar.f0 = Integer.valueOf(str2.length());
                j1b j1bVar2 = enbVar.d;
                if (j1bVar2 != null) {
                    j1bVar2.invalidate();
                }
                m82 m82Var = enbVar.f;
                if (m82Var != null) {
                    m82Var.f();
                    return;
                }
                return;
            }
            enbVar.x = null;
            enbVar.y = true;
            enbVar.f();
        }
    }

    @Override
    public final void e(fk0 fk0Var, List list) {
        nm.h3(new bv((zn6) this.b, (String) this.c, fk0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        wy7 wy7Var2 = (wy7) this.b;
        vj vjVar = (vj) this.c;
        wj wjVar = (wj) this.d;
        qk.g(null, null, 0L, this.a, 3, wy7Var2, vjVar, wjVar);
        qk.e((TextView) this.e, wy7Var2, vjVar, wjVar);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        int i;
        iqc iqcVar;
        loa loaVar = (loa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        wie wieVar = (wie) this.e;
        View view = (View) obj;
        e5b e5bVar = loaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !loaVar.T) {
            int i2 = 0;
            while (true) {
                if (i2 < e5bVar.d().size()) {
                    if (((iqc) e5bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        iqcVar = (iqc) e5bVar.d().get(i2);
                        break;
                    }
                    i2++;
                } else {
                    i = -1;
                    iqcVar = null;
                    break;
                }
            }
            int i3 = this.a;
            String q = fj3.q(gj7.w1(i3).f2(loaVar.c));
            boolean h = e5bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            g16 K = g16.K(eVar, view);
            K.Z(new f29(loaVar));
            K.l(2131231841, ki6.M0(2131750116, null), new x19(loaVar, (byte) 2), h);
            K.l(2131232378, ki6.M0(2131750112, null), new bv(loaVar, i3, q, iqcVar, context, wieVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232131, ki6.M0(2131750114, null), new fw8(loaVar, iqcVar, (byte) 20), h);
            K.l(2131232813, ki6.M0(2131750113, null), new x19(loaVar, (byte) 1), h);
            K.m(2131232123, new wz8(loaVar, i, iqcVar, (byte) 1), ki6.M0(2131750115, null), h, true);
            loaVar.N = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        mbb mbbVar = (mbb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ni8 ni8Var = (ni8) this.d;
        a81 a81Var = (a81) this.e;
        mbbVar.y = false;
        tg4.g(exc, true);
        if ((exc instanceof zm7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && mbbVar.isAttachedToWindow()) {
            nm.i3(new yma(mbbVar, bitmap, i, ni8Var, (byte) 7), 2000L);
        } else {
            a81Var.a(new ArrayList());
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        uk ukVar;
        h2b h2bVar = (h2b) this.b;
        Context context = (Context) this.c;
        wie wieVar = (wie) this.d;
        w7f w7fVar = (w7f) this.e;
        mu0 mu0Var = h2bVar.k;
        vk vkVar = vk.b;
        if (mu0Var != null && h2bVar.t == vkVar) {
            zeVar.dismiss();
            h2bVar.k.run();
            return;
        }
        f2b f2bVar = (f2b) h2bVar.r.get(h2bVar.t);
        if (f2bVar != null) {
            uk ukVar2 = f2bVar.c;
            o5b u = o5b.u(this.a, h2bVar.t);
            if (u.e) {
                ukVar = uk.m(u.m());
            } else {
                ukVar = null;
            }
            if (ukVar != null && ukVar2.b > ukVar.b) {
                vk vkVar2 = h2bVar.t;
                if (vkVar2 == vk.a) {
                    new h7b(context, wieVar, ukVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (vkVar2 == vkVar) {
                    new zce(context, wieVar, ukVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            d21 d21Var = h2bVar.o;
            if (d21Var != null) {
                d21Var.a(false);
                h2bVar.o = null;
            }
            w7fVar.a(f2bVar, zeVar.h(i, true, true));
        }
    }

    public wh(zn6 zn6Var, String str, String str2, String str3, int i) {
        this.b = zn6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public wh(mbb mbbVar, Bitmap bitmap, int i, ni8 ni8Var, a81 a81Var) {
        this.b = mbbVar;
        this.c = bitmap;
        this.a = i;
        this.d = ni8Var;
        this.e = a81Var;
    }

    public wh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
