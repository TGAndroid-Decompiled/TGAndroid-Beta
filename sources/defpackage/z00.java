package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class z00 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Context c;
    public final Object d;
    public final Object e;
    public final Object f;

    public z00(Context context, wie wieVar, long j, TL_stars.StarGift starGift, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = wieVar;
        this.b = j;
        this.f = starGift;
        this.e = arrayList;
    }

    @Override
    public final void onClick(View view) {
        c15 c15Var;
        ArrayList arrayList;
        TLObject tLObject;
        byte b = this.a;
        TLObject tLObject2 = null;
        Context context = this.c;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        switch (b) {
            case 0:
                e10 e10Var = (e10) obj3;
                wie wieVar = (wie) obj2;
                b45 b45Var = (b45) obj;
                c15 c15Var2 = e10Var.g2;
                if (c15Var2 != null && !c15Var2.f()) {
                    long j2 = this.b;
                    int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                    Context context2 = this.c;
                    if ((i == 0 || j2 == b6f.h(e10Var.a).e()) && (arrayList = (c15Var = e10Var.g2).h) != null) {
                        new l10(context2, wieVar, j2, c15Var.d, arrayList, b45Var, false).show();
                    } else {
                        new dda(context2, e10Var.a, e10Var.g2.d, null, j2, b45Var, false, false).show();
                    }
                }
                e10Var.dismiss();
                return;
            case 1:
                l10 l10Var = (l10) obj3;
                t00 t00Var = new t00(context, (wie) obj2, new s00(j, true, null), l10Var.X1);
                t00Var.show();
                t00Var.h2 = (b45) obj;
                l10Var.dismiss();
                return;
            case 2:
                new l10(this.c, (wie) obj2, this.b, (TL_stars.StarGift) obj3, (ArrayList) obj, null, true).show();
                return;
            default:
                final dda ddaVar = (dda) obj3;
                Runnable runnable = (Runnable) obj2;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                int i2 = ddaVar.S1;
                yca ycaVar = ddaVar.n2;
                v61 v61Var = ddaVar.i2;
                if (!v61Var.U) {
                    if (ddaVar.X1 != null) {
                        t00 t00Var2 = new t00(context, ddaVar.K0, new s00(j, ddaVar.k2, ddaVar.U0()), ddaVar.X1);
                        t00Var2.show();
                        t00Var2.h2 = runnable;
                        nm.x1(ycaVar);
                        ddaVar.dismiss();
                        if (!ddaVar.r2) {
                            nm.i3(new uca(ddaVar, (byte) 5), 500L);
                            return;
                        }
                        return;
                    }
                    v61Var.setLoading(true);
                    int emojiPadding = ycaVar.b.getEmojiPadding();
                    ax3 ax3Var = ycaVar.b;
                    if (emojiPadding > 0) {
                        ax3Var.m(true);
                    } else if (ax3Var.w) {
                        ax3Var.l();
                    }
                    if (starGift != null) {
                        o5b.v(i2, false).g(ddaVar.W1, ddaVar.k2, ddaVar.l2, ddaVar.T1, ddaVar.U0(), new sca(ddaVar, (byte) 1));
                        return;
                    }
                    o35 o35Var = ddaVar.Y1;
                    final qzc b2 = gj7.w1(i2).b2(Long.valueOf(ddaVar.T1));
                    if (b2 == null) {
                        v61Var.setLoading(false);
                        return;
                    }
                    if (ddaVar.m2 && (tLObject = o35Var.c) != null) {
                        if (tLObject != null) {
                            tLObject2 = tLObject;
                        }
                    } else {
                        tLObject2 = o35Var.b;
                        if (tLObject2 == null && (tLObject2 = o35Var.a) == null) {
                            v61Var.setLoading(false);
                            return;
                        }
                    }
                    if (tLObject2 instanceof ckc) {
                        ckc ckcVar = (ckc) tLObject2;
                        if ("XTR".equalsIgnoreCase(ckcVar.currency)) {
                            o5b.v(i2, false).e(ddaVar.T1, ckcVar, ddaVar.U0(), new w7f() {
                                @Override
                                public final void a(Object obj4, Object obj5) {
                                    byte b3 = r3;
                                    qzc qzcVar = b2;
                                    dda ddaVar2 = ddaVar;
                                    Boolean bool = (Boolean) obj4;
                                    String str = (String) obj5;
                                    switch (b3) {
                                        case 0:
                                            if (bool.booleanValue()) {
                                                Runnable runnable2 = ddaVar2.a2;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                }
                                                nm.x1(ddaVar2.n2);
                                                ddaVar2.dismiss();
                                                nm.i3(new jy8(qzcVar, (byte) 1), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new u41(ddaVar2.H, ddaVar2.K0).Q(2131624012, 36, ki6.a0(null, null, 2131743327, str)).j();
                                            }
                                            ddaVar2.i2.setLoading(false);
                                            return;
                                        default:
                                            if (bool.booleanValue()) {
                                                Runnable runnable3 = ddaVar2.a2;
                                                if (runnable3 != null) {
                                                    runnable3.run();
                                                }
                                                nm.x1(ddaVar2.n2);
                                                ddaVar2.dismiss();
                                                nm.i3(new jy8(qzcVar, (byte) 3), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new u41(ddaVar2.H, ddaVar2.K0).Q(2131624012, 36, ki6.a0(null, null, 2131743327, str)).j();
                                            }
                                            ddaVar2.i2.setLoading(false);
                                            return;
                                    }
                                }
                            });
                            return;
                        } else {
                            mp0.m(new ArrayList(Arrays.asList(b2)), ckcVar, null, ddaVar.U0(), new hw0(ddaVar, (byte) 13), new jl9(ddaVar, b2, (byte) 8), new mo9(ddaVar, (byte) 7));
                            return;
                        }
                    } else if (tLObject2 instanceof TLRPC.TL_premiumGiftOption) {
                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject2;
                        if ("XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                            o5b.v(i2, false).e(ddaVar.T1, tL_premiumGiftOption, ddaVar.U0(), new w7f() {
                                @Override
                                public final void a(Object obj4, Object obj5) {
                                    byte b3 = r3;
                                    qzc qzcVar = b2;
                                    dda ddaVar2 = ddaVar;
                                    Boolean bool = (Boolean) obj4;
                                    String str = (String) obj5;
                                    switch (b3) {
                                        case 0:
                                            if (bool.booleanValue()) {
                                                Runnable runnable2 = ddaVar2.a2;
                                                if (runnable2 != null) {
                                                    runnable2.run();
                                                }
                                                nm.x1(ddaVar2.n2);
                                                ddaVar2.dismiss();
                                                nm.i3(new jy8(qzcVar, (byte) 1), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new u41(ddaVar2.H, ddaVar2.K0).Q(2131624012, 36, ki6.a0(null, null, 2131743327, str)).j();
                                            }
                                            ddaVar2.i2.setLoading(false);
                                            return;
                                        default:
                                            if (bool.booleanValue()) {
                                                Runnable runnable3 = ddaVar2.a2;
                                                if (runnable3 != null) {
                                                    runnable3.run();
                                                }
                                                nm.x1(ddaVar2.n2);
                                                ddaVar2.dismiss();
                                                nm.i3(new jy8(qzcVar, (byte) 3), 250L);
                                            } else if (!TextUtils.isEmpty(str)) {
                                                new u41(ddaVar2.H, ddaVar2.K0).Q(2131624012, 36, ki6.a0(null, null, 2131743327, str)).j();
                                            }
                                            ddaVar2.i2.setLoading(false);
                                            return;
                                    }
                                }
                            });
                            return;
                        } else if (y21.b()) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity != null) {
                                Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                if (parse.getHost().equals("t.me")) {
                                    if (!parse.getPath().startsWith("/$") && !parse.getPath().startsWith("/invoice/")) {
                                        launchActivity.a1 = true;
                                    } else {
                                        launchActivity.b1 = new uca(ddaVar, (byte) 0);
                                    }
                                }
                                e21.u(launchActivity, o35Var.a.bot_url);
                                ddaVar.dismiss();
                                return;
                            }
                            return;
                        } else if (ck0.h().j() && o35Var.g != null) {
                            ?? tLObject3 = new TLObject();
                            tLObject3.user_id = gj7.w1(i2).u1(b2);
                            fx8 a = o35Var.g.a();
                            tLObject3.currency = a.c;
                            tLObject3.amount = (long) (Math.pow(10.0d, ck0.h().g(tLObject3.currency)) * (a.b / 1000000.0d));
                            ck0.h().c(o35Var.a.store_product, new px(ddaVar, (byte) 16));
                            ?? tLMethod = new TLMethod();
                            tLMethod.purpose = tLObject3;
                            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new zv8(ddaVar, tLObject3, tLMethod, (byte) 8));
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    public z00(d01 d01Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = d01Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
