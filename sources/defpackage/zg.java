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
public final class zg implements q48, xj0, svc, wd, OnFailureListener, i47 {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zg(int i, s48 s48Var, gj gjVar, hj hjVar, TextView textView) {
        this.a = i;
        this.b = s48Var;
        this.c = gjVar;
        this.d = hjVar;
        this.e = textView;
    }

    @Override
    public final void b(bk0 bk0Var, List list) {
        cm.f3(new ru((dt6) this.b, (String) this.c, bk0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        gxb gxbVar = (gxb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == gxbVar.O) {
            gxbVar.M = (byte) 1;
            gxbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                h47 h47Var = (h47) obj;
                if (!hashSet.contains(h47Var.a)) {
                    hashSet.add(h47Var.a);
                    arrayList2.add(h47Var);
                }
            }
            if (!arrayList2.isEmpty()) {
                gxbVar.y = false;
                gxbVar.w = false;
                gxbVar.b();
                ylb ylbVar = gxbVar.d;
                if (ylbVar != null) {
                    ylbVar.setVisibility(0);
                }
                gxbVar.d0 = cm.M(10.0f);
                gxbVar.x = arrayList;
                gxbVar.e0 = 0;
                gxbVar.f0 = Integer.valueOf(str2.length());
                ylb ylbVar2 = gxbVar.d;
                if (ylbVar2 != null) {
                    ylbVar2.invalidate();
                }
                w92 w92Var = gxbVar.f;
                if (w92Var != null) {
                    w92Var.f();
                    return;
                }
                return;
            }
            gxbVar.x = null;
            gxbVar.y = true;
            gxbVar.f();
        }
    }

    @Override
    public final void h(s48 s48Var, int i) {
        s48 s48Var2 = (s48) this.b;
        gj gjVar = (gj) this.c;
        hj hjVar = (hj) this.d;
        ek.g(null, null, 0L, this.a, 3, s48Var2, gjVar, hjVar);
        ek.e((TextView) this.e, s48Var2, gjVar, hjVar);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        mxa mxaVar = (mxa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        f6c f6cVar = (f6c) this.e;
        View view = (View) obj;
        qeb qebVar = mxaVar.e;
        if (num.intValue() != -1 && num.intValue() != -2 && num.intValue() != 0 && !mxaVar.T) {
            int i2 = 0;
            while (true) {
                if (i2 < qebVar.d().size()) {
                    if (((TL_stars.TL_starGiftCollection) qebVar.d().get(i2)).collection_id == num.intValue()) {
                        i = i2;
                        tL_starGiftCollection = (TL_stars.TL_starGiftCollection) qebVar.d().get(i2);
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
            String q = gl3.q(ep7.s1(i3).b2(mxaVar.c));
            boolean h = qebVar.h();
            if (TextUtils.isEmpty(q) && !h) {
                return Boolean.FALSE;
            }
            y56 K = y56.K(eVar, view);
            K.Z(new o99(mxaVar));
            K.l(2131231840, on6.M0(2131750163, null), new g99(mxaVar, (byte) 2), h);
            K.l(2131232377, on6.M0(2131750159, null), new ru(mxaVar, i3, q, tL_starGiftCollection, context, f6cVar, eVar), !TextUtils.isEmpty(q));
            K.l(2131232130, on6.M0(2131750161, null), new k39(mxaVar, tL_starGiftCollection, (byte) 19), h);
            K.l(2131232812, on6.M0(2131750160, null), new g99(mxaVar, (byte) 1), h);
            K.m(2131232122, new e59(mxaVar, i, tL_starGiftCollection, (byte) 2), on6.M0(2131750162, null), h, true);
            mxaVar.N = K;
            K.c0();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void onFailure(Exception exc) {
        dlb dlbVar = (dlb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        np8 np8Var = (np8) this.d;
        l81 l81Var = (l81) this.e;
        dlbVar.y = false;
        pj4.g(exc, true);
        if ((exc instanceof us7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && dlbVar.isAttachedToWindow()) {
            cm.g3(new qta(dlbVar, bitmap, i, np8Var, (byte) 8), 2000L);
        } else {
            l81Var.a(new ArrayList());
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        jk jkVar;
        ubb ubbVar = (ubb) this.b;
        Context context = (Context) this.c;
        f6c f6cVar = (f6c) this.d;
        rvc rvcVar = (rvc) this.e;
        ru0 ru0Var = ubbVar.k;
        kk kkVar = kk.b;
        if (ru0Var != null && ubbVar.t == kkVar) {
            eeVar.dismiss();
            ubbVar.k.run();
            return;
        }
        sbb sbbVar = (sbb) ubbVar.r.get(ubbVar.t);
        if (sbbVar != null) {
            jk jkVar2 = sbbVar.c;
            afb u = afb.u(this.a, ubbVar.t);
            if (u.e) {
                jkVar = jk.m(u.m());
            } else {
                jkVar = null;
            }
            if (jkVar != null && jkVar2.b > jkVar.b) {
                kk kkVar2 = ubbVar.t;
                if (kkVar2 == kk.a) {
                    new ugb(context, f6cVar, jkVar2.a(), 14, null, null, 0L).show();
                    return;
                } else if (kkVar2 == kkVar) {
                    new b0c(context, f6cVar, jkVar2, null).show();
                    return;
                } else {
                    return;
                }
            }
            k21 k21Var = ubbVar.o;
            if (k21Var != null) {
                k21Var.a(false);
                ubbVar.o = null;
            }
            rvcVar.a(sbbVar, eeVar.h(i, true, true));
        }
    }

    public zg(dt6 dt6Var, String str, String str2, String str3, int i) {
        this.b = dt6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public zg(dlb dlbVar, Bitmap bitmap, int i, np8 np8Var, l81 l81Var) {
        this.b = dlbVar;
        this.c = bitmap;
        this.a = i;
        this.d = np8Var;
        this.e = l81Var;
    }

    public zg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
