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
public final class yh implements tv7, vj0, sjf, te, OnFailureListener, zv6 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yh(int i, vv7 vv7Var, xj xjVar, yj yjVar, TextView textView) {
        this.a = i;
        this.b = vv7Var;
        this.c = xjVar;
        this.d = yjVar;
        this.e = textView;
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        bib bibVar = (bib) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == bibVar.O) {
            bibVar.M = (byte) 1;
            bibVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yv6 yv6Var = (yv6) obj;
                if (!hashSet.contains(yv6Var.a)) {
                    hashSet.add(yv6Var.a);
                    arrayList2.add(yv6Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                bibVar.y = false;
                bibVar.w = false;
                bibVar.b();
                kna knaVar = bibVar.d;
                if (knaVar != null) {
                    knaVar.setVisibility(0);
                }
                bibVar.d0 = pm.M(10.0f);
                bibVar.x = arrayList;
                bibVar.e0 = 0;
                bibVar.f0 = Integer.valueOf(str2.length());
                kna knaVar2 = bibVar.d;
                if (knaVar2 != null) {
                    knaVar2.invalidate();
                }
                qma qmaVar = bibVar.f;
                if (qmaVar != null) {
                    qmaVar.f();
                    return;
                }
                return;
            }
            bibVar.x = null;
            bibVar.y = true;
            bibVar.f();
        }
    }

    @Override
    public final void d(zj0 zj0Var, List list) {
        pm.h3(new cv((dl6) this.b, (String) this.c, zj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        vv7 vv7Var2 = (vv7) this.b;
        xj xjVar = (xj) this.c;
        yj yjVar = (yj) this.d;
        sk.g(null, null, 0L, this.a, 3, vv7Var2, xjVar, yjVar);
        sk.e((TextView) this.e, vv7Var2, xjVar, yjVar);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        int i;
        kxc kxcVar;
        sja sjaVar = (sja) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        wue wueVar = (wue) this.e;
        View view = (View) obj;
        b0b b0bVar = sjaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !sjaVar.T) {
            int i2 = 0;
            while (true) {
                if (i2 < b0bVar.d().size()) {
                    if (((kxc) b0bVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        kxcVar = (kxc) b0bVar.d().get(i2);
                        break;
                    }
                    i2++;
                } else {
                    i = -1;
                    kxcVar = null;
                    break;
                }
            }
            int i3 = this.a;
            String q = nth.q(gg7.w1(i3).f2(sjaVar.c));
            boolean h = b0bVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            wx5 K = wx5.K(eVar, view);
            K.Z(new ry8(sjaVar));
            K.l(2131231841, rf6.M0(2131750116, null), new jy8(sjaVar, (byte) 2), h);
            K.l(2131232378, rf6.M0(2131750112, null), new cv(sjaVar, i3, q, kxcVar, context, wueVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232131, rf6.M0(2131750114, null), new as8(sjaVar, kxcVar, (byte) 25), h);
            K.l(2131232813, rf6.M0(2131750113, null), new jy8(sjaVar, (byte) 1), h);
            K.m(2131232123, new lw8(sjaVar, i, kxcVar, (byte) 1), rf6.M0(2131750115, null), h, true);
            sjaVar.N = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        e6b e6bVar = (e6b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        kf8 kf8Var = (kf8) this.d;
        p71 p71Var = (p71) this.e;
        e6bVar.y = false;
        qe4.g(exc, true);
        if ((exc instanceof yj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && e6bVar.isAttachedToWindow()) {
            pm.i3(new mga(e6bVar, bitmap, i, kf8Var, (byte) 8), 2000L);
        } else {
            p71Var.a(new ArrayList());
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        wk wkVar;
        exa exaVar = (exa) this.b;
        Context context = (Context) this.c;
        wue wueVar = (wue) this.d;
        rjf rjfVar = (rjf) this.e;
        bu0 bu0Var = exaVar.k;
        xk xkVar = xk.b;
        if (bu0Var != null && exaVar.t == xkVar) {
            bfVar.dismiss();
            exaVar.k.run();
            return;
        }
        dxa dxaVar = (dxa) exaVar.r.get(exaVar.t);
        if (dxaVar != null) {
            wk wkVar2 = dxaVar.c;
            l0b u = l0b.u(this.a, exaVar.t);
            if (u.e) {
                wkVar = wk.m(u.m());
            } else {
                wkVar = null;
            }
            if (wkVar != null && wkVar2.b > wkVar.b) {
                xk xkVar2 = exaVar.t;
                if (xkVar2 == xk.a) {
                    new c2b(context, wueVar, wkVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (xkVar2 == xkVar) {
                    new yoe(context, wueVar, wkVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            t11 t11Var = exaVar.o;
            if (t11Var != null) {
                t11Var.a(false);
                exaVar.o = null;
            }
            rjfVar.a(dxaVar, bfVar.h(i, true, true));
        }
    }

    public yh(dl6 dl6Var, String str, String str2, String str3, int i) {
        this.b = dl6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public yh(e6b e6bVar, Bitmap bitmap, int i, kf8 kf8Var, p71 p71Var) {
        this.b = e6bVar;
        this.c = bitmap;
        this.a = i;
        this.d = kf8Var;
        this.e = p71Var;
    }

    public yh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
