package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class zla extends FrameLayout implements ut7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public lx9 H;
    public yla I;
    public final iy3[] a;
    public byte b;
    public int c;
    public long d;
    public ArrayList e;
    public final ArrayList f;
    public boolean h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final HashMap w;
    public TLRPC.WebPage x;
    public int y;

    public zla(Activity activity, nvb nvbVar) {
        super(activity);
        this.a = new iy3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            iy3[] iy3VarArr = this.a;
            if (i < iy3VarArr.length) {
                iy3VarArr[i] = new iy3(this, activity, nvbVar);
                addView(this.a[i], n0f.c(-1.0f, -1));
                i++;
            } else {
                iy3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(iy3 iy3Var, TLRPC.WebPage webPage, String str) {
        gf0 gf0Var = (gf0) iy3Var.r;
        ((ImageView) iy3Var.c).setImageResource(2131232212);
        ((ImageView) iy3Var.c).setVisibility(0);
        ((FrameLayout) iy3Var.h).setVisibility(8);
        ((ImageView) iy3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((tta) iy3Var.d).l(str2, false);
        String str3 = webPage.title;
        if (str3 == null || webPage.site_name == null) {
            str3 = webPage.description;
        }
        if (str3 == null) {
            String str4 = webPage.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((tta) iy3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = df4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(webPage.photo.sizes, ul.M(40.0f), false, null, false);
            if (x != null) {
                gf0Var.setRoundRadius(ul.M(4.0f));
                gf0Var.i(1, 0L, sr5.f(x, webPage.photo), sr5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                gf0Var.setVisibility(0);
            } else {
                gf0Var.setVisibility(8);
            }
        } else {
            gf0Var.setVisibility(8);
        }
        ((LinearLayout) iy3Var.b).setClickable(false);
    }

    public static void b(gf0 gf0Var, ct6 ct6Var) {
        if (ct6Var == null) {
            gf0Var.setVisibility(8);
            return;
        }
        int i = ct6Var.C;
        gf0Var.setVisibility(0);
        gf0Var.r();
        String str = ct6Var.c;
        if (str != null) {
            gf0Var.p(str, null, null);
        } else if (ct6Var.I != null) {
            if (ct6Var.b) {
                StringBuilder m = to9.m(i, "vthumb://", ":");
                m.append(ct6Var.I);
                gf0Var.p(m.toString(), null, null);
                return;
            }
            gf0Var.s(ct6Var.J, ct6Var.K, true);
            gf0Var.p("thumb://" + i + ":" + ct6Var.I, null, null);
        } else {
            gf0Var.setImageDrawable(null);
        }
    }

    public final String c(iy3 iy3Var) {
        int measuredWidth;
        String r;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == this.d) {
                sb.append(fg6.M0(2131745574, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = ai3.k(i2, longValue);
                } else {
                    r = ai3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = fg6.a0(null, null, 2131745112, sb.toString());
        tta ttaVar = (tta) iy3Var.e;
        if (ttaVar.getMeasuredWidth() <= 0) {
            measuredWidth = ul.q.x - ul.M(140.0f);
        } else {
            measuredWidth = ttaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && ttaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return fg6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == yt7.y0 && this.x != null && i2 == this.c) {
            qm6 qm6Var = (qm6) objArr[0];
            for (int i3 = 0; i3 < qm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) qm6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            yla ylaVar = this.I;
                            if (ylaVar != null) {
                                ((cj3) ylaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (webPage instanceof TLRPC.TL_webPage) {
                        this.x = webPage;
                        ArrayList arrayList = this.s;
                        if (arrayList.isEmpty()) {
                            str = "";
                        } else {
                            str = TextUtils.join(" ", arrayList).toString();
                        }
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, webPage);
                        }
                        a(this.a[0], webPage, str);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void e(java.lang.CharSequence r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.e(java.lang.CharSequence, boolean):void");
    }

    public final gf0 f(int i) {
        gf0[] gf0VarArr;
        if (this.b == 1 && (gf0VarArr = (gf0[]) this.a[0].n) != null && i >= 0 && i < gf0VarArr.length && gf0VarArr[i].getVisibility() == 0) {
            return gf0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = uic.h(k5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public TLRPC.WebPage getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = yt7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                yt7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            yt7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            yt7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        yla ylaVar;
        ct6 ct6Var;
        ct6 ct6Var2;
        int i2;
        h(i);
        this.d = uic.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        ct6 ct6Var3 = null;
        this.x = null;
        d();
        this.s.clear();
        byte b = this.b;
        if (b != 1 && b != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = (byte) 1;
        if (z) {
            k();
        }
        iy3[] iy3VarArr = this.a;
        iy3 iy3Var = iy3VarArr[0];
        tta ttaVar = (tta) iy3Var.e;
        gf0[] gf0VarArr = (gf0[]) iy3Var.n;
        tta ttaVar2 = (tta) iy3Var.d;
        ((ImageView) iy3Var.c).setImageResource(2131231117);
        ((ImageView) iy3Var.c).setVisibility(0);
        ((gf0) iy3Var.r).setVisibility(8);
        ((FrameLayout) iy3Var.h).setVisibility(0);
        ((ImageView) iy3Var.s).setVisibility(8);
        ((LinearLayout) iy3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((ct6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((ct6) arrayList2.get(0)).b) {
                    i2 = 2131745106;
                } else {
                    i2 = 2131745117;
                }
                ttaVar2.l(fg6.M0(i2, null), false);
            } else if (i3 == 0) {
                ttaVar2.l(fg6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                ttaVar2.l(fg6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                ttaVar2.l(fg6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            ttaVar.l(c(iy3Var), false);
            gf0 gf0Var = gf0VarArr[0];
            if (arrayList2.size() > 0) {
                ct6Var = (ct6) arrayList2.get(0);
            } else {
                ct6Var = null;
            }
            b(gf0Var, ct6Var);
            gf0 gf0Var2 = gf0VarArr[1];
            if (arrayList2.size() > 1) {
                ct6Var2 = (ct6) arrayList2.get(1);
            } else {
                ct6Var2 = null;
            }
            b(gf0Var2, ct6Var2);
            gf0 gf0Var3 = gf0VarArr[2];
            if (arrayList2.size() > 2) {
                ct6Var3 = (ct6) arrayList2.get(2);
            }
            b(gf0Var3, ct6Var3);
        } else {
            ttaVar2.l("", false);
            ttaVar.l("", false);
            for (gf0 gf0Var4 : gf0VarArr) {
                gf0Var4.setVisibility(8);
            }
        }
        iy3 iy3Var2 = iy3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((tta) iy3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (ylaVar = this.I) != null) {
            ((cj3) ylaVar).g(b2);
        }
    }

    public final void j() {
        iy3[] iy3VarArr;
        lx9 lx9Var = this.H;
        if (lx9Var != null) {
            ul.r(lx9Var);
            this.H = null;
        }
        this.F = false;
        for (iy3 iy3Var : this.a) {
            tta ttaVar = (tta) iy3Var.e;
            ttaVar.setAlpha(1.0f);
            ttaVar.setScaleX(1.0f);
            ttaVar.setScaleY(1.0f);
            ((tta) iy3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        iy3[] iy3VarArr = this.a;
        iy3 iy3Var = iy3VarArr[0];
        iy3 iy3Var2 = iy3VarArr[1];
        iy3VarArr[0] = iy3Var2;
        iy3VarArr[1] = iy3Var;
        iy3Var2.getClass();
        iy3VarArr[0].setVisibility(0);
        iy3VarArr[0].setScaleX(0.8f);
        iy3VarArr[0].setScaleY(0.8f);
        iy3VarArr[0].setAlpha(0.0f);
        iy3VarArr[0].setTranslationY(ul.M(20.0f));
        ViewPropertyAnimator translationY = iy3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        n63 n63Var = n63.h;
        er8.t(translationY, n63Var, 320L);
        iy3 iy3Var3 = iy3VarArr[1];
        iy3Var3.getClass();
        iy3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-ul.M(20.0f)).setInterpolator(n63Var).setDuration(320L).withEndAction(new lx9(iy3Var3, (byte) 28)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.c).b(this, yt7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.c).n(this, yt7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (iy3 iy3Var : this.a) {
            ((LinearLayout) iy3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(yla ylaVar) {
        this.I = ylaVar;
    }
}
