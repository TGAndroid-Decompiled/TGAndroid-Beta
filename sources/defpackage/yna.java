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
public final class yna extends FrameLayout implements kv7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public wea H;
    public xna I;
    public final yy3[] a;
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

    public yna(Activity activity, rxb rxbVar) {
        super(activity);
        this.a = new yy3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            yy3[] yy3VarArr = this.a;
            if (i < yy3VarArr.length) {
                yy3VarArr[i] = new yy3(this, activity, rxbVar);
                addView(this.a[i], x2f.c(-1.0f, -1));
                i++;
            } else {
                yy3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(yy3 yy3Var, TLRPC.WebPage webPage, String str) {
        mf0 mf0Var = (mf0) yy3Var.r;
        ((ImageView) yy3Var.c).setImageResource(2131232214);
        ((ImageView) yy3Var.c).setVisibility(0);
        ((FrameLayout) yy3Var.h).setVisibility(8);
        ((ImageView) yy3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((sva) yy3Var.d).l(str2, false);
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
        ((sva) yy3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = uf4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = uf4.x(webPage.photo.sizes, bm.M(40.0f), false, null, false);
            if (x != null) {
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.h(1, 0L, qt5.f(x, webPage.photo), qt5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                mf0Var.setVisibility(0);
            } else {
                mf0Var.setVisibility(8);
            }
        } else {
            mf0Var.setVisibility(8);
        }
        ((LinearLayout) yy3Var.b).setClickable(false);
    }

    public static void b(mf0 mf0Var, qu6 qu6Var) {
        if (qu6Var == null) {
            mf0Var.setVisibility(8);
            return;
        }
        int i = qu6Var.C;
        mf0Var.setVisibility(0);
        mf0Var.r();
        String str = qu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, null);
        } else if (qu6Var.I != null) {
            if (qu6Var.b) {
                StringBuilder l = ms9.l(i, "vthumb://", ":");
                l.append(qu6Var.I);
                mf0Var.p(l.toString(), null, null);
                return;
            }
            mf0Var.s(qu6Var.J, qu6Var.K, true);
            mf0Var.p("thumb://" + i + ":" + qu6Var.I, null, null);
        } else {
            mf0Var.setImageDrawable(null);
        }
    }

    public final String c(yy3 yy3Var) {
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
                sb.append(fi6.M0(2131745541, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = ri3.k(i2, longValue);
                } else {
                    r = ri3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = fi6.a0(null, null, 2131745073, sb.toString());
        sva svaVar = (sva) yy3Var.e;
        if (svaVar.getMeasuredWidth() <= 0) {
            measuredWidth = bm.q.x - bm.M(140.0f);
        } else {
            measuredWidth = svaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && svaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return fi6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == ov7.y0 && this.x != null && i2 == this.c) {
            ro6 ro6Var = (ro6) objArr[0];
            for (int i3 = 0; i3 < ro6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ro6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            xna xnaVar = this.I;
                            if (xnaVar != null) {
                                ((sj3) xnaVar).f(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yna.e(java.lang.CharSequence, boolean):void");
    }

    public final mf0 f(int i) {
        mf0[] mf0VarArr;
        if (this.b == 1 && (mf0VarArr = (mf0[]) this.a[0].n) != null && i >= 0 && i < mf0VarArr.length && mf0VarArr[i].getVisibility() == 0) {
            return mf0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = wkc.h(k5.a(i).a).e();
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
        int i3 = ov7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                ov7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            ov7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            ov7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        xna xnaVar;
        qu6 qu6Var;
        qu6 qu6Var2;
        int i2;
        h(i);
        this.d = wkc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        qu6 qu6Var3 = null;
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
        yy3[] yy3VarArr = this.a;
        yy3 yy3Var = yy3VarArr[0];
        sva svaVar = (sva) yy3Var.e;
        mf0[] mf0VarArr = (mf0[]) yy3Var.n;
        sva svaVar2 = (sva) yy3Var.d;
        ((ImageView) yy3Var.c).setImageResource(2131231117);
        ((ImageView) yy3Var.c).setVisibility(0);
        ((mf0) yy3Var.r).setVisibility(8);
        ((FrameLayout) yy3Var.h).setVisibility(0);
        ((ImageView) yy3Var.s).setVisibility(8);
        ((LinearLayout) yy3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((qu6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((qu6) arrayList2.get(0)).b) {
                    i2 = 2131745067;
                } else {
                    i2 = 2131745078;
                }
                svaVar2.l(fi6.M0(i2, null), false);
            } else if (i3 == 0) {
                svaVar2.l(fi6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                svaVar2.l(fi6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                svaVar2.l(fi6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            svaVar.l(c(yy3Var), false);
            mf0 mf0Var = mf0VarArr[0];
            if (arrayList2.size() > 0) {
                qu6Var = (qu6) arrayList2.get(0);
            } else {
                qu6Var = null;
            }
            b(mf0Var, qu6Var);
            mf0 mf0Var2 = mf0VarArr[1];
            if (arrayList2.size() > 1) {
                qu6Var2 = (qu6) arrayList2.get(1);
            } else {
                qu6Var2 = null;
            }
            b(mf0Var2, qu6Var2);
            mf0 mf0Var3 = mf0VarArr[2];
            if (arrayList2.size() > 2) {
                qu6Var3 = (qu6) arrayList2.get(2);
            }
            b(mf0Var3, qu6Var3);
        } else {
            svaVar2.l("", false);
            svaVar.l("", false);
            for (mf0 mf0Var4 : mf0VarArr) {
                mf0Var4.setVisibility(8);
            }
        }
        yy3 yy3Var2 = yy3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((sva) yy3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (xnaVar = this.I) != null) {
            ((sj3) xnaVar).f(b2);
        }
    }

    public final void j() {
        yy3[] yy3VarArr;
        wea weaVar = this.H;
        if (weaVar != null) {
            bm.r(weaVar);
            this.H = null;
        }
        this.F = false;
        for (yy3 yy3Var : this.a) {
            sva svaVar = (sva) yy3Var.e;
            svaVar.setAlpha(1.0f);
            svaVar.setScaleX(1.0f);
            svaVar.setScaleY(1.0f);
            ((sva) yy3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        yy3[] yy3VarArr = this.a;
        yy3 yy3Var = yy3VarArr[0];
        yy3 yy3Var2 = yy3VarArr[1];
        yy3VarArr[0] = yy3Var2;
        yy3VarArr[1] = yy3Var;
        yy3Var2.getClass();
        yy3VarArr[0].setVisibility(0);
        yy3VarArr[0].setScaleX(0.8f);
        yy3VarArr[0].setScaleY(0.8f);
        yy3VarArr[0].setAlpha(0.0f);
        yy3VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = yy3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        f73 f73Var = f73.h;
        zs8.u(translationY, f73Var, 320L);
        yy3 yy3Var3 = yy3VarArr[1];
        yy3Var3.getClass();
        yy3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(f73Var).setDuration(320L).withEndAction(new wea(yy3Var3, (byte) 5)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.c).b(this, ov7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.c).n(this, ov7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (yy3 yy3Var : this.a) {
            ((LinearLayout) yy3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(xna xnaVar) {
        this.I = xnaVar;
    }
}
